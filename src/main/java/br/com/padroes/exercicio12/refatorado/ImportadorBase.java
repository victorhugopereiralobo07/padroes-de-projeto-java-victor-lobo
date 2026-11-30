package br.com.padroes.exercicio12.refatorado;
import java.util.ArrayList; import java.util.List;
public abstract class ImportadorBase {
    public final List<String> importar(List<String> linhas) {
        if (linhas == null) throw new IllegalArgumentException("Linhas obrigatórias");
        System.out.println("Abrindo importação");
        List<String> importados = new ArrayList<>();
        try {
            for (String linha : linhas) {
                String nome = extrairNome(linha);
                if (nome == null) throw new IllegalArgumentException("Linha inválida");
                System.out.println("Salvando: " + nome);
                importados.add(nome);
                aposSalvar(nome);
            }
            return importados;
        } finally { System.out.println("Fechando importação"); }
    }
    protected abstract String extrairNome(String linha);
    protected void aposSalvar(String nome) {}
}
