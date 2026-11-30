package br.com.padroes.exercicio07.refatorado;
public class LogisticaAerea extends Logistica { protected Transporte criarTransporte() { return new Aviao(); } }
