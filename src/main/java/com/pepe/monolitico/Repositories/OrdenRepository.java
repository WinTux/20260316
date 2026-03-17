package com.pepe.monolitico.Repositories;

import com.pepe.monolitico.Models.Orden;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdenRepository extends JpaRepository<Orden, Long> {
}
