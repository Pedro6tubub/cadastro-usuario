package com.pedroaz.cadastro_usuario.controller;

import com.pedroaz.cadastro_usuario.business.UsuarioService;
import com.pedroaz.cadastro_usuario.infraestructure.entity.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario){
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarUsuarioPorId (@PathVariable Integer Id){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorId(Id));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletaUsuarioPorId (@RequestParam Integer Id){
        usuarioService.deletaUsuarioPorId(Id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorId (@RequestParam Integer Id,
                                                       @RequestBody Usuario usuario){
        usuarioService.atualizarUsuarioPorId(Id, usuario);
        return ResponseEntity.ok().build();
    }
}
