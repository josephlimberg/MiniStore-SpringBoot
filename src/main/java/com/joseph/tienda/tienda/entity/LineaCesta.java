package com.joseph.tienda.tienda.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LineaCesta {

    private String codigo;
    private String nombre;
    private Double precio;
    private Integer cantidad;

    public Double getSubtotal() {
        return precio * cantidad;
    }
}