package br.com.padroes.exercicio08.refatorado;
public class Demonstracao { public static void main(String[] args) { new Tela(new FabricaClara()).renderizar(); new Tela(new FabricaEscura()).renderizar(); new Tela(new FabricaAltoContraste()).renderizar(); } }
