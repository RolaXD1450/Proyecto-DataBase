package util;

import singleton.ConexionBD;

public class PruebaConexion {

    public static void main(String[] args) {

        ConexionBD.getInstancia().getConexion();

    }

}
