package com.eternapiel.ventas.servicio;

import com.eternapiel.ventas.modelo.Venta;
import com.eternapiel.ventas.repositorio.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementacion de VentaService. Delega el acceso a datos en
 * VentaRepository (Spring Data JPA) y queda disponible para inyeccion
 * de dependencias gracias a la anotacion @Service.
 */
@Service
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;

    // Inyeccion de dependencias por constructor (buena practica recomendada por Spring).
    @Autowired
    public VentaServiceImpl(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    @Override
    public List<Venta> listarTodas() {
        return ventaRepository.findAll();
    }

    @Override
    public Optional<Venta> obtenerPorId(Integer idVenta) {
        return ventaRepository.findById(idVenta);
    }

    @Override
    public Venta guardar(Venta venta) {
        // save() funciona tanto para insertar (idVenta == null) como
        // para actualizar (idVenta con un valor existente).
        return ventaRepository.save(venta);
    }

    @Override
    public void eliminar(Integer idVenta) {
        ventaRepository.deleteById(idVenta);
    }
}
