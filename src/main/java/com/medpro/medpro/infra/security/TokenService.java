package com.medpro.medpro.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class TokenService {
    private static final String EMISSOR = "API MedPro";
    private final Algorithm algoritmo;
    private final JWTVerifier verificador;

    public TokenService(@Value("${api.security.token.secret}") String segredo) {
        if (segredo.isBlank()) {
            byte[] chave = new byte[32];
            new SecureRandom().nextBytes(chave);
            algoritmo = Algorithm.HMAC256(chave);
        } else {
            algoritmo = Algorithm.HMAC256(segredo);
        }
        verificador = JWT.require(algoritmo).withIssuer(EMISSOR).build();
    }

    public String gerarToken(String login) {
        return JWT.create()
                .withIssuer(EMISSOR)
                .withSubject(login)
                .withExpiresAt(Instant.now().plus(2, ChronoUnit.HOURS))
                .sign(algoritmo);
    }

    public String getSubject(String token) {
        return verificador.verify(token).getSubject();
    }
}
