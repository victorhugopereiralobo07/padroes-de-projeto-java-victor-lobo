package br.com.padroes.exercicio08.refatorado;
public class FabricaClara implements FabricaComponentes {
    public Botao criarBotao() { return new Componentes.BotaoClaro(); }
    public CaixaSelecao criarCaixaSelecao() { return new Componentes.CaixaClara(); }
}
