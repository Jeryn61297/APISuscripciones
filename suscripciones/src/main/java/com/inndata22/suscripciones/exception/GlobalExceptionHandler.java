package com.inndata22.suscripciones.exception;


import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 404: Suscripcion no encontrada
    @ExceptionHandler(SuscripcionNoEncontradaException.class)
    public ResponseEntity<Map<String, Object>> manejarNoEncontrada(
        SuscripcionNoEncontradaException ex,
        HttpServletRequest request) {
            return construirRespuesta(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI()
            );
        }

    // 409: Intento de renovar una suscripcion inactiva
    @ExceptionHandler(SuscripcionInactivaException.class)
    public ResponseEntity<Map<String, Object>> manejarInactiva(
        SuscripcionInactivaException ex,
        HttpServletRequest request) {
            return construirRespuesta(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request.getRequestURI()
            );
        }

    // 400: DATOS ENVIADOS NO CUMPLEN VALIDACION
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarValidaciones(
        MethodArgumentNotValidException ex,
        HttpServletRequest request ) {
            Map<String, String> errores = new LinkedHashMap<>();

            ex.getBindingResult().getFieldErrors().forEach(error -> 
                errores.put(error.getField(), error.getDefaultMessage()));

                Map<String, Object> respuesta = new LinkedHashMap<>();
                respuesta.put("fecha", LocalDateTime.now());
                respuesta.put("status", HttpStatus.BAD_REQUEST.value());
                respuesta.put("error", "Error de validacion");
                respuesta.put("mensaje", "verifica los datos enviados");
                respuesta.put("detalles", errores);
                respuesta.put("ruta", request.getRequestURI());

                return ResponseEntity.badRequest().body(respuesta);

    }

    //409 CONFLICTO CON UNA RESTRICCION DE LA BD
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> manejarIntegridad(
        DataIntegrityViolationException ex,
        HttpServletRequest request) {
            return construirRespuesta(
                HttpStatus.CONFLICT,
                "No se pudo guardar el registro porque existe un conflicto con los datos.",
                request.getRequestURI()
            );
        }

        //500: ERROR INESPERADO
        @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> manejarErrorGeneral(
            Exception ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Ocurrio un error interno en el servidor.",
                request.getRequestURI()
        );
    }

    // METODO PARA RESPUESTAS DE ERROR
    private ResponseEntity<Map<String, Object>> construirRespuesta(
            HttpStatus estado,
            String mensaje,
            String ruta) {

        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("fecha", LocalDateTime.now());
        respuesta.put("status", estado.value());
        respuesta.put("error", estado.getReasonPhrase());
        respuesta.put("mensaje", mensaje);
        respuesta.put("ruta", ruta);

        return ResponseEntity.status(estado).body(respuesta);
    }
}
