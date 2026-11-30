package br.com.padroes.exercicio02.refatorado;

public class Demonstracao {
    public static void main(String[] args) {
        Checkout checkout = new Checkout(new TransportadoraAdapter());
        System.out.println(checkout.calcularTotal(100.00, 2));
    }
}
