package br.com.padroes.exercicio04.original;
public class Cafe {
    private final boolean leite, chocolate, chantilly;
    public Cafe(boolean leite, boolean chocolate, boolean chantilly) { this.leite = leite; this.chocolate = chocolate; this.chantilly = chantilly; }
    public double calcularPreco() {
        double preco = 5.00;
        if (leite) preco += 2.00;
        if (chocolate) preco += 3.00;
        if (chantilly) preco += 2.50;
        return preco;
    }
    public String obterDescricao() {
        String descricao = "Café";
        if (leite) descricao += ", leite";
        if (chocolate) descricao += ", chocolate";
        if (chantilly) descricao += ", chantilly";
        return descricao;
    }
}
