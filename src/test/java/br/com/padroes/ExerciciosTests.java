package br.com.padroes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

import br.com.padroes.exercicio01.refatorado.*;
import br.com.padroes.exercicio02.refatorado.Checkout;
import br.com.padroes.exercicio02.refatorado.TransportadoraAdapter;
import br.com.padroes.exercicio03.refatorado.ObservadorPedido;
import br.com.padroes.exercicio03.refatorado.Pedido;
import br.com.padroes.exercicio04.refatorado.*;
import br.com.padroes.exercicio06.refatorado.Configuracao;
import br.com.padroes.exercicio07.refatorado.*;
import br.com.padroes.exercicio08.refatorado.*;
import br.com.padroes.exercicio09.refatorado.Relatorio;
import br.com.padroes.exercicio10.refatorado.*;
import br.com.padroes.exercicio11.refatorado.Biblioteca;
import br.com.padroes.exercicio12.refatorado.ImportadorCsv;
import br.com.padroes.exercicio12.refatorado.ImportadorTexto;

class ExerciciosTests {
    @Test void estrategia() {
        assertEquals(18.0, new CalculadoraFrete(new FretePac()).calcular(3), 0.001);
        assertEquals(32.0, new CalculadoraFrete(new FreteSedex()).calcular(3), 0.001);
        assertEquals(48.0, new CalculadoraFrete(new FreteExpresso()).calcular(3), 0.001);
    }
    @Test void adapter() { assertEquals(155.0, new Checkout(new TransportadoraAdapter()).calcularTotal(100, 2), 0.001); }
    @Test void observer() {
        Pedido pedido = new Pedido(101); List<String> eventos = new ArrayList<>();
        ObservadorPedido historico = e -> eventos.add(e.id() + ":" + e.novoStatus());
        pedido.registrar(historico); pedido.alterarStatus("ENVIADO");
        pedido.remover(historico); pedido.alterarStatus("ENTREGUE");
        assertEquals(List.of("101:ENVIADO"), eventos);
    }
    @Test void decorator() {
        Bebida simples = new CafeSimples();
        Bebida leiteChocolate = new ComChocolate(new ComLeite(new CafeSimples()));
        Bebida repetido = new ComChocolate(new ComChocolate(new ComLeite(new CafeSimples())));
        assertEquals(5.0, simples.calcularPreco(), 0.001);
        assertEquals(10.0, leiteChocolate.calcularPreco(), 0.001);
        assertEquals(13.0, repetido.calcularPreco(), 0.001);
    }
    @Test void state() {
        br.com.padroes.exercicio05.refatorado.Pedido pedido = new br.com.padroes.exercicio05.refatorado.Pedido();
        pedido.pagar(); assertEquals("PAGO", pedido.getStatus());
        pedido.enviar(); assertEquals("ENVIADO", pedido.getStatus());
        assertThrows(IllegalStateException.class, pedido::cancelar);
    }
    @Test void singleton() {
        Configuracao vendas = Configuracao.getInstancia();
        Configuracao estoque = Configuracao.getInstancia();
        assertSame(vendas, estoque);
        vendas.setAmbiente("PRODUCAO");
        assertEquals("PRODUCAO", estoque.getAmbiente());
        vendas.setAmbiente("DESENVOLVIMENTO");
    }
    @Test void factoryMethod() {
        assertDoesNotThrow(() -> new LogisticaTerrestre().processar());
    }
    @Test void abstractFactory() {
        Tela claro = new Tela(new FabricaClara());
        Tela escuro = new Tela(new FabricaEscura());
        assertNotNull(claro); assertNotNull(escuro);
    }
    @Test void builder() {
        Relatorio padrao = Relatorio.builder("Vendas", "Ana").build();
        assertTrue(padrao.resumo().contains("PDF | false | false | 100"));
        assertThrows(IllegalArgumentException.class, () -> Relatorio.builder(" ", "Ana").build());
        assertThrows(IllegalArgumentException.class, () -> Relatorio.builder("Vendas", "Ana").limiteLinhas(0).build());
    }
    @Test void command() {
        Editor editor = new Editor(); Invocador invocador = new Invocador();
        invocador.executar(new InserirTextoCommand(editor, "Java"));
        invocador.executar(new InserirTextoCommand(editor, "!"));
        invocador.executar(new ApagarUltimoCommand(editor));
        assertEquals("Java", editor.getTexto());
        invocador.desfazer(); invocador.desfazer(); invocador.desfazer();
        assertEquals("", editor.getTexto());
    }
    @Test void iterator() {
        Biblioteca biblioteca = new Biblioteca();
        Iterator<String> antes = biblioteca.iterator();
        biblioteca.adicionar("Java"); biblioteca.adicionar("Maven");
        assertFalse(antes.hasNext());
        Iterator<String> depois = biblioteca.iterator();
        assertEquals("Java", depois.next()); assertEquals("Maven", depois.next());
        assertThrows(NoSuchElementException.class, depois::next);
    }
    @Test void templateMethod() {
        assertEquals(List.of("Ana", "Bruno"), new ImportadorCsv().importar(List.of("Ana;20", "Bruno;30")));
        assertEquals(List.of("Ana", "Bruno"), new ImportadorTexto().importar(List.of("Ana", "Bruno")));
    }
}
