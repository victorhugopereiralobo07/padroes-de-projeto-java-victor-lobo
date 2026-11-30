package br.com.padroes.exercicio09.refatorado;
public class Demonstracao { public static void main(String[] args) { System.out.println(Relatorio.builder("Vendas", "Ana").graficos(true).limiteLinhas(50).build().resumo()); } }
