package br.com.padroes.exercicio02.original;

public class Checkout {
    public double calcularTotal(double produtos, double pesoKg) {
        TransportadoraLegada transportadora = new TransportadoraLegada();
        int gramas = (int) Math.round(pesoKg * 1000);
        return produtos + (transportadora.cotarEmCentavos(gramas) / 100.0);
    }
}
