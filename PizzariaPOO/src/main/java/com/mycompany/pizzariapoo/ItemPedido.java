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

public class ItemPedido {
    private Long id;
    private PizzaMenu pizza; // Referência ao item do menu
    private int quantidade;
    private BigDecimal precoVenda; // Preço fixo da pizza no momento do pedido

    // GRASP: CREATOR (Criador) - ItemPedido é criado com base no PizzaMenu
    
   public ItemPedido(PizzaMenu pizza, int quantidade) {
        this.pizza = pizza;
        this.quantidade = quantidade;
        
        // CORREÇÃO ESSENCIAL: Garante que o preco não é nulo.
        if (pizza != null && pizza.getPreco() != null) {
             this.precoVenda = pizza.getPreco(); 
        } else {
             // Caso a Pizza não tenha preço, inicializa com ZERO (defensivo)
             this.precoVenda = BigDecimal.ZERO; 
        }
   }
    
// Calcula o subtotal para este item
public BigDecimal getSubtotal() {
        // Verifica se o preço ou a quantidade são válidos antes de calcular
        if (this.precoVenda == null || this.quantidade <= 0) {
            return BigDecimal.ZERO;
        }
        
        // A multiplicação deve ser feita entre o BigDecimal (precoVenda) 
        // e o valor convertido da quantidade (int) para BigDecimal.
        return this.precoVenda.multiply(BigDecimal.valueOf(this.quantidade));
    }

    public PizzaMenu getPizza() {
        return pizza;
    }
    public int getQuantidade() { 
        return quantidade; 
    }
    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    @Override
    public String toString() {
        return quantidade + "Pizza " + pizza.getSabor() + " (" + pizza.getTamanho() + ")  Rs" + precoVenda;
    }
}
