package br.com.padroes.exercicio08.original;
public class Tela {
    public void renderizar(String tema) {
        if ("CLARO".equals(tema)) { System.out.println("Botão claro"); System.out.println("Caixa de seleção clara"); }
        else if ("ESCURO".equals(tema)) { System.out.println("Botão escuro"); System.out.println("Caixa de seleção escura"); }
        else throw new IllegalArgumentException("Tema inválido");
    }
}
