package br.com.padroes.exercicio06.refatorado;
public class Configuracao {
    private String ambiente = "DESENVOLVIMENTO";
    private Configuracao() {}
    private static class Holder { private static final Configuracao INSTANCIA = new Configuracao(); }
    public static Configuracao getInstancia() { return Holder.INSTANCIA; }
    public synchronized String getAmbiente() { return ambiente; }
    public synchronized void setAmbiente(String ambiente) {
        if (ambiente == null || ambiente.isBlank()) throw new IllegalArgumentException("Ambiente obrigatório");
        this.ambiente = ambiente;
    }
}
