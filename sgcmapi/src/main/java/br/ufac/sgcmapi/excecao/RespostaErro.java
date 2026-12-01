package br.ufac.sgcmapi.excecao;

import java.util.List;

public record RespostaErro(String excecao, List<String> erros) {

}
