package br.com.padroes.exercicio01.refatorado;

public class CalculadoraFrete {
    private final EstrategiaFrete estrategia;
    public CalculadoraFrete(EstrategiaFrete estrategia) {
        if (estrategia == null) throw new IllegalArgumentException("Estratégia obrigatória");
        this.estrategia = estrategia;
    }
    public double calcular(double pesoKg) { return estrategia.calcular(pesoKg); }
}
