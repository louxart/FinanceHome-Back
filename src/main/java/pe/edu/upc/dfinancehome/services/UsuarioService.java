package pe.edu.upc.dfinancehome.services;

import pe.edu.upc.dfinancehome.entities.Usuario;

import java.util.List;

public interface UsuarioService {

    Usuario registrar(Usuario usuario);

    Usuario actualizar(Usuario usuario);

    void eliminar(int idUsuario);

    Usuario obtenerPorId(int idUsuario);

    List<Usuario> listar();
}
