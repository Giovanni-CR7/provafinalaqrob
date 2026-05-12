package br.insper.provafinal.dto;

import br.insper.provafinal.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequestDTO(
        @NotBlank(message = "é obrgatório passar o nome")
        String nome,

        @NotBlank(message = "é obrgatório passar o cpf")
        String cpf,

        @NotNull(message = "O papel (ADMIN ou USER) é obrigatório")
        Role papel
) {}