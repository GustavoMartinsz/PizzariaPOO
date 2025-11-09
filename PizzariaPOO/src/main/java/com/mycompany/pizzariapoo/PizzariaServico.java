/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pizzariapoo;

/**
 *
 * @author Usuário
 */

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PizzariaServico {
    
    private final List<PizzaMenu> menu = new ArrayList<>();
    private final List<Pedido> historicoPedidos = new ArrayList<>();
    private Long proximoPedidoId = 100L;

    public PizzariaServico() {
        
        // Inicializa o Menu
        menu.add(new PizzaMenu(1L, "Calabresa", "Grande", new BigDecimal("55.00")));
        menu.add(new PizzaMenu(2L, "Marguerita", "Media", new BigDecimal("45.00")));
        menu.add(new PizzaMenu(3L, "Frango com Catupiry", "Grande", new BigDecimal("65.00")));
    }

    public PizzaMenu buscarPizza(Long id) {
        return menu.stream()
                   .filter(p -> p.getId().equals(id))
                   .findFirst()
                   .orElse(null);
    }

    /*
     * GRASP: CREATOR 
     * O PizzariaServico é o objeto agregador e gerenciador dos Pedidos.
     * Ele tem a responsabilidade de controlar o número sequencial dos pedidos (ID).
     * Por isso, é o responsável por CRIAR as novas instâncias de Pedido.
     */
    
    public Pedido iniciarNovoPedido() {
        Pedido novoPedido = new Pedido(proximoPedidoId++);
        System.out.println(" Pedido " + novoPedido.getId() + " iniciado.");
        return novoPedido;
    }

    public void finalizarPedido(Pedido pedido) {
        
        // Lógica de negócio final, como envio para a cozinha
        this.historicoPedidos.add(pedido);
        System.out.println(" Pedido " + pedido.getId() + " enviado para a cozinha!.");
    }

    public List<PizzaMenu> listarMenu() {
        return menu;
    }
}
