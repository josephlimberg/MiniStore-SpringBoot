package com.joseph.tienda.tienda.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigoArticulo;

    private String nombre;

    private Double precio;

    private Integer cantidad;

    @ManyToOne
    @JoinColumn(name = "venta_id")
    private Venta venta;

}