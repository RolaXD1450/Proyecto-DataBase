package util;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Genera y verifica hashes PBKDF2 para contrasenas. Nunca almacena ni
 * devuelve la contrasena original.
 */
public final class SeguridadPassword {

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final String VERSION = "PBKDF2_SHA256";
    private static final int ITERACIONES = 210_000;
    private static final int BYTES_SAL = 16;
    private static final int BITS_HASH = 256;
    private static final SecureRandom ALEATORIO = new SecureRandom();

    private SeguridadPassword() {
    }

    public static String crearHash(String password) {
        validarNuevaPassword(password);
        return crearHashInterno(password);
    }

    /**
     * Se usa una sola vez para migrar contrasenas antiguas ya existentes.
     * Las cuentas nuevas siempre deben usar crearHash, que aplica la politica.
     */
    public static String crearHashParaMigracion(String password) {
        if (password == null || password.length() > 128) {
            throw new IllegalArgumentException("Contrasena invalida.");
        }
        return crearHashInterno(password);
    }

    private static String crearHashInterno(String password) {
        byte[] sal = new byte[BYTES_SAL];
        ALEATORIO.nextBytes(sal);
        byte[] hash = derivar(password.toCharArray(), sal, ITERACIONES);

        return VERSION + "$" + ITERACIONES + "$"
                + Base64.getUrlEncoder().withoutPadding().encodeToString(sal) + "$"
                + Base64.getUrlEncoder().withoutPadding().encodeToString(hash);
    }

    public static boolean verificar(String password, String hashGuardado) {
        if (password == null || hashGuardado == null || !esHashActual(hashGuardado)) {
            return false;
        }

        try {
            String[] partes = hashGuardado.split("\\$");
            if (partes.length != 4) {
                return false;
            }
            int iteraciones = Integer.parseInt(partes[1]);
            byte[] sal = Base64.getUrlDecoder().decode(partes[2]);
            byte[] esperado = Base64.getUrlDecoder().decode(partes[3]);
            byte[] calculado = derivar(password.toCharArray(), sal, iteraciones);
            return MessageDigest.isEqual(esperado, calculado);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static boolean esHashActual(String valor) {
        return valor != null && valor.startsWith(VERSION + "$");
    }

    public static void validarNuevaPassword(String password) {
        if (password == null || password.length() < 8 || password.length() > 128) {
            throw new IllegalArgumentException("La contrasena debe tener entre 8 y 128 caracteres.");
        }
    }

    private static byte[] derivar(char[] password, byte[] sal, int iteraciones) {
        PBEKeySpec especificacion = new PBEKeySpec(password, sal, iteraciones, BITS_HASH);
        try {
            return SecretKeyFactory.getInstance(ALGORITMO)
                    .generateSecret(especificacion).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No se pudo procesar la contrasena.", e);
        } finally {
            especificacion.clearPassword();
        }
    }
}
