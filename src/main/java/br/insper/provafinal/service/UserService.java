package br.insper.provafinal.service;

import br.insper.provafinal.dto.UserRequestDTO;
import br.insper.provafinal.model.User;
import br.insper.provafinal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User criarUsuario(UserRequestDTO dto) {
        if (userRepository.findByCpf(dto.cpf()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "esse cpf já foi cadastrado.");
        }
        User user = new User();
        user.setNome(dto.nome());
        user.setCpf(dto.cpf());
        user.setPapel(dto.papel());
        return userRepository.save(user);
    }

    public List<User> listarUsuarios() {
        return userRepository.findAll();
    }

    public User buscarPorId(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "esse usuário não foi encontrado."));
    }

    public void deletarUsuario(Long id) {
        User user = buscarPorId(id);
        userRepository.delete(user);
    }
}