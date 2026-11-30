package br.com.padroes.exercicio05.refatorado;
public class Pago implements EstadoPedido {
    public void pagar(Pedido p) { throw new IllegalStateException("Pagamento inválido"); }
    public void enviar(Pedido p) { p.alterarEstado(new Enviado()); System.out.println("Pedido enviado."); }
    public void cancelar(Pedido p) { System.out.println("Solicitando estorno..."); p.alterarEstado(new Cancelado()); }
    public String getNome() { return "PAGO"; }
}
