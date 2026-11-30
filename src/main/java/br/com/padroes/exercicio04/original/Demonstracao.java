package br.com.padroes.exercicio04.original;
public class Demonstracao { public static void main(String[] args) { Cafe cafe = new Cafe(true, true, false); System.out.println(cafe.obterDescricao() + " -> " + cafe.calcularPreco()); } }
