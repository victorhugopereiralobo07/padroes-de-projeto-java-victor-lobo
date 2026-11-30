package br.com.padroes.exercicio06.refatorado;
public class Demonstracao { public static void main(String[] args) { Configuracao vendas = Configuracao.getInstancia(); Configuracao estoque = Configuracao.getInstancia(); vendas.setAmbiente("PRODUCAO"); System.out.println(vendas.getAmbiente() + " | " + estoque.getAmbiente() + " | " + (vendas == estoque)); } }
