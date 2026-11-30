package br.com.padroes.exercicio09.refatorado;
public final class Relatorio {
    private final String titulo, autor, formato;
    private final boolean graficos, rodape;
    private final int limiteLinhas;
    private Relatorio(Builder b) { titulo=b.titulo; autor=b.autor; formato=b.formato; graficos=b.graficos; rodape=b.rodape; limiteLinhas=b.limiteLinhas; }
    public String resumo() { return titulo + " | " + autor + " | " + formato + " | " + graficos + " | " + rodape + " | " + limiteLinhas; }
    public static Builder builder(String titulo, String autor) { return new Builder(titulo, autor); }
    public static final class Builder {
        private final String titulo, autor; private String formato="PDF"; private boolean graficos=false, rodape=false; private int limiteLinhas=100;
        private Builder(String titulo, String autor) { this.titulo=titulo; this.autor=autor; }
        public Builder formato(String formato) { this.formato=formato; return this; }
        public Builder graficos(boolean graficos) { this.graficos=graficos; return this; }
        public Builder rodape(boolean rodape) { this.rodape=rodape; return this; }
        public Builder limiteLinhas(int limiteLinhas) { this.limiteLinhas=limiteLinhas; return this; }
        public Relatorio build() {
            if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Título obrigatório");
            if (autor == null || autor.isBlank()) throw new IllegalArgumentException("Autor obrigatório");
            if (!"PDF".equals(formato) && !"CSV".equals(formato)) throw new IllegalArgumentException("Formato inválido");
            if (limiteLinhas <= 0) throw new IllegalArgumentException("Limite inválido");
            return new Relatorio(this);
        }
    }
}
