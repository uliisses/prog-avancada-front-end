package br.ufac.sgcmapi.usuario;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    @Query("""
        SELECT u FROM Usuario u
        WHERE :termoBusca IS NULL
        OR u.nomeCompleto LIKE %:termoBusca%
        OR u.nomeUsuario LIKE %:termoBusca%
    """)
    Page<Usuario> consultar(String termoBusca, Pageable paginacao);

    Usuario findByNomeUsuario(String nomeUsuario);
}
