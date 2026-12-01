package br.ufac.sgcmapi.profissional;

import br.ufac.sgcmapi.validacao.grupos.Atualizar;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ProfissionalDto(
    @NotNull(groups = Atualizar.class)
    Long id,
    @NotBlank
    String nome,
    @NotBlank
    @Email(message = "deve estar no formato usuario@dominio.com")
    String email,
    @NotBlank
    String registroConselho,
    @NotBlank
    @Pattern(
        regexp = "^\\(\\d{2}\\) \\d{4,5}-\\d{4}$",
        message = "deve seguir o formato (55) 55555-5555"
    )
    String telefone,
    @NotNull
    Long especialidade_id,
    String especialidade_nome,
    @NotNull
    Long unidade_id,
    String unidade_nome
) {

}
