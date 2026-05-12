package br.insper.provafinal.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@Entity
@Table(name = "tb_eventos")
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private LocalDateTime data;

    @ManyToMany
    @JoinTable(
            name = "evento_user",
            joinColumns = @JoinColumn(name = "evento_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> usuarios = new HashSet<>();

    public Evento() {}

    public Evento(String nome, LocalDateTime data) {
        this.nome = nome;
        this.data = data;
    }

    public void adicionarUsuario(User user) {
        this.usuarios.add(user);
        user.getEventos().add(this);
    }

}
