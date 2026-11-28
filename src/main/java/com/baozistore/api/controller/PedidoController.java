package com.baozistore.api.controller;

import com.baozistore.api.model.Cliente;
import com.baozistore.api.model.Pedido;
import com.baozistore.api.model.Produto;
import com.baozistore.api.repository.ClienteRepository;
import com.baozistore.api.repository.PedidoRepository;
import com.baozistore.api.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return pedidoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Pedido pedido) {
        if (pedido.getCliente() == null || pedido.getCliente().getId() == null) {
            return ResponseEntity.badRequest().body("O ID do cliente é obrigatório.");
        }

        Cliente cliente = clienteRepository.findById(pedido.getCliente().getId())
                .orElse(null);
        if (cliente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cliente não encontrado.");
        }

        List<Produto> produtosValidados = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        if (pedido.getProdutos() != null) {
            for (Produto p : pedido.getProdutos()) {
                if (p.getId() != null) {
                    Produto produtoBanco = produtoRepository.findById(p.getId()).orElse(null);
                    if (produtoBanco == null) {
                        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body("Produto com ID " + p.getId() + " não encontrado.");
                    }
                    produtosValidados.add(produtoBanco);
                    if (produtoBanco.getPreco() != null) {
                        total = total.add(produtoBanco.getPreco());
                    }
                }
            }
        }

        pedido.setCliente(cliente);
        pedido.setProdutos(produtosValidados);
        if (pedido.getDataPedido() == null) {
            pedido.setDataPedido(LocalDateTime.now());
        }
        pedido.setValorTotal(total);

        Pedido salvo = pedidoRepository.save(pedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!pedidoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pedidoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
