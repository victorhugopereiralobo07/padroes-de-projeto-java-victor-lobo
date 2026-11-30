package br.com.padroes.exercicio10.refatorado;
public class Demonstracao {
    public static void main(String[] args) {
        Editor editor = new Editor(); Invocador invocador = new Invocador();
        invocador.executar(new InserirTextoCommand(editor, "Java")); invocador.executar(new InserirTextoCommand(editor, "!"));
        invocador.executar(new ApagarUltimoCommand(editor)); System.out.println(editor.getTexto());
        invocador.desfazer(); invocador.desfazer(); invocador.desfazer(); System.out.println(editor.getTexto());
    }
}
