package br.com.padroes.exercicio10.original;
public class Demonstracao { public static void main(String[] args) { Editor e = new Editor(); e.inserir("Java"); e.inserir("!"); e.apagarUltimo(); System.out.println(e.getTexto()); } }
