package com.inndata22.suscripciones.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.inndata22.suscripciones.dto.SuscripcionRequest;
import com.inndata22.suscripciones.dto.SuscripcionResponse;
import com.inndata22.suscripciones.entity.Suscripcion;
import com.inndata22.suscripciones.exception.SuscripcionInactivaException;
import com.inndata22.suscripciones.exception.SuscripcionNoEncontradaException;
import com.inndata22.suscripciones.repository.SuscripcionRepository;



@Service
@Transactional
public class SuscripcionService {

    private final SuscripcionRepository repository;

    //Inyeccion de dependencias
    public SuscripcionService(SuscripcionRepository repository) {
        this.repository = repository;
    }

    //LISTAR TODAS LAS SUSCRIPCIONES
    @Transactional(readOnly = true)
    public List<SuscripcionResponse> listarTodas(){
        return repository.findAll()
        .stream()
        .map(this::convertirAResponse)
        .toList();
    }

    //BUSCA SUSCRIPCION POR CODIGO
    @Transactional(readOnly = true)
    public SuscripcionResponse buscarPorCodigo(String codigo) {
        Suscripcion suscripcion = repository.findByCodigo(codigo)
        .orElseThrow(() -> 
    new SuscripcionNoEncontradaException("No existe la suscripcion con codigo: " + codigo));
    return convertirAResponse(suscripcion);
    }

    // CREAR NUEVA SUSCRIPCION
    public SuscripcionResponse crear(SuscripcionRequest request) {
        Suscripcion suscripcion = new Suscripcion();

        suscripcion.setCodigo(request.getCodigo());
        suscripcion.setTitular(request.getTitular());
        suscripcion.setPrecioMensual(request.getPrecioMensual());
        suscripcion.setFechaAlta(LocalDateTime.now());
        suscripcion.setActiva(request.getActiva());

        Suscripcion guardada = repository.save(suscripcion);

        return convertirAResponse(guardada);
    }

    //RENOVAR UNA SUSCRIPCION
    public SuscripcionResponse renovar(String codigo){
        Suscripcion suscripcion = repository.findByCodigo(codigo)
        .orElseThrow(() -> 
    new SuscripcionNoEncontradaException("No existe la suscripcion con codigo: " + codigo));
    if(!Boolean.TRUE.equals(suscripcion.getActiva())) {
        throw new SuscripcionInactivaException("No se puede renovar una suscripcion inactiva: " + codigo);
    }

    suscripcion.setFechaAlta(LocalDateTime.now());
    Suscripcion renovada = repository.save(suscripcion);
    return convertirAResponse(renovada);
    }

    //BUSCAR SUSCRIPCIONES POR INTERVALO DE FECHAS
    @Transactional(readOnly = true)
    public Page<SuscripcionResponse> buscarPorFecha(
        LocalDateTime inicio,
        LocalDateTime fin,
        Pageable pageable
    ) {
        return repository.findByFechaAltaBetween(inicio, fin, pageable)
        .map(this::convertirAResponse);
    }

    //BUSCAR SUSCRIPCIONES ACTIVAS POR PRECIO
    @Transactional(readOnly = true)
    public Page<SuscripcionResponse> buscarActivasPorPrecio(
        BigDecimal precio,
        Pageable pageable
    ) {
        return repository.buscarActivasConPrecioMayor(precio, pageable)
        .map(this::convertirAResponse);
    }

    //CONVERTIR DE ENTITY A DTORESPONSE
    private SuscripcionResponse convertirAResponse(Suscripcion suscripcion) {
        return new SuscripcionResponse(
            suscripcion.getIdSuscripcion(),
            suscripcion.getCodigo(),
            suscripcion.getTitular(),
            suscripcion.getPrecioMensual(),
            suscripcion.getFechaAlta(),
            suscripcion.getActiva()
        );
    }
}
