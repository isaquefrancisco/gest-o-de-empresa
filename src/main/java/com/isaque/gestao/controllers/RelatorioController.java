package com.isaque.gestao.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.isaque.gestao.repositories.ProdutoRepository;
import com.isaque.gestao.repositories.VendaRepository;

@Controller
public class RelatorioController {

    private final VendaRepository vendaRepository;
    private final ProdutoRepository produtoRepository;

    public RelatorioController(VendaRepository vendaRepository,
                                ProdutoRepository produtoRepository) {
        this.vendaRepository = vendaRepository;
        this.produtoRepository = produtoRepository;
    }

    @GetMapping("/relatorios")
    public String relatorios(Model model) {

        double faturamentoTotal = vendaRepository.findAll()
                .stream()
                .mapToDouble(v -> v.getTotal())
                .sum();

        long totalVendas = vendaRepository.count();

        int totalItensVendidos = vendaRepository.findAll()
                .stream()
                .mapToInt(v -> v.getQuantidade())
                .sum();

        long estoqueBaixo = produtoRepository.findAll()
                .stream()
                .filter(p -> p.getQuantidade() <= 5)
                .count();

        model.addAttribute("faturamentoTotal", faturamentoTotal);
        model.addAttribute("totalVendas", totalVendas);
        model.addAttribute("totalItensVendidos", totalItensVendidos);
        model.addAttribute("estoqueBaixo", estoqueBaixo);

        return "relatorios";
    }
}