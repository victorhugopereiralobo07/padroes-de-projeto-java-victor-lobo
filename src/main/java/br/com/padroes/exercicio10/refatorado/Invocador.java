package br.com.padroes.exercicio10.refatorado;
import java.util.ArrayDeque; import java.util.Deque;
public class Invocador {
    private final Deque<Comando> historico = new ArrayDeque<>();
    public void executar(Comando comando) { if (comando.executar()) historico.push(comando); }
    public void desfazer() { if (!historico.isEmpty()) historico.pop().desfazer(); }
}
