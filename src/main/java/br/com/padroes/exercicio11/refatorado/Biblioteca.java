package br.com.padroes.exercicio11.refatorado;
import java.util.ArrayList; import java.util.Iterator; import java.util.List; import java.util.NoSuchElementException;
public class Biblioteca implements Iterable<String> {
    private final List<String> livros = new ArrayList<>();
    public void adicionar(String titulo) { if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Título obrigatório"); livros.add(titulo); }
    public Iterator<String> iterator() { List<String> snapshot = List.copyOf(livros); return new SnapshotIterator(snapshot); }
    private static class SnapshotIterator implements Iterator<String> {
        private final List<String> snapshot; private int indice;
        private SnapshotIterator(List<String> snapshot) { this.snapshot = snapshot; }
        public boolean hasNext() { return indice < snapshot.size(); }
        public String next() { if (!hasNext()) throw new NoSuchElementException(); return snapshot.get(indice++); }
        public void remove() { throw new UnsupportedOperationException("Snapshot não permite alteração"); }
    }
}
