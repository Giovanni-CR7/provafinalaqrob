package br.insper.provafinal.repository;

import br.insper.provafinal.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}