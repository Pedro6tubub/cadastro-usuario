package com.pedroaz.cadastro_usuario.business;


import com.pedroaz.cadastro_usuario.infraestructure.entity.Usuario;
import com.pedroaz.cadastro_usuario.infraestructure.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public void salvarUsuario (Usuario usuario){
        repository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorId(Integer Id){
        return repository.findById(Id).orElseThrow(
                () -> new RuntimeException("Id nao encontrado")
        );
    }

    public void deletaUsuarioPorId(Integer Id){
        repository.deleteById(Id);
    }

    public void atualizarUsuarioPorId(Integer Id, Usuario usuario){

        Usuario usuarioEntity = buscarUsuarioPorId(Id);
        Usuario usuarioAtualizado = Usuario.builder()
                .id(usuarioEntity.getId())
                .email(usuario.getEmail() != null ? usuario.getEmail() :
                        usuarioEntity.getEmail())
                .nome(usuario.getNome() != null ? usuario.getNome() :
                        usuarioEntity.getNome())
                .telefone(usuario.getTelefone() != null ? usuario.getTelefone() :
                        usuarioEntity.getTelefone())
                .build();

        repository.saveAndFlush(usuarioAtualizado);

    }

}
