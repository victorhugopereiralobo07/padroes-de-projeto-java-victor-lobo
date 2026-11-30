package br.com.padroes.exercicio02.refatorado;

public class Checkout {
    private final ServicoFrete servicoFrete;
    public Checkout(ServicoFrete servicoFrete) {
        if (servicoFrete == null) throw new IllegalArgumentException("Servico de frete obrigatorio");
        this.servicoFrete = servicoFrete;
    }
    public double calcularTotal(double produtos, double pesoKg) {
        return produtos + servicoFrete.calcular(pesoKg);
    }
}
