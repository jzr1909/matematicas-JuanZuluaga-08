package com.sena.adso.exception;

import com.sena.adso.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SolicitudInvalidaException.class)
    public ResponseEntity<ErrorResponse> manejarSolicitudInvalida(SolicitudInvalidaException ex) {
        ErrorResponse body = new ErrorResponse("SOLICITUD_INVALIDA", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> manejarJsonInvalido(HttpMessageNotReadableException ex) {
        ErrorResponse body = new ErrorResponse("SOLICITUD_INVALIDA", "La solicitud JSON no es valida o tiene tipos incorrectos");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(DatosRechazadosException.class)
    public ResponseEntity<ErrorResponse> manejarDatosRechazados(DatosRechazadosException ex) {
        ErrorResponse body = new ErrorResponse("DATOS_RECHAZADOS", ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(body);
    }

    @ExceptionHandler(ProveedorNoDisponibleException.class)
    public ResponseEntity<ErrorResponse> manejarProveedorNoDisponible(ProveedorNoDisponibleException ex) {
        ErrorResponse body = new ErrorResponse("PROVEEDOR_NO_DISPONIBLE", ex.getMessage());
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body);
    }
}
