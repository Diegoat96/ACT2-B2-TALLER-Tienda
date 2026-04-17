package com.diegovelasquez.tienda.repository;

import com.diegovelasquez.tienda.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}
