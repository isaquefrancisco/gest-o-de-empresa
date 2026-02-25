package com.isaque.gestao.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.isaque.gestao.models.Cliente;
import com.isaque.gestao.repositories.ClienteRepository;

@Controller
public class ClientesController {

    private final ClienteRepository repo;

    public ClientesController(ClienteRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/clientes")
    public String clientes(Model model) {
        model.addAttribute("clientes", repo.findAll());
        model.addAttribute("cliente", new Cliente());
        return "clientes";
    }

    @PostMapping("/clientes")
    public String cadastrar(@ModelAttribute Cliente cliente) {
        if (cliente.getNome() != null && !cliente.getNome().isBlank()
                && cliente.getTelefone() != null && !cliente.getTelefone().isBlank()) {
            repo.save(cliente);
        }
        return "redirect:/clientes";
    }

    @PostMapping("/clientes/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/clientes";
    }
}
