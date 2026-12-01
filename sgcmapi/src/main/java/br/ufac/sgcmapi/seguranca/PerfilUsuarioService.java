package br.ufac.sgcmapi.seguranca;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.ufac.sgcmapi.usuario.UsuarioService;

@Service
public class PerfilUsuarioService implements UserDetailsService {
    private final UsuarioService servico;

    public PerfilUsuarioService(UsuarioService servico) {
        this.servico = servico;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        var usuario = servico.consultarPorNomeUsuario(username);
        if (usuario == null) {
            throw new UsernameNotFoundException("Usuário não encontrado: " + username);
        }
        return User.withUsername(usuario.getNomeUsuario())
            .password(usuario.getSenha())
            .authorities(usuario.getPapel().name())
            .disabled(!usuario.isAtivo())
            .build();
    }
}
