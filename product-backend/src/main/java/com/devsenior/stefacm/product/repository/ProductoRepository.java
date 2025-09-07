package com.devsenior.stefacm.product.repository;

import com.devsenior.stefacm.product.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    // Métodos de consulta personalizados pueden ser agregados aquí
    // Spring Data JPA generará automáticamente la implementación
    
}
