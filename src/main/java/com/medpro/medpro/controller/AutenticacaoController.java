package com.medpro.medpro.controller;

import com.medpro.medpro.infra.security.TokenService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class AutenticacaoController {
    private final AuthenticationManager manager;
    private final TokenService tokens;

    @PostMapping
    public ResponseEntity<DadosTokenJWT> login(@RequestBody @Valid DadosAutenticacao dados) {
        var entrada = UsernamePasswordAuthenticationToken.unauthenticated(dados.login(), dados.senha());
        var autenticacao = manager.authenticate(entrada);
        return ResponseEntity.ok(new DadosTokenJWT(tokens.gerarToken(autenticacao.getName())));
    }

    public record DadosAutenticacao(@NotBlank String login, @NotBlank String senha) {}
    public record DadosTokenJWT(String token) {}
}
