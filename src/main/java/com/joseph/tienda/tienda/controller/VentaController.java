package com.joseph.tienda.tienda.controller;

import com.joseph.tienda.tienda.entity.Venta;
import com.joseph.tienda.tienda.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/venta")
public class VentaController {

    private final VentaService ventaService;

    @PostMapping("/confirmar")
    public String confirmar(Model model) {

        Venta venta = ventaService.registrarVenta();

        model.addAttribute("venta", venta);

        return "venta";
    }
}