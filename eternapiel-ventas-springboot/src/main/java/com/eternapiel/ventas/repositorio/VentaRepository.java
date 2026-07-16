package com.eternapiel.ventas.repositorio;

import com.eternapiel.ventas.modelo.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de acceso a datos para la entidad Venta.
 *
 * Al extender JpaRepository, Spring Data JPA genera automaticamente en
 * tiempo de ejecucion la implementacion de las operaciones CRUD basicas
 * (save, findAll, findById, deleteById, etc.), sin necesidad de escribir
 * SQL ni un DAO manual como en las evidencias anteriores.
 */
@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {
}
