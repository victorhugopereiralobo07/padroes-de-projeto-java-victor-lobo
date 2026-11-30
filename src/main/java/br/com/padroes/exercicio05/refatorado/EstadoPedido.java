package br.com.padroes.exercicio05.refatorado;
public interface EstadoPedido { void pagar(Pedido pedido); void enviar(Pedido pedido); void cancelar(Pedido pedido); String getNome(); }
