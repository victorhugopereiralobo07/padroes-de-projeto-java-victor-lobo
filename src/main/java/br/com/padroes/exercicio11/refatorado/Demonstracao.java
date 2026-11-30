package br.com.padroes.exercicio11.refatorado;
public class Demonstracao { public static void main(String[] args) { Biblioteca b = new Biblioteca(); b.adicionar("Java"); b.adicionar("Maven"); for (String livro : b) System.out.println(livro); } }
