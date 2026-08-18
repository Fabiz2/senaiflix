package com.senaiflix.config;

import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<Map<String, Object>> handlerPropertyReferencesException(PropertyReferenceException ex){
        Map<String, Object> body = Map.of("erro", "Campo de ordenação inválido",
                "mensagem", "Campos invalidos: id, titulo, diretor, anoLancamento, genero e duração");

        return ResponseEntity.badRequest().body(body);
    }
}
