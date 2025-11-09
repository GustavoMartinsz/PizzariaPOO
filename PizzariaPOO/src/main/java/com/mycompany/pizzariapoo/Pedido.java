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
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private Long id;
    private LocalDateTime dataHora;
    private List<ItemPedido> itens;
    private BigDecimal valorTotal;

    // GRASP: CREATOR
    // O Pedido será criado pelo PizzariaServico
    public Pedido(Long id) {
        this.id = id;
        this.dataHora = LocalDateTime.now();
        this.itens = new ArrayList<>();
        this.valorTotal = BigDecimal.ZERO;
    }

    public void adicionarItem(ItemPedido item) {
        this.itens.add(item);
        // Atualiza o valor total
        this.valorTotal = this.valorTotal.add(item.getSubtotal());
    }
    

    public Long getId() { 
        return id; 
    }
    public BigDecimal getValorTotal() {
        return valorTotal; 
    }
    public List<ItemPedido> getItens() { 
        return itens; 
    }

    @Override
    public String toString() {
        return "Pedido " + id + " Total: Rs" + valorTotal + "  Status: Em Preparo";
    }
    
}
