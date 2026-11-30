package br.com.padroes.exercicio12.original;
import java.util.List;
public class Importador {
    public void importarCsv(List<String> linhas) {
        System.out.println("Abrindo importação");
        for (String l : linhas) System.out.println("Salvando: " + l.split(";", -1)[0].trim());
        System.out.println("Fechando importação");
    }
    public void importarTexto(List<String> linhas) {
        System.out.println("Abrindo importação");
        for (String l : linhas) System.out.println("Salvando: " + l.trim());
        System.out.println("Fechando importação");
    }
}
