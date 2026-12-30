package com.inndata22.suscripciones.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.inndata22.suscripciones.entity.Suscripcion;

import feign.Param;

public interface SuscripcionRepository extends 
JpaRepository<Suscripcion, Integer> {

    //1. BUSCA UNA SUSCRIPCION POR SU CODIGO
    Optional<Suscripcion> findByCodigo(String codigo);

    // 2. BUSCA SUSCRIPCIONES ENTRE DOS FECHAS
    Page<Suscripcion> findByFechaAltaBetween(
        LocalDateTime fechaInicio,
        LocalDateTime fechaFin,
        Pageable pageable
    );

    // 3. BUSCA SUSCRIPCIONES ACTIVAS CON PRECIO MAYOR AL INDICADO
    @Query("""
        SELECT s
        FROM Suscripcion s
        WHERE s.activa = true
        AND s.precioMensual > :precio
        """)
        Page<Suscripcion> buscarActivasConPrecioMayor(
            @Param("precio") java.math.BigDecimal precio,
            Pageable pageable
        );
}
