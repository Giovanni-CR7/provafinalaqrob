package br.insper.provafinal.controller;

import br.insper.provafinal.model.Evento;
import br.insper.provafinal.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @GetMapping
    public List<Evento> listar() {
        return eventoService.listarEventos();
    }

    @GetMapping("/{id}")
    public Evento buscar(@PathVariable Long id) {
        return eventoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Evento criar(@RequestBody Evento evento) {
        return eventoService.criarEvento(evento);
    }

    // endpoint que vai associar um utilizador a um evento
    @PostMapping("/{eventoId}/usuarios/{userId}")
    public Evento associarUsuario(@PathVariable Long eventoId, @PathVariable Long userId) {
        return eventoService.associarUsuario(eventoId, userId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        eventoService.deletarEvento(id);
    }
}