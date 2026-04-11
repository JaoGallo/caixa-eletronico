# Caixa Eletrônico — Desafio TDD

Atividade em par (pair programming) seguindo o ciclo TDD:
**Red → Green → Refactor**

## Regra de ouro

> Nenhuma linha de código em produção sem um teste falhando antes.

## O problema

Dado um valor de saque, retornar a **menor quantidade de notas** possível usando as denominações disponíveis: R$100, R$50, R$20 e R$10.

| Entrada | Saída |
|---------|-------|
| R$ 380  | 3×100 + 1×50 + 1×20 + 1×10 |
| R$ 30   | 1×20 + 1×10 |
| R$ 35   | `ValorInvalidoException` |
| R$ 0    | `ValorInvalidoException` |

## Estrutura

```
src/
  main/java/caixaeletronico/
    CaixaEletronico.java       ← lógica principal
    SaqueResult.java           ← resultado do saque
    EstoqueNotas.java          ← interface (mockada nos testes)
    ValorInvalidoException.java
  test/java/caixaeletronico/
    CaixaEletronicoTest.java   ← todos os cenários
```

## Como rodar

```bash
# rodar todos os testes
mvn test

# rodar um teste específico
mvn test -Dtest=CaixaEletronicoTest#deveRetornarNotasParaR380
```

## Dependências

- Java 17+
- JUnit Jupiter 5.10
- Mockito 5.4

## Por que Mockito aqui?

`EstoqueNotas` representa uma dependência externa (hardware do caixa, banco de dados). O Mockito permite controlar seu comportamento nos testes sem precisar de infraestrutura real:

```java
when(estoque.temNotas(100)).thenReturn(true);
```
