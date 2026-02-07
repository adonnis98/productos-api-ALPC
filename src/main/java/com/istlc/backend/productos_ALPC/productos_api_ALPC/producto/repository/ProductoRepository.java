package com.istlc.backend.productos_ALPC.productos_api_ALPC.producto.repository;

import com.istlc.backend.productos_ALPC.productos_api_ALPC.producto.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    boolean existsByNombre(String nombre);
}
