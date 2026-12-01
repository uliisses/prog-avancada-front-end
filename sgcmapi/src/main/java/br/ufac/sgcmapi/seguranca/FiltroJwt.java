package br.ufac.sgcmapi.seguranca;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.WebUtils;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class FiltroJwt extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final PerfilUsuarioService perfilUsuarioService;

    public FiltroJwt(
            JwtService jwtService,
            PerfilUsuarioService perfilUsuarioService) {
        this.jwtService = jwtService;
        this.perfilUsuarioService = perfilUsuarioService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        var cookie = WebUtils.getCookie(request, JwtService.TOKEN_ACESSO);
        if (cookie != null) {
            var tokenValidado = jwtService.validarToken(cookie.getValue(), JwtService.TIPO_ACESSO);
            if (tokenValidado != null) {
                var usuario = perfilUsuarioService.loadUserByUsername(tokenValidado.getSubject());
                var loginToken = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(loginToken);
            }
        }
        filterChain.doFilter(request, response);
    }
}
