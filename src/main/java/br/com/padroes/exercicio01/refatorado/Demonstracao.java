package br.com.padroes.exercicio01.refatorado;

public class Demonstracao {
    public static void main(String[] args) {
        System.out.println("PAC: " + new CalculadoraFrete(new FretePac()).calcular(3));
        System.out.println("SEDEX: " + new CalculadoraFrete(new FreteSedex()).calcular(3));
        System.out.println("Retirada: " + new CalculadoraFrete(new RetiradaNaLoja()).calcular(3));
        System.out.println("Expresso: " + new CalculadoraFrete(new FreteExpresso()).calcular(3));
    }
}
