package com.joseph.tienda.tienda.repository;

import com.joseph.tienda.tienda.entity.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticuloRepository extends JpaRepository<Articulo, String> {
}
