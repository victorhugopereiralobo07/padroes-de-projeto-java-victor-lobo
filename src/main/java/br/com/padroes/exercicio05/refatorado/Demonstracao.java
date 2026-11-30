package br.com.padroes.exercicio05.refatorado;
public class Demonstracao { public static void main(String[] args) { Pedido p = new Pedido(); p.pagar(); p.enviar(); System.out.println(p.getStatus()); } }
