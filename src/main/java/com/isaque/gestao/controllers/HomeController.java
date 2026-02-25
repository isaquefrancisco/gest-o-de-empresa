package com.isaque.gestao.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.isaque.gestao.repositories.VendaRepository;

@Controller
public class HomeController {

    private final VendaRepository vendaRepository;

    public HomeController(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    @GetMapping("/")
    public String home(Model model) {

        double faturamentoTotal = vendaRepository.findAll()
                .stream()
                .mapToDouble(v -> v.getTotal())
                .sum();

        model.addAttribute("faturamentoTotal", faturamentoTotal);

        return "home";
    }
}