/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pizzariapoo;

/**
 *
 * @author Usuário
 */
public class PizzariaControle {
    private final PizzariaServico service;

    /**
     * GRASP: CONTROLLER 
     * Justificativa: O Controller recebe as requisições do "sistema externo" (o usuário,
     * a interface de pedidos) e DELEGA a lógica de negócio (iniciar, finalizar pedido)
     * para o PizzariaService. Isso mantém a separação entre a UI e o domínio.
     */
    public PizzariaControle(PizzariaServico service) {
        this.service = service;
    }

    public Pedido iniciarPedido() {
        System.out.println("\n INICIAR PEDIDO.");
        return service.iniciarNovoPedido();
    }

    public void adicionarItemAoPedido(Pedido pedido, Long pizzaId, int quantidade) {
        System.out.println("  adicionar Pizza " + pizzaId + " x " + quantidade);
        
        PizzaMenu pizza = service.buscarPizza(pizzaId);
        
        if (pizza == null) {
            System.err.println(" Pizza nao encontrada no Menu!");
            return;
        }
        
        // GRASP: O Controller cria o ItemPedido 
        ItemPedido item = new ItemPedido(pizza, quantidade);
        pedido.adicionarItem(item);
        
        System.out.println(" Item adicionado. Subtotal: Rs" + item.getSubtotal());
    }

    public void fecharPedido(Pedido pedido) {
        System.out.println("\n  FECHAR PEDIDO.");
        service.finalizarPedido(pedido);
        System.out.println("Pedido Fechado! Total Final: Rs" + pedido.getValorTotal());
    }
    
    public void exibirMenu() {
        System.out.println("\n--- MENU DA PIZZARIA ---");
        service.listarMenu().forEach(p -> 
            System.out.println("ID " + p.getId() + ": " + p.getSabor() + "|  " + p.getTamanho() + " (Rs" + p.getPreco() + ")")
        );
        System.out.println("------------------------");
    }
}
