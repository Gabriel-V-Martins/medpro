package com.medpro.medpro.infra.exception;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class TratadorDeErros {
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Void> recursoInexistente() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ErroValidacao>> dadosInvalidos(MethodArgumentNotValidException erro) {
        var campos = erro.getBindingResult().getFieldErrors().stream()
                .map(campo -> new ErroValidacao(campo.getField(), campo.getDefaultMessage()))
                .toList();
        return ResponseEntity.badRequest().body(campos);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Erro> jsonInvalido() {
        return ResponseEntity.badRequest().body(new Erro("O corpo da requisição contém JSON inválido ou dados incompatíveis."));
    }

    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<Erro> ordenacaoInvalida() {
        return ResponseEntity.badRequest().body(new Erro("Campo de ordenação inválido."));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Erro> regraDeNegocio(IllegalArgumentException erro) {
        return ResponseEntity.badRequest().body(new Erro(erro.getMessage()));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Erro> conflitoDeCadastro() {
        return ResponseEntity.status(409).body(new Erro("Os dados conflitam com um registro existente."));
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Erro> credenciaisInvalidas() {
        return ResponseEntity.status(401).body(new Erro("Login ou senha inválidos"));
    }

    private record ErroValidacao(String campo, String mensagem) {}
    private record Erro(String mensagem) {}
}
