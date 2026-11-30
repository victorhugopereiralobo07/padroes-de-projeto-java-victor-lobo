package br.com.padroes.exercicio12.refatorado;
import java.util.List;
public class Demonstracao {
    public static void main(String[] args) {
        System.out.println(new ImportadorCsv().importar(List.of("Ana;20", "Bruno;30")));
        System.out.println(new ImportadorTexto().importar(List.of("Ana", "Bruno")));
    }
}
