package com.joseph.tienda.tienda.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleNotFound(ResourceNotFoundException ex, Model model) {

        model.addAttribute("mensaje", ex.getMessage());
        return "mensaje";
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneral(Exception ex, Model model) {

        model.addAttribute("mensaje", "Error interno: " + ex.getMessage());
        return "mensaje";
    }
}