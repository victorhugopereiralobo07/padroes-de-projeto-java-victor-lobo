package br.com.padroes.exercicio05.refatorado;
public class Pedido {
    private EstadoPedido estado = new Novo();
    void alterarEstado(EstadoPedido estado) { if (estado == null) throw new IllegalArgumentException("Estado obrigatório"); this.estado = estado; }
    public void pagar() { estado.pagar(this); } public void enviar() { estado.enviar(this); } public void cancelar() { estado.cancelar(this); }
    public String getStatus() { return estado.getNome(); }
}
