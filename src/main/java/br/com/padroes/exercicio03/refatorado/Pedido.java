package br.com.padroes.exercicio03.refatorado;
import java.util.ArrayList; import java.util.List;
public class Pedido {
    private final int id; private String status = "CRIADO";
    private final List<ObservadorPedido> observadores = new ArrayList<>();
    public Pedido(int id) { this.id = id; }
    public void registrar(ObservadorPedido observador) { if (observador != null) observadores.add(observador); }
    public void remover(ObservadorPedido observador) { observadores.remove(observador); }
    public void alterarStatus(String novoStatus) {
        status = novoStatus;
        EventoPedido evento = new EventoPedido(id, novoStatus);
        for (ObservadorPedido observador : List.copyOf(observadores)) {
            try { observador.atualizar(evento); } catch (RuntimeException falha) { System.err.println("Observador falhou: " + falha.getMessage()); }
        }
    }
    public String getStatus() { return status; }
}
