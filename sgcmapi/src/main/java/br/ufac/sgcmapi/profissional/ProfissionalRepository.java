package br.ufac.sgcmapi.profissional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProfissionalRepository extends JpaRepository<Profissional, Long> {
    @Query("""
        SELECT p FROM Profissional p
        WHERE :termoBusca IS NULL
        OR p.nome LIKE %:termoBusca%
        OR p.registroConselho LIKE %:termoBusca%
        OR p.especialidade.nome LIKE %:termoBusca%
        OR p.unidade.nome LIKE %:termoBusca%
    """)
    Page<Profissional> consultar(String termoBusca, Pageable paginacao);
}
