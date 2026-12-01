package br.ufac.sgcmapi.validacao.validadores;

import java.time.LocalTime;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class HorarioAtendimentoValidador implements ConstraintValidator<HorarioAtendimento, LocalTime> {
    @Override
    public boolean isValid(LocalTime hora, ConstraintValidatorContext context) {
        if (hora == null) {
            return true;
        }
        var limiteInicial = LocalTime.of(14, 0);
        var limiteFinal = LocalTime.of(20, 0);
        return !hora.isBefore(limiteInicial) && !hora.isAfter(limiteFinal);
    }
}
