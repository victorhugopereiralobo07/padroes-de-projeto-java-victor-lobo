package br.com.padroes.exercicio04.refatorado;
public class Demonstracao {
    public static void main(String[] args) {
        Bebida simples = new CafeSimples();
        Bebida leiteChocolate = new ComChocolate(new ComLeite(new CafeSimples()));
        Bebida repetido = new ComChocolate(new ComChocolate(new ComLeite(new CafeSimples())));
        System.out.println(simples.obterDescricao() + " -> " + simples.calcularPreco());
        System.out.println(leiteChocolate.obterDescricao() + " -> " + leiteChocolate.calcularPreco());
        System.out.println(repetido.obterDescricao() + " -> " + repetido.calcularPreco());
    }
}
