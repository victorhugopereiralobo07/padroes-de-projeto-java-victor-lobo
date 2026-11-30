package br.com.padroes.exercicio03.refatorado;
import java.util.ArrayList; import java.util.List;
public class Demonstracao {
    public static void main(String[] args) {
        Pedido pedido = new Pedido(101); List<String> historico = new ArrayList<>();
        ObservadorPedido email = Observadores.email("cliente@exemplo.com"); ObservadorPedido sms = Observadores.sms("62999990000");
        pedido.registrar(email); pedido.registrar(sms); pedido.registrar(Observadores.painel()); pedido.registrar(Observadores.historico(historico));
        pedido.remover(sms); pedido.alterarStatus("ENVIADO");
        System.out.println("Historico: " + historico);
    }
}
