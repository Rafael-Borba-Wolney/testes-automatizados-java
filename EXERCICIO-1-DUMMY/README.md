# Exercício 1 - Dummy Object

## Descrição do projeto

Este projeto foi desenvolvido para representar um sistema simples responsável por realizar operações matemáticas para um caixa eletrônico.

A classe principal criada foi `CalculadoraCaixaEletronico`, responsável por realizar a operação de soma entre dois números inteiros.

Além disso, a classe recebe uma dependência chamada `LoggerService`, que representa um serviço de logs para futuras auditorias.

Porém, nesse momento, essa dependência não interfere no funcionamento do cálculo.

---

## Objetivo do exercício

O objetivo do exercício é identificar qual tipo de objeto de teste deve ser utilizado quando uma dependência existe apenas para satisfazer a estrutura da aplicação.

Neste caso, foi utilizado um **Dummy Object**.

---

## O que é um Dummy Object?

Um **Dummy Object** é um objeto usado apenas para preencher uma dependência obrigatória da classe testada.

Ele não possui comportamento importante para o teste e não influencia no resultado que está sendo validado.

No projeto, a classe `LoggerDummy` implementa a interface `LoggerService`, porém o método `registrar` não executa nenhuma ação.

---

## Estrutura do projeto

```text
calculadora-caixa
├── pom.xml
└── src
    ├── main
    │   └── java
    │       └── br
    │           └── com
    │               └── exemplo
    │                   ├── CalculadoraCaixaEletronico.java
    │                   └── LoggerService.java
    └── test
        └── java
            └── br
                └── com
                    └── exemplo
                        ├── CalculadoraCaixaEletronicoTest.java
                        └── LoggerDummy.java