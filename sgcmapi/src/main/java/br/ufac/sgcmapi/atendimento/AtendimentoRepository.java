package br.ufac.sgcmapi.atendimento;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface AtendimentoRepository extends JpaRepository<Atendimento, Long> {
    @Query("""
        SELECT a FROM Atendimento a
        LEFT JOIN a.convenio c
        WHERE (:termoBusca IS NULL
        OR a.profissional.nome LIKE %:termoBusca%
        OR a.paciente.nome LIKE %:termoBusca%
        OR c.nome LIKE %:termoBusca%
        OR a.profissional.unidade.nome LIKE %:termoBusca%)
        AND (:status IS NULL OR a.status IN :status)
    """)
    Page<Atendimento> consultar(String termoBusca, List<EStatus> status, Pageable paginacao);

    @Query("""
        SELECT a.hora FROM Atendimento a
        WHERE a.profissional.id = :id
        AND a.data = :data
        AND a.status <> 'CANCELADO'
        ORDER BY a.hora
    """)
    List<LocalTime> consultarHorariosOcupadosProfissional(Long id, LocalDate data);

    @Query("""
        SELECT a.hora FROM Atendimento a
        WHERE a.paciente.id = :id
        AND a.data = :data
        AND a.status <> 'CANCELADO'
        ORDER BY a.hora
    """)
    List<LocalTime> consultarHorariosOcupadosPaciente(Long id, LocalDate data);
}
