package com.pepe.monolitico.Repositories;

import com.pepe.monolitico.Models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
