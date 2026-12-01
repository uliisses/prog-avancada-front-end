package br.ufac.sgcmapi.seguranca;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;

@Service
public class JwtService {
    @Value("${jwt.segredo}")
    private String segredo;

    public final static String TOKEN_ACESSO = "TOKEN-ACESSO";
    public final static String TOKEN_RENOVACAO = "TOKEN-RENOVACAO";
    public final static String TIPO_ACESSO = "acesso";
    public final static String TIPO_RENOVACAO = "renovacao";

    private String criarToken(String nomeUsuario, String tipo, Long tempoExpiracao) {
        var alg = Algorithm.HMAC256(segredo);
        var token = JWT.create()
            .withIssuer("SGCM")
            .withSubject(nomeUsuario)
            .withClaim("tipo", tipo)
            .withIssuedAt(Instant.now())
            .withExpiresAt(Instant.now().plusSeconds(tempoExpiracao))
            .sign(alg);
        return token;
    }

    public String criarTokenAcesso(String nomeUsuario) {
        return criarToken(nomeUsuario, TIPO_ACESSO, 60L);
    }

    public String criarTokenRenovacao(String nomeUsuario) {
        return criarToken(nomeUsuario, TIPO_RENOVACAO, 600L);
    }

    public DecodedJWT validarToken(String token, String tipo) {
        try {
            var alg = Algorithm.HMAC256(segredo);
            var tokenDecodificado = JWT.require(alg)
                .withIssuer("SGCM")
                .withClaim("tipo", tipo)
                .build()
                .verify(token);
            return tokenDecodificado;
        } catch (JWTVerificationException e) {
            return null;
        }
    }
}
