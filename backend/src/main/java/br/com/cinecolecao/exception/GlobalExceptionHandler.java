
package br.com.cinecolecao.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Trata filmes não encontrados
    @ExceptionHandler(FilmeNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> tratarFilmeNaoEncontrado(
            FilmeNaoEncontradoException exception) {

        Map<String, String> resposta = Map.of(
                "erro", exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resposta);
    }

    // Trata mídias físicas não encontradas
    @ExceptionHandler(MidiaFisicaNaoEncontradaException.class)
    public ResponseEntity<Map<String, String>> tratarMidiaFisicaNaoEncontrada(
            MidiaFisicaNaoEncontradaException exception) {

        Map<String, String> resposta = Map.of(
                "erro", exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resposta);
    }

    // Trata registros de ocorrência não encontrados
    @ExceptionHandler(RegistroOcorrenciaNaoEncontradaException.class)
    public ResponseEntity<Map<String, String>> tratarRegistroOcorrenciaNaoEncontrado(
            RegistroOcorrenciaNaoEncontradaException exception) {

        Map<String, String> resposta = Map.of(
                "erro", exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resposta);
    }

    // Trata tentativas de exclusão não permitidas
    @ExceptionHandler(ExclusaoNaoPermitidaException.class)
    public ResponseEntity<Map<String, String>> tratarExclusaoNaoPermitida(
            ExclusaoNaoPermitidaException exception) {

        Map<String, String> resposta = Map.of(
                "erro", exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(resposta);
    }
}
