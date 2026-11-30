package br.com.padroes.exercicio08.refatorado;
public class FabricaAltoContraste implements FabricaComponentes {
    public Botao criarBotao() { return new Componentes.BotaoAltoContraste(); }
    public CaixaSelecao criarCaixaSelecao() { return new Componentes.CaixaAltoContraste(); }
}
