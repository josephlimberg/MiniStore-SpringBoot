package com.joseph.tienda.tienda.service;

import com.joseph.tienda.tienda.entity.Articulo;
import com.joseph.tienda.tienda.exception.ResourceNotFoundException;
import com.joseph.tienda.tienda.repository.ArticuloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticuloService {

    private final ArticuloRepository articuloRepository;

    public Articulo guardar(Articulo articulo) {
        return articuloRepository.save(articulo);
    }

    public List<Articulo> listar() {
        return articuloRepository.findAll();
    }

    public Articulo buscar(String codigo) {
        return articuloRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Artículo no encontrado"));
    }
}