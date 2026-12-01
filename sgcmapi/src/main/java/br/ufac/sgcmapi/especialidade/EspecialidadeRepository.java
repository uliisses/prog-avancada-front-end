package br.ufac.sgcmapi.especialidade;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EspecialidadeRepository extends JpaRepository<Especialidade, Long> {
    @Query("""
        SELECT e FROM Especialidade e
        WHERE :termoBusca IS NULL
        OR e.nome LIKE %:termoBusca%
    """)
    Page<Especialidade> consultar(String termoBusca, Pageable paginacao);
}
