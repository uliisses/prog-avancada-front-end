package br.ufac.sgcmapi.convenio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ConvenioRepository extends JpaRepository<Convenio, Long> {
    @Query("""
        SELECT c FROM Convenio c
        WHERE :termoBusca IS NULL
        OR c.nome LIKE %:termoBusca%
        OR c.razaoSocial LIKE %:termoBusca%
        OR c.cnpj LIKE %:termoBusca%
        OR c.representante LIKE %:termoBusca%
        OR c.email LIKE %:termoBusca%
        OR c.telefone LIKE %:termoBusca%
    """)
    Page<Convenio> consultar(String termoBusca, Pageable paginacao);
}
