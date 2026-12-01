package br.ufac.sgcmapi.excecao;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerExcecoes {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespostaErro> processarErroValidacao(MethodArgumentNotValidException excecao) {
        var nomeExcecao = excecao.getClass().getSimpleName();
        var erros = excecao.getBindingResult().getFieldErrors().stream()
            .map(erro -> erro.getField() + " " + erro.getDefaultMessage())
            .toList();
        var resposta = new RespostaErro(nomeExcecao, erros);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resposta);
    }
}
