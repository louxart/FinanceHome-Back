package pe.edu.upc.dfinancehome.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.dfinancehome.dto.LoginDTO;
import pe.edu.upc.dfinancehome.entities.Usuario;
import pe.edu.upc.dfinancehome.repositories.UsuarioRepository;
import pe.edu.upc.dfinancehome.services.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listar();
    }

    @GetMapping("/{id}")
    public Usuario obtenerPorId(@PathVariable("id") int id) {
        return usuarioService.obtenerPorId(id);
    }

    @PostMapping
    public Usuario registrar(@RequestBody Usuario usuario) {
        return usuarioService.registrar(usuario);
    }

    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable("id") int id, @RequestBody Usuario usuario) {
        usuario.setIdUsuario(id);
        return usuarioService.actualizar(usuario);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        usuarioService.eliminar(id);
    }

    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody LoginDTO loginDTO) {
        return usuarioRepository              // <-- minúscula, el campo @Autowired
                .findByEmail(loginDTO.getEmail())
                .filter(u -> u.getPasswordHash().equals(loginDTO.getPassword()))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(401).build());
    }


}
