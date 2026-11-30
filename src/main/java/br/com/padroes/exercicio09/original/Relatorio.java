package br.com.padroes.exercicio09.original;
public class Relatorio {
    private final String titulo, autor, formato;
    private final boolean graficos, rodape;
    private final int limiteLinhas;
    public Relatorio(String titulo, String autor, String formato, boolean graficos, boolean rodape, int limiteLinhas) {
        this.titulo = titulo; this.autor = autor; this.formato = formato; this.graficos = graficos; this.rodape = rodape; this.limiteLinhas = limiteLinhas;
    }
    public String resumo() { return titulo + " | " + autor + " | " + formato + " | " + graficos + " | " + rodape + " | " + limiteLinhas; }
}
