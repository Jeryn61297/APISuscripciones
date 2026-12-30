package com.inndata22.suscripciones.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.inndata22.suscripciones.dto.SuscripcionRequest;
import com.inndata22.suscripciones.dto.SuscripcionResponse;
import com.inndata22.suscripciones.service.SuscripcionService;

@RestController
@RequestMapping("/api/suscripciones")
public class SuscripcionController {

    private final SuscripcionService service;

    //INYECCION POR CONSTRUCTOR
    public SuscripcionController(SuscripcionService service) {
        this.service = service;
    }

    // GET: LISTAR TODAS LAS SUSCRIPCIONES
    @GetMapping
    public ResponseEntity<List<SuscripcionResponse>> listarTodas() {
        List<SuscripcionResponse> suscripciones = service.listarTodas();

        return ResponseEntity.ok(suscripciones);
    }

    // GET: BUSCAR SUSCRIPCION POR CODIGO
    @GetMapping("/{codigo}")
    public ResponseEntity<SuscripcionResponse> buscarPorCodigo(
        @PathVariable String codigo) {
        SuscripcionResponse respuesta = service.buscarPorCodigo(codigo);
        return ResponseEntity.ok(respuesta);
    }

    // POST: CREAR UNA NUEVA SUSCRIPCION
    @PostMapping
    public ResponseEntity<SuscripcionResponse> crear(
        @Valid 
        @RequestBody SuscripcionRequest request) {
            SuscripcionResponse respuesta = 
            service.crear(request);

            URI ubicacion = URI.create("/api/suscripciones/" + respuesta.getCodigo());

            return ResponseEntity.created(ubicacion).body(respuesta);
    }

    // POST: RENOVAR UNA SUSCRIPCION
    @PostMapping("/{codigo}/renovar")
    public ResponseEntity<SuscripcionResponse> renovar(
        @PathVariable String codigo) {
            SuscripcionResponse respuesta = 
            service.renovar(codigo);

            return ResponseEntity.ok(respuesta);
    }   
}
