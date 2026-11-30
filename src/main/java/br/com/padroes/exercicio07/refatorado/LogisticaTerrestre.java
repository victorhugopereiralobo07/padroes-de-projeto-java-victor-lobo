package br.com.padroes.exercicio07.refatorado;
public class LogisticaTerrestre extends Logistica { protected Transporte criarTransporte() { return new Caminhao(); } }
