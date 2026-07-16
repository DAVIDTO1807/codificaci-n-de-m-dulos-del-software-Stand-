package com.eternapiel.ventas.servicio;

import com.eternapiel.ventas.modelo.Venta;

import java.util.List;
import java.util.Optional;

/**
 * Define las operaciones de negocio disponibles para el modulo de ventas.
 * El controlador depende de esta interfaz, no de la implementacion,
 * siguiendo el principio de inversion de dependencias.
 */
public interface VentaService {

    List<Venta> listarTodas();

    Optional<Venta> obtenerPorId(Integer idVenta);

    Venta guardar(Venta venta);

    void eliminar(Integer idVenta);
}
