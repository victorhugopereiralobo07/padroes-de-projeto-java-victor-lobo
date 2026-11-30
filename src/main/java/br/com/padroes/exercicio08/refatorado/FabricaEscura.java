package br.com.padroes.exercicio08.refatorado;
public class FabricaEscura implements FabricaComponentes {
    public Botao criarBotao() { return new Componentes.BotaoEscuro(); }
    public CaixaSelecao criarCaixaSelecao() { return new Componentes.CaixaEscura(); }
}
