package br.ufac.sgcmapi.atendimento;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AtendimentoService {
    private final AtendimentoRepository repo;

    public AtendimentoService(AtendimentoRepository repo) {
        this.repo = repo;
    }

    public Page<Atendimento> consultar(String termoBusca, List<EStatus> status, Pageable paginacao) {
        if (termoBusca != null) {
            termoBusca = termoBusca.trim();
        }
        return repo.consultar(termoBusca, status, paginacao);
    }

    public Atendimento consultar(Long id) {
        if (id == null) {
            return null;
        }
        return repo.findById(id).orElse(null);
    }

    public Atendimento salvar(Atendimento objeto) {
        if (objeto == null) {
            return null;
        }
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return repo.save(objeto);
    }

    public void cancelar(Long id) {
        var registro = consultar(id);
        if (registro != null) {
            registro.setStatus(EStatus.CANCELADO);
            salvar(registro);
        }
    }

    public Atendimento atualizarStatus(Long id) {
        var registro = consultar(id);
        if (registro != null) {
            var novoStatus = registro.getStatus().proximo();
            registro.setStatus(novoStatus);
            registro = salvar(registro);
        }
        return registro;
    }

    public List<LocalTime> consultarHorariosOcupadosProfissional(Long id, LocalDate data) {
        return repo.consultarHorariosOcupadosProfissional(id, data);
    }

    public List<LocalTime> consultarHorariosOcupadosPaciente(Long id, LocalDate data) {
        return repo.consultarHorariosOcupadosPaciente(id, data);
    }
}
