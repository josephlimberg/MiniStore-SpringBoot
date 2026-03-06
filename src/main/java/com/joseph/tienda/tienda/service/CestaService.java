package com.joseph.tienda.tienda.service;

import com.joseph.tienda.tienda.entity.Articulo;
import com.joseph.tienda.tienda.entity.LineaCesta;
import com.joseph.tienda.tienda.modelo.Cesta;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CestaService {

    private final Cesta cesta;
    private final ArticuloService articuloService;

    public void agregarArticulo(String codigo, int cantidad) {

        Articulo articulo = articuloService.buscar(codigo);

        LineaCesta linea = LineaCesta.builder()
                .codigo(articulo.getCodigo())
                .nombre(articulo.getNombre())
                .precio(articulo.getPrecio())
                .cantidad(cantidad)
                .build();

        cesta.agregarLinea(linea);
    }

    public void quitarArticulo(String codigo) {
        cesta.quitar(codigo);
    }

    public List<LineaCesta> verCesta() {
        return cesta.getLineas();
    }

    public double total() {
        return cesta.getTotal();
    }

    public void limpiar() {
        cesta.limpiar();
    }
}