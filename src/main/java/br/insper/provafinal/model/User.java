package br.insper.provafinal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@Entity
@Table(name = "tb_users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String cpf;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role papel;

    @JsonIgnore
    @ManyToMany(mappedBy = "usuarios")
    private Set<Evento> eventos = new HashSet<>();

    public User() {}

    public User(String nome, String cpf, Role papel) {
        this.nome = nome;
        this.cpf = cpf;
        this.papel = papel;
    }

    @PreRemove
    private void removerAssociacoes() {
        for (Evento evento : this.eventos) {
            evento.getUsuarios().remove(this);
        }
    }

}