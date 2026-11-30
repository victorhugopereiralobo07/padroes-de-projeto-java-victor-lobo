package br.com.padroes.exercicio03.refatorado;
import java.util.ArrayList; import java.util.List;
public class Observadores {
    public static ObservadorPedido email(String email) { return e -> System.out.println("E-mail: " + email + " | Pedido " + e.id() + ": " + e.novoStatus()); }
    public static ObservadorPedido sms(String telefone) { return e -> System.out.println("SMS: " + telefone + " | Pedido " + e.id() + ": " + e.novoStatus()); }
    public static ObservadorPedido painel() { return e -> System.out.println("Painel: " + e.id() + " | " + e.novoStatus()); }
    public static ObservadorPedido historico(List<String> historico) { return e -> historico.add(e.id() + ":" + e.novoStatus()); }
}
