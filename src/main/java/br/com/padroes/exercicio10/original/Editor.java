package br.com.padroes.exercicio10.original;
public class Editor {
    private String texto = "";
    public void inserir(String trecho) { texto += trecho; }
    public void apagarUltimo() { if (!texto.isEmpty()) texto = texto.substring(0, texto.length() - 1); }
    public String getTexto() { return texto; }
}
