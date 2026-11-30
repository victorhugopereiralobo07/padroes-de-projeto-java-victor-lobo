package br.com.padroes.exercicio10.refatorado;
public class ApagarUltimoCommand implements Comando {
    private final Editor editor; private String removido;
    public ApagarUltimoCommand(Editor editor) { this.editor = editor; }
    public boolean executar() {
        if (editor.getTexto().isEmpty()) return false;
        removido = editor.getTexto().substring(editor.getTexto().length() - 1);
        editor.apagarUltimo(); return true;
    }
    public void desfazer() { if (removido != null) editor.inserir(removido); }
}
