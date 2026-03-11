package com.pedroaz.cadastro_usuario.infraestructure.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.lang.Contract;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "Usuario")
@Entity
public class Usuario {

    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Integer id;

    @Column (name = "email", unique = true)
    private String email;

    @Column (name = "nome")
    private String nome;

    @Column (name = "telefone")
    private String telefone;


}
