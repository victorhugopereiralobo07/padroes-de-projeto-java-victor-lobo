package br.com.padroes.exercicio07.refatorado;
public abstract class Logistica {
    public final void processar() {
        System.out.println("Preparando entrega");
        criarTransporte().entregar();
    }
    protected abstract Transporte criarTransporte();
}
