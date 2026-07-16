package util;

import daoimpl.TipoUsuarioDAOImpl;
import java.util.List;
import model.TipoUsuario;

public class PruebaTipoUsuario {

    public static void main(String[] args) {

        TipoUsuarioDAOImpl dao = new TipoUsuarioDAOImpl();

        List<TipoUsuario> lista = dao.listar();

        for (TipoUsuario tipo : lista) {

            System.out.println(
                    tipo.getIdTipoUsuario() + " - " + tipo.getNombre()
            );

        }

    }

}