package br.com.padroes.exercicio10.refatorado;
public class Editor {
    private String texto = "";
    public void inserir(String trecho) { if (trecho != null) texto += trecho; }
    public void apagarUltimo() { if (!texto.isEmpty()) texto = texto.substring(0, texto.length() - 1); }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto == null ? "" : texto; }
}
