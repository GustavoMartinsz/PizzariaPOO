/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pizzariapoo;

/**
 *
 * @author Usuário
 */
public class Main {

    public static void main(String[] args) {
        
        // 1. Inicializa a camada de Serviço e Controle
        PizzariaServico service = new PizzariaServico();
        PizzariaControle controller = new PizzariaControle(service);

        System.out.println("--- BEM VINDO A PIZZARIA PO ---");
        
        controller.exibirMenu();
        
        // --- SIMULAÇÃO DE PEDIDO 1 ---
        Pedido pedido1 = controller.iniciarPedido();
        
        // Adiciona itens ao pedido
        controller.adicionarItemAoPedido(pedido1, 1L, 1); 
        controller.adicionarItemAoPedido(pedido1, 2L, 2); 

        controller.fecharPedido(pedido1);

        // --- SIMULAÇÃO DE PEDIDO 2 ---
        Pedido pedido2 = controller.iniciarPedido();
        controller.adicionarItemAoPedido(pedido2, 3L, 1);
        
        controller.fecharPedido(pedido2);
        
        System.out.println("\n--- FIM DO SISTEMA ---");
    }
    
}


