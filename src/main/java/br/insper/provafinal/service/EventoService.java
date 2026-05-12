package br.insper.provafinal.service;

import br.insper.provafinal.model.Evento;
import br.insper.provafinal.model.User;
import br.insper.provafinal.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private UserService userService;

    public Evento criarEvento(Evento evento) {
        return eventoRepository.save(evento);
    }

    public List<Evento> listarEventos() {
        return eventoRepository.findAll();
    }

    public Evento buscarPorId(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "esse evento não foi encontrado."));
    }

    public Evento associarUsuario(Long eventoId, Long userId) {
        Evento evento = buscarPorId(eventoId);
        User user = userService.buscarPorId(userId);

        evento.adicionarUsuario(user);
        return eventoRepository.save(evento);
    }

    public void deletarEvento(Long id) {
        Evento evento = buscarPorId(id);
        eventoRepository.delete(evento);
    }
}