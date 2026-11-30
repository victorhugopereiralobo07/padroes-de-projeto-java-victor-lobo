package br.com.padroes.exercicio07.original;
public class Logistica {
    public void processar(String tipo) {
        Transporte t;
        if ("TERRESTRE".equals(tipo)) t = new Caminhao();
        else if ("MARITIMA".equals(tipo)) t = new Navio();
        else throw new IllegalArgumentException("Tipo inválido");
        System.out.println("Preparando entrega"); t.entregar();
    }
}
