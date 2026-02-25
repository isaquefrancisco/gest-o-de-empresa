package com.isaque.gestao.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.isaque.gestao.models.Produto;
import com.isaque.gestao.repositories.ProdutoRepository;

@Controller
public class EstoqueController {

    private final ProdutoRepository repo;

    public EstoqueController(ProdutoRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/estoque")
    public String estoque(Model model) {
        model.addAttribute("produtos", repo.findAll());
        model.addAttribute("produto", new Produto());
        return "estoque";
    }

    @PostMapping("/estoque")
    public String cadastrar(@ModelAttribute Produto produto) {
        repo.save(produto);
        return "redirect:/estoque";
    }

    @PostMapping("/estoque/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/estoque";
    }
}