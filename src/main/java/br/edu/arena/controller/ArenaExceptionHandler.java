package br.edu.arena.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class ArenaExceptionHandler {
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Erro> tratarJsonInvalido() {
        return erro(HttpStatus.BAD_REQUEST, "Erro de validação", "O corpo JSON está inválido.",
                "Confira os campos, os valores das habilidades e os nomes dos enums no README.");
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<Erro> tratarHeaderAusente() {
        return erro(HttpStatus.BAD_REQUEST, "Erro de validação", "Header obrigatório ausente.",
                "Informe o header X-Team-Key.");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Erro> tratarIdInvalido() {
        return erro(HttpStatus.BAD_REQUEST, "Erro de validação", "ID inválido.",
                "Use um ID numérico na rota.");
    }

    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<Erro> tratarArenaIndisponivel() {
        return erro(HttpStatus.BAD_GATEWAY, "Falha de conexão", "A arena não respondeu.",
                "Consulte a arena antes de reenviar uma operação de escrita.");
    }

    private ResponseEntity<Erro> erro(HttpStatus status, String tipo, String mensagem, String detalhe) {
        return ResponseEntity.status(status)
                .body(new Erro(LocalDateTime.now(), status.value(), tipo, mensagem, List.of(detalhe)));
    }

    public record Erro(LocalDateTime timestamp, int status, String erro, String mensagem,
                       List<String> detalhes) {}
}
