package br.ufac.sgcmapi.usuario;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public Page<Usuario> consultar(String termoBusca, Pageable paginacao) {
        if (termoBusca != null) {
            termoBusca = termoBusca.trim();
        }
        return repo.consultar(termoBusca, paginacao);
    }

    public Usuario consultar(Long id) {
        if (id == null) {
            return null;
        }
        return repo.findById(id).orElse(null);
    }

    public Usuario consultarPorNomeUsuario(String nomeUsuario) {
        if (nomeUsuario == null) {
            return null;
        }
        return repo.findByNomeUsuario(nomeUsuario);
    }

    public Usuario salvar(Usuario objeto) {
        if (objeto == null) {
            return null;
        }
        if (objeto.getSenha() != null && !objeto.getSenha().isBlank()) {
            var passEncoder = new BCryptPasswordEncoder();
            var senhaCriptografada = passEncoder.encode(objeto.getSenha());
            objeto.setSenha(senhaCriptografada);
        } else if (objeto.getId() != null) {
            var usuarioExistente = consultar(objeto.getId());
            if (usuarioExistente != null) {
                objeto.setSenha(usuarioExistente.getSenha());
            }
        }
        return repo.save(objeto);
    }

    public void remover(Long id) {
        if (id == null) {
            return;
        }
        repo.deleteById(id);
    }
}
