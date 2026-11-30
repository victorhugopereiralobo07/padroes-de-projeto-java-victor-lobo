package br.com.padroes.exercicio12.refatorado;
public class ImportadorCsv extends ImportadorBase {
    protected String extrairNome(String linha) { return linha.split(";", -1)[0].trim(); }
}
