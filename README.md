# Exercícios de Padrões de Projeto

Autor: Victor Lobo  
Disciplina: Arquitetura e Projeto de Software  
Turma: Engenharia de Software - 6º período  
Java: 17  
Build: Maven

## Executar

```powershell
.\mvnw.cmd test
```

Requer Java 17 ou superior configurado em `JAVA_HOME`.

Cada exercício possui `original` e `refatorado`, além de uma classe `Demonstracao` executável:

```powershell
java -cp target/classes br.com.padroes.exercicio01.refatorado.Demonstracao
java -cp target/classes br.com.padroes.exercicio03.refatorado.Demonstracao
```

## Organização

```text
src/main/java/br/com/padroes/
  exercicio01 a exercicio12/
    original/
    refatorado/
src/test/java/br/com/padroes/
```

## Exercício 1 - Strategy

O cálculo original concentra todas as modalidades em condicionais. A interface `EstrategiaFrete` define o cálculo por peso; `CalculadoraFrete` delega a operação sem conhecer modalidades. A seleção fica fora da calculadora, no cliente/composição.

**Custo:** cria classes pequenas adicionais, mas permite novas modalidades sem editar `CalculadoraFrete`.

## Exercício 2 - Adapter

`TransportadoraAdapter` traduz quilos para gramas e centavos para reais, mantendo `TransportadoraLegada` intacta. `Checkout` depende de `ServicoFrete`.

Adapter converte uma interface incompatível já existente. Strategy escolhe um algoritmo entre alternativas de cálculo. O adapter pode encapsular uma única integração; ambos usam substituição por interface.

## Exercício 3 - Observer

`Pedido` publica `EventoPedido`; e-mail, SMS, painel e histórico são observadores inscritos dinamicamente. O pedido não conhece implementações concretas. Falhas de um observador são registradas em `stderr` e não interrompem os demais.

## Exercício 4 - Decorator

`Bebida` é a abstração comum. `CafeSimples` é o componente base e decoradores como `ComLeite` e `ComChocolate` empilham funcionalidades. Uma subclasse para cada combinação cresce exponencialmente.

## Exercício 5 - State

`Pedido` delega a ação ao estado atual. Cada estado aceita apenas suas transições. State representa um ciclo de vida e permite mudanças internas de estado; Strategy normalmente representa algoritmos substituíveis sem uma sequência de estados obrigatória.

## Exercício 6 - Singleton

`Configuracao` usa holder e construtor privado, garantindo uma instância thread-safe. O estado mutável continua protegido por `synchronized`. Estado global dificulta isolamento e restauração nos testes; injeção de dependência é preferível quando o compartilhamento pode ser explícito e controlado.

## Exercício 7 - Factory Method

`Logistica` mantém o processo comum e delega `criarTransporte()` às subclasses. O Factory Method decide o produto nas subclasses; uma fábrica simples concentra condicionais em uma única classe.

## Exercício 8 - Abstract Factory

As interfaces produzem famílias consistentes de botão e caixa. Tela depende apenas das abstrações. Adicionar componente exige alterar a interface da fábrica e todas as fábricas concretas, evidenciando uma extensão controlada.

## Exercício 9 - Builder

O builder valida campos obrigatórios, padrão PDF, formatos PDF/CSV e limite positivo. `Relatorio` permanece imutável. Builder compensa objetos com muitos parâmetros opcionais; setters deixam o objeto mutável e podem permitir estados incompletos.

## Exercício 10 - Command

Comandos armazenam o estado necessário e são registrados apenas quando executados com sucesso. O invocador controla o histórico sem acionar diretamente os métodos do receptor.

## Exercício 11 - Iterator

`Biblioteca` não expõe a coleção mutável. Cada iterador percorre um snapshot independente; `remove()` é bloqueado e o esgotamento lança `NoSuchElementException`. A proteção custa memória proporcional ao número de títulos do snapshot.

## Exercício 12 - Template Method

`importar()` fixa a sequência e usa `extrairNome()` nas subclasses. `try/finally` garante fechamento. Herança é adequada ao fluxo fixo; Strategy seria preferida se o algoritmo precisasse mudar dinamicamente e sem hierarquia rígida.

## Diagrama geral

```mermaid
classDiagram
    direction LR
    class Exercicio01_Strategy
    class Exercicio02_Adapter
    class Exercicio03_Observer
    class Exercicio04_Decorator
    class Exercicio05_State
    class Exercicio06_Singleton
    class Exercicio07_FactoryMethod
    class Exercicio08_AbstractFactory
    class Exercicio09_Builder
    class Exercicio10_Command
    class Exercicio11_Iterator
    class Exercicio12_TemplateMethod

    Exercicio01_Strategy <.. Exercicio02_Adapter : compõem interfaces
    Exercicio03_Observer <.. Exercicio10_Command : objetos independentes
    Exercicio07_FactoryMethod <.. Exercicio08_AbstractFactory : criação
```

## Testes

```powershell
.\mvnw.cmd test
```

Os testes JUnit cobrem cálculos de frete, conversões, eventos, decoradores, estados, identidade singleton, famílias de fábrica, builder, comandos, iteradores e template method.

