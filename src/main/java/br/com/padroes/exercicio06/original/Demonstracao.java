package br.com.padroes.exercicio06.original;
public class Demonstracao { public static void main(String[] args) { Configuracao vendas = new Configuracao(); Configuracao estoque = new Configuracao(); vendas.setAmbiente("PRODUCAO"); System.out.println(vendas.getAmbiente() + " | " + estoque.getAmbiente() + " | " + (vendas == estoque)); } }
