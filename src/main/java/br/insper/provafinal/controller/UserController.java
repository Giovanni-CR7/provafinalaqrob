package br.insper.provafinal.controller;

import br.insper.provafinal.dto.UserRequestDTO;
import br.insper.provafinal.model.User;
import br.insper.provafinal.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> listar() {
        return userService.listarUsuarios();
    }

    @GetMapping("/{id}")
    public User buscar(@PathVariable Long id) {
        return userService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User criar(@RequestBody @Valid UserRequestDTO dto) {
        return userService.criarUsuario(dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        userService.deletarUsuario(id);
    }
}