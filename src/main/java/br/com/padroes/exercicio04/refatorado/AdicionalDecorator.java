package br.com.padroes.exercicio04.refatorado;
public abstract class AdicionalDecorator implements Bebida {
    protected final Bebida bebida;
    protected AdicionalDecorator(Bebida bebida) {
        if (bebida == null) throw new IllegalArgumentException("Bebida obrigatoria");
        this.bebida = bebida;
    }
}
