package pe.edu.upc.dfinancehome.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.dfinancehome.entities.Usuario;
import pe.edu.upc.dfinancehome.repositories.UsuarioRepository;
import pe.edu.upc.dfinancehome.services.UsuarioService;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public Usuario registrar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario actualizar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public void eliminar(int idUsuario) {
        usuarioRepository.deleteById(idUsuario);
    }

    @Override
    public Usuario obtenerPorId(int idUsuario) {
        return usuarioRepository.findById(idUsuario).orElse(null);
    }

    @Override
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }
}
