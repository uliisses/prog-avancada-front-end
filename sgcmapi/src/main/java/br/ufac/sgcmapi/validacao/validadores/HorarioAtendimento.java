package br.ufac.sgcmapi.validacao.validadores;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = HorarioAtendimentoValidador.class)
public @interface HorarioAtendimento {
    String message() default "fora do intervalo de atendimento (14:00h -20:00h)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
