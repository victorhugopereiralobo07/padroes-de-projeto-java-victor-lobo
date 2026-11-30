package br.com.padroes.exercicio11.original;
import java.util.ArrayList; import java.util.List;
public class Biblioteca {
    private final List<String> livros = new ArrayList<>();
    public void adicionar(String titulo) { livros.add(titulo); }
    public List<String> getLivros() { return livros; }
}
