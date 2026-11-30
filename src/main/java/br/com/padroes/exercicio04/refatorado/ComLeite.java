package br.com.padroes.exercicio04.refatorado;
public class ComLeite extends AdicionalDecorator {
    public ComLeite(Bebida bebida) { super(bebida); }
    public double calcularPreco() { return bebida.calcularPreco() + 2.00; }
    public String obterDescricao() { return bebida.obterDescricao() + ", leite"; }
}
