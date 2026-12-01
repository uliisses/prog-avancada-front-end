package br.ufac.sgcmapi.seguranca;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.ufac.sgcmapi.usuario.UsuarioDto;
import br.ufac.sgcmapi.usuario.UsuarioMapper;
import br.ufac.sgcmapi.usuario.UsuarioService;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/autenticacao")
public class LoginController {
    @Value("${cookie.seguro}")
    private boolean cookieSeguro;

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UsuarioService usuarioService;
    private final UsuarioMapper usuarioMapper;

    public LoginController(
            AuthenticationManager authManager,
            JwtService jwtService,
            UsuarioService usuarioService,
            UsuarioMapper usuarioMapper) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.usuarioService = usuarioService;
        this.usuarioMapper = usuarioMapper;
    }

    private ResponseCookie criarCookie(String nome, String conteudo, String path, long maxAge) {
        return ResponseCookie.from(nome, conteudo)
            .httpOnly(true)
            .secure(cookieSeguro)
            .sameSite("Strict")
            .path(path)
            .maxAge(maxAge)
            .build();
    }

    private void adicionarCookies(HttpServletResponse resposta, String tokenAcesso, String tokenRenovacao, long maxAge) {
        var cookieAcesso = criarCookie(JwtService.TOKEN_ACESSO, tokenAcesso, "/", maxAge);
        var cookieRenovacao = criarCookie(JwtService.TOKEN_RENOVACAO, tokenRenovacao, "/autenticacao", maxAge);

        resposta.addHeader(HttpHeaders.SET_COOKIE, cookieAcesso.toString());
        resposta.addHeader(HttpHeaders.SET_COOKIE, cookieRenovacao.toString());
    }

    @PostMapping("/login")
    public ResponseEntity<UsuarioDto> login(@RequestBody LoginDto login, HttpServletResponse resposta) {
        var loginToken = new UsernamePasswordAuthenticationToken(login.nomeUsuario(), login.senha());
        try {
            authManager.authenticate(loginToken);
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        var usuario = usuarioService.consultarPorNomeUsuario(login.nomeUsuario());
        var dto = usuarioMapper.toDto(usuario);
        var tokenAcesso = jwtService.criarTokenAcesso(login.nomeUsuario());
        var tokenRenovacao = jwtService.criarTokenRenovacao(login.nomeUsuario());
        adicionarCookies(resposta, tokenAcesso, tokenRenovacao, 86400L);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @PostMapping("/renovar")
    public ResponseEntity<Void> renovar(
            @CookieValue(name = JwtService.TOKEN_RENOVACAO, required = false) String token,
            HttpServletResponse resposta) {
        var tokenValidado = jwtService.validarToken(token, JwtService.TIPO_RENOVACAO);
        if (tokenValidado == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        var tokenAcesso = jwtService.criarTokenAcesso(tokenValidado.getSubject());
        var tokenRenovacao = jwtService.criarTokenRenovacao(tokenValidado.getSubject());
        adicionarCookies(resposta, tokenAcesso, tokenRenovacao, 86400L);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletResponse resposta) {
        adicionarCookies(resposta, "", "", 0L);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
