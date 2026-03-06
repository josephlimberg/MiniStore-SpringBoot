package com.joseph.tienda.tienda.modelo;

import com.joseph.tienda.tienda.entity.LineaCesta;
import lombok.Getter;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@SessionScope
@Getter
public class Cesta {

    private final List<LineaCesta> lineas = new ArrayList<>();

    public void agregarLinea(LineaCesta linea) {

        Optional<LineaCesta> existente =
                lineas.stream()
                        .filter(l -> l.getCodigo().equals(linea.getCodigo()))
                        .findFirst();

        if (existente.isPresent()) {
            existente.get().setCantidad(
                    existente.get().getCantidad() + linea.getCantidad());
        } else {
            lineas.add(linea);
        }
    }

    public void quitar(String codigo) {
        lineas.removeIf(l -> l.getCodigo().equals(codigo));
    }

    public double getTotal() {
        return lineas.stream()
                .mapToDouble(LineaCesta::getSubtotal)
                .sum();
    }

    public void limpiar() {
        lineas.clear();
    }
}