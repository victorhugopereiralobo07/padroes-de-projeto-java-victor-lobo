package br.com.padroes.exercicio12.original;
import java.util.List;
public class Demonstracao { public static void main(String[] args) { Importador i = new Importador(); i.importarCsv(List.of("Ana;20", "Bruno;30")); i.importarTexto(List.of("Ana", "Bruno")); } }
