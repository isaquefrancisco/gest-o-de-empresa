package com.isaque.gestao.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.isaque.gestao.models.Cliente;
import com.isaque.gestao.models.Produto;
import com.isaque.gestao.models.Venda;
import com.isaque.gestao.repositories.ClienteRepository;
import com.isaque.gestao.repositories.ProdutoRepository;
import com.isaque.gestao.repositories.VendaRepository;

@Controller
public class VendaController {

    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;
    private final VendaRepository vendaRepository;

    public VendaController(ClienteRepository clienteRepository,
                           ProdutoRepository produtoRepository,
                           VendaRepository vendaRepository) {
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
        this.vendaRepository = vendaRepository;
    }

    @GetMapping("/vendas/nova")
    public String novaVenda(Model model) {
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("produtos", produtoRepository.findAll());
        return "nova-venda";
    }

@PostMapping("/vendas/salvar")
public String salvarVenda(@RequestParam Long clienteId,
                          @RequestParam Long produtoId,
                          @RequestParam Integer quantidade,
                          Model model) {

    Cliente cliente = clienteRepository.findById(clienteId).orElseThrow();
    Produto produto = produtoRepository.findById(produtoId).orElseThrow();

    if (produto.getQuantidade() < quantidade) {

        model.addAttribute("erro", "Estoque insuficiente! Disponível: "
                + produto.getQuantidade());

        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("produtos", produtoRepository.findAll());

        return "nova-venda";
    }

    double total = produto.getPreco() * quantidade;

    Venda venda = new Venda(cliente, produto, quantidade, total);
    vendaRepository.save(venda);

    produto.setQuantidade(produto.getQuantidade() - quantidade);
    produtoRepository.save(produto);

    return "redirect:/vendas";
}
    @GetMapping("/vendas")
    public String listarVendas(Model model) {
        model.addAttribute("vendas", vendaRepository.findAll());
        return "vendas";
    }
}