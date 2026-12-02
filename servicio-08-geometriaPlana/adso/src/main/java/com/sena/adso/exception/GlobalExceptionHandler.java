package com.sena.adso.exception;

import com.sena.adso.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public static class ErrorNegocioException extends RuntimeException {

        private final String codigo;

        public ErrorNegocioException(String codigo, String mensaje) {
            super(mensaje);
            this.codigo = codigo;
        }

        public String getCodigo() {
            return codigo;
        }
    }

    @ExceptionHandler(ErrorNegocioException.class)
    public ResponseEntity<ErrorResponse> manejarErrorNegocio(ErrorNegocioException ex) {
        ErrorResponse error = new ErrorResponse(ex.getCodigo(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> manejarSolicitudInvalida(HttpMessageNotReadableException ex) {
        ErrorResponse error = new ErrorResponse(
                "SOLICITUD_INVALIDA",
                "La solicitud JSON es inválida o contiene tipos de datos incorrectos."
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
