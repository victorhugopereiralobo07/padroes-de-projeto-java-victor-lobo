package br.com.padroes.exercicio05.refatorado;
public class Novo implements EstadoPedido {
    public void pagar(Pedido p) { p.alterarEstado(new Pago()); System.out.println("Pagamento confirmado."); }
    public void enviar(Pedido p) { throw new IllegalStateException("Envio inválido"); }
    public void cancelar(Pedido p) { p.alterarEstado(new Cancelado()); }
    public String getNome() { return "NOVO"; }
}
