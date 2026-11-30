package br.com.padroes.exercicio01.refatorado;

public class FreteSedex implements EstrategiaFrete {
    public double calcular(double pesoKg) { return 20.00 + pesoKg * 4.00; }
}
