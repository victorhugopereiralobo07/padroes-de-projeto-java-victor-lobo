package br.com.padroes.exercicio05.refatorado;
public class Cancelado implements EstadoPedido {
    public void pagar(Pedido p) { throw new IllegalStateException("Pagamento inválido"); }
    public void enviar(Pedido p) { throw new IllegalStateException("Envio inválido"); }
    public void cancelar(Pedido p) { throw new IllegalStateException("Cancelamento inválido"); }
    public String getNome() { return "CANCELADO"; }
}
