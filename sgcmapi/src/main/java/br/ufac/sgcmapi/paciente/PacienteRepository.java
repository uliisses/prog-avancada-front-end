package br.ufac.sgcmapi.paciente;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    @Query("""
        SELECT p FROM Paciente p
        WHERE :termoBusca IS NULL
        OR p.nome LIKE %:termoBusca%
        OR p.email LIKE %:termoBusca%
        OR p.telefone LIKE %:termoBusca%
        OR p.cep LIKE %:termoBusca%
        OR p.endereco LIKE %:termoBusca%
        OR p.cidade LIKE %:termoBusca%
        OR p.estado LIKE %:termoBusca%
        OR p.cpf LIKE %:termoBusca%
    """)
    Page<Paciente> consultar(String termoBusca, Pageable paginacao);
}
