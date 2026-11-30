package br.com.padroes.exercicio04.refatorado;
public class ComChocolate extends AdicionalDecorator {
    public ComChocolate(Bebida bebida) { super(bebida); }
    public double calcularPreco() { return bebida.calcularPreco() + 3.00; }
    public String obterDescricao() { return bebida.obterDescricao() + ", chocolate"; }
}
