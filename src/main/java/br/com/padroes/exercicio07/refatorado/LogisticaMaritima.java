package br.com.padroes.exercicio07.refatorado;
public class LogisticaMaritima extends Logistica { protected Transporte criarTransporte() { return new Navio(); } }
