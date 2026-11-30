package br.com.padroes.exercicio08.refatorado;
public class Tela {
    private final FabricaComponentes fabrica;
    public Tela(FabricaComponentes fabrica) { if (fabrica == null) throw new IllegalArgumentException("Fábrica obrigatória"); this.fabrica = fabrica; }
    public void renderizar() { fabrica.criarBotao().renderizar(); fabrica.criarCaixaSelecao().renderizar(); }
}
