package com.joseph.tienda.tienda.service;

import com.joseph.tienda.tienda.entity.DetalleVenta;
import com.joseph.tienda.tienda.entity.LineaCesta;
import com.joseph.tienda.tienda.entity.Venta;
import com.joseph.tienda.tienda.repository.DetalleVentaRepository;
import com.joseph.tienda.tienda.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaService {

    private final VentaRepository ventaRepository;
    private final DetalleVentaRepository detalleRepository;
    private final CestaService cestaService;

    @Transactional
    public Venta registrarVenta() {

        List<LineaCesta> lineas = cestaService.verCesta();

        Venta venta = Venta.builder()
                .fecha(LocalDateTime.now())
                .total(cestaService.total())
                .build();

        venta = ventaRepository.save(venta);

        List<DetalleVenta> detalles = new ArrayList<>();

        for (LineaCesta l : lineas) {

            DetalleVenta detalle = DetalleVenta.builder()
                    .codigoArticulo(l.getCodigo())
                    .nombre(l.getNombre())
                    .precio(l.getPrecio())
                    .cantidad(l.getCantidad())
                    .venta(venta)
                    .build();

            detalles.add(detalle);
        }

        detalleRepository.saveAll(detalles);

        cestaService.limpiar();

        return venta;
    }
}