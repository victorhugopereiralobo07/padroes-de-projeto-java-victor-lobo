package br.com.padroes.exercicio02.refatorado;

public class TransportadoraAdapter implements ServicoFrete {
    private final TransportadoraLegada transportadora;
    public TransportadoraAdapter() { this(new TransportadoraLegada()); }
    public TransportadoraAdapter(TransportadoraLegada transportadora) {
        if (transportadora == null) throw new IllegalArgumentException("Transportadora obrigatoria");
        this.transportadora = transportadora;
    }
    public double calcular(double pesoKg) {
        int gramas = (int) Math.round(pesoKg * 1000);
        return transportadora.cotarEmCentavos(gramas) / 100.0;
    }
}
