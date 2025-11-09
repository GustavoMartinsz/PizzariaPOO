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

public class PizzaMenu {
    
    private Long id;
    private String sabor; 
    private String tamanho; 
    private BigDecimal preco;

    public PizzaMenu(Long id, String sabor, String tamanho, BigDecimal preco) {
        this.id = id;
        this.sabor = sabor;
        this.tamanho = tamanho;
        this.preco = preco;
    }

    public Long getId() {
        return id; 
    }
    public String getSabor() 
    { return sabor; 
    }
    public String getTamanho() {
        return tamanho; 
    }
    public BigDecimal getPreco() { 
        return preco; 
    }
}

