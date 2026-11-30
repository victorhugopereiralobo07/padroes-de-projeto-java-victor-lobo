package br.com.padroes.exercicio10.refatorado;
public class InserirTextoCommand implements Comando {
    private final Editor editor; private final String trecho;
    public InserirTextoCommand(Editor editor, String trecho) { this.editor = editor; this.trecho = trecho; }
    public boolean executar() {
        if (trecho == null || trecho.isEmpty()) return false;
        editor.inserir(trecho); return true;
    }
    public void desfazer() { String texto = editor.getTexto(); if (texto.endsWith(trecho)) editor.setTexto(texto.substring(0, texto.length() - trecho.length())); }
}
