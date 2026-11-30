package br.com.padroes.exercicio01.original;

public class CalculadoraFrete {
    public double calcular(String modalidade, double pesoKg) {
        if ("PAC".equalsIgnoreCase(modalidade)) return 12.00 + pesoKg * 2.00;
        if ("SEDEX".equalsIgnoreCase(modalidade)) return 20.00 + pesoKg * 4.00;
        if ("RETIRADA".equalsIgnoreCase(modalidade)) return 0;
        throw new IllegalArgumentException("Modalidade invalida");
    }
}
