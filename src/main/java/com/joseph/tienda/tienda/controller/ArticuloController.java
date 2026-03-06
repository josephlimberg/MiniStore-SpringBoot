package com.joseph.tienda.tienda.controller;


import com.joseph.tienda.tienda.entity.Articulo;
import com.joseph.tienda.tienda.service.ArticuloService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/articulos")
public class ArticuloController {

    private final ArticuloService articuloService;

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("articulo", new Articulo());
        return "form-articulo";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Articulo articulo) {
        articuloService.guardar(articulo);
        return "redirect:/articulos/lista";
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("articulos", articuloService.listar());
        return "lista";
    }
}