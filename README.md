# Strategy Pattern em Java

Este projeto demonstra o uso do **Strategy Pattern**, um padrão comportamental.

## Problema

Permitir trocar algoritmos em tempo de execução sem modificar o código principal.

## Solução

Criar uma interface Strategy e diferentes implementações do algoritmo.

## Estrutura

- Strategy (interface)
- ConcreteStrategyA (Soma)
- ConcreteStrategyB (Multiplicação)
- Context
- Main

## Como executar

```bash
javac *.java
java Main