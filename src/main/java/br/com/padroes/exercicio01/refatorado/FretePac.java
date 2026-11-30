package br.com.padroes.exercicio01.refatorado;

public class FretePac implements EstrategiaFrete {
    public double calcular(double pesoKg) { return 12.00 + pesoKg * 2.00; }
}
