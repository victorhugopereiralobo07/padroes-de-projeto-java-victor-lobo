package br.com.padroes.exercicio01.refatorado;

public class FreteExpresso implements EstrategiaFrete {
    public double calcular(double pesoKg) { return 30.00 + pesoKg * 6.00; }
}
