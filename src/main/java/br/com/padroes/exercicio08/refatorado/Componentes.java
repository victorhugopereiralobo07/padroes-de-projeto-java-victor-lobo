package br.com.padroes.exercicio08.refatorado;
public class Componentes {
    public static class BotaoClaro implements Botao { public void renderizar() { System.out.println("Botão claro"); } }
    public static class BotaoEscuro implements Botao { public void renderizar() { System.out.println("Botão escuro"); } }
    public static class BotaoAltoContraste implements Botao { public void renderizar() { System.out.println("Botão alto contraste"); } }
    public static class CaixaClara implements CaixaSelecao { public void renderizar() { System.out.println("Caixa de seleção clara"); } }
    public static class CaixaEscura implements CaixaSelecao { public void renderizar() { System.out.println("Caixa de seleção escura"); } }
    public static class CaixaAltoContraste implements CaixaSelecao { public void renderizar() { System.out.println("Caixa de seleção alto contraste"); } }
}
