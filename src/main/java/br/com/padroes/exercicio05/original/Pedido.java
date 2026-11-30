package br.com.padroes.exercicio05.original;
public class Pedido {
    private String status = "NOVO";
    public void pagar() { if (!"NOVO".equals(status)) throw new IllegalStateException("Pagamento inválido"); status = "PAGO"; System.out.println("Pagamento confirmado."); }
    public void enviar() { if (!"PAGO".equals(status)) throw new IllegalStateException("Envio inválido"); status = "ENVIADO"; System.out.println("Pedido enviado."); }
    public void cancelar() {
        if ("NOVO".equals(status)) status = "CANCELADO";
        else if ("PAGO".equals(status)) { System.out.println("Solicitando estorno..."); status = "CANCELADO"; }
        else throw new IllegalStateException("Cancelamento inválido");
    }
    public String getStatus() { return status; }
}
