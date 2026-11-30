package br.com.padroes.exercicio04.refatorado;
public class ComChantilly extends AdicionalDecorator {
    public ComChantilly(Bebida bebida) { super(bebida); }
    public double calcularPreco() { return bebida.calcularPreco() + 2.50; }
    public String obterDescricao() { return bebida.obterDescricao() + ", chantilly"; }
}
