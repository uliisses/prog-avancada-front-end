package br.ufac.sgcmapi.usuario;

import br.ufac.sgcmapi.validacao.grupos.Atualizar;
import br.ufac.sgcmapi.validacao.grupos.Inserir;
import br.ufac.sgcmapi.validacao.validadores.Senha;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioDto(
    @NotNull(groups = Atualizar.class)
    Long id,
    String nomeCompleto,
    @NotBlank
    String nomeUsuario,
    @NotBlank(groups = Inserir.class)
    @Senha
    String senha,
    @NotNull
    EPapel papel,
    boolean ativo
) {

}
