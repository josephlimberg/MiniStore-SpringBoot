package com.joseph.tienda.tienda.controller;

import com.joseph.tienda.tienda.service.CestaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/cesta")
public class CestaController {

    private final CestaService cestaService;

    @PostMapping("/agregar")
    public String agregar(@RequestParam String codigo,
                          @RequestParam(defaultValue = "1") int cantidad) {

        cestaService.agregarArticulo(codigo, cantidad);
        return "redirect:/cesta/ver";
    }

    @GetMapping("/ver")
    public String ver(Model model) {

        model.addAttribute("lineas", cestaService.verCesta());
        model.addAttribute("total", cestaService.total());

        return "cesta";
    }

    @GetMapping("/quitar/{codigo}")
    public String quitar(@PathVariable String codigo) {

        cestaService.quitarArticulo(codigo);
        return "redirect:/cesta/ver";
    }
}