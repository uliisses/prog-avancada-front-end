package br.ufac.sgcmapi.convenio;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ConvenioService {
    private final ConvenioRepository repo;
    private static final Logger log = LoggerFactory.getLogger(ConvenioService.class);

    public ConvenioService(ConvenioRepository repo) {
        this.repo = repo;
    }

    public Page<Convenio> consultar(String termoBusca, Pageable paginacao) {
        if (termoBusca != null) {
            termoBusca = termoBusca.trim();
        }
        return repo.consultar(termoBusca, paginacao);
    }

    public Convenio consultar(Long id) {
        if (id == null) {
            return null;
        }
        return repo.findById(id).orElse(null);
    }

    public Convenio salvar(Convenio objeto) {
        if (objeto == null) {
            return null;
        }
        return repo.save(objeto);
    }

    public void remover(Long id) {
        if (id == null) {
            return;
        }
        repo.deleteById(id);
    }

    public void verificarRegistroAns() {
        var url = "https://www.ans.gov.br/operadoras-entity/v1/operadoras";
        var convenios = consultar(null, Pageable.unpaged());
        convenios.forEach(convenio -> {
            var cnpjSemFormatacao = convenio.getCnpj().replaceAll("[^0-9]", "");
            var cliente = RestClient.create();
            var resultado = cliente.get()
                .uri(url + "?cnpj=" + cnpjSemFormatacao)
                .retrieve()
                .body(RespostaAns.class);
            if (resultado != null && !resultado.content().isEmpty()) {
                var item = resultado.content().get(0);
                convenio.setAtivo(item.ativa());
                salvar(convenio);
                log.info("{}: ativo = {}", convenio.getNome(), item.ativa());
            }
        });
    }
}
