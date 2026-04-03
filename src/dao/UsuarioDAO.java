package dao;

import modelo.UsuarioDTO;

public class UsuarioDAO {
    public void guardar(UsuarioDTO u) {
        System.out.println("Usuario guardado: " + u.getNombre());
    }
}