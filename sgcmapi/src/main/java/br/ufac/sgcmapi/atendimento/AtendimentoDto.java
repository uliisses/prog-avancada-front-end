package br.ufac.sgcmapi.atendimento;

import java.time.LocalDate;
import java.time.LocalTime;

import br.ufac.sgcmapi.validacao.grupos.Atualizar;
import br.ufac.sgcmapi.validacao.grupos.Inserir;
import br.ufac.sgcmapi.validacao.validadores.HorarioAtendimento;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

public record AtendimentoDto(
    @NotNull(groups = Atualizar.class)
    Long id,
    @NotNull
    @FutureOrPresent(groups = Inserir.class)
    LocalDate data,
    @NotNull
    @HorarioAtendimento
    LocalTime hora,
    EStatus status,
    @NotNull
    Long profissional_id,
    String profissional_nome,
    String unidade_nome,
    Long convenio_id,
    String convenio_nome,
    @NotNull
    Long paciente_id,
    String paciente_nome
) {

}
