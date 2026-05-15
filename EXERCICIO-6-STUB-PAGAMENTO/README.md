# Exercício 6 - Stub com Serviço de Pagamento

## Descrição do exercício

Este projeto representa uma aplicação de delivery com um módulo responsável por finalizar pedidos.

Antes da confirmação do pedido, o sistema precisa consultar um serviço externo de pagamento para verificar se a transação foi aprovada.

Durante os testes, o sistema não deve acessar nenhum serviço externo real.

Para isso, foi utilizado um Stub para simular o comportamento do serviço externo de pagamento.

---

## Objetivo

O objetivo do exercício é utilizar mecanismos de simulação de dependências externas em testes unitários.

A dependência externa é representada pela interface `PagamentoService`.

Nos testes, essa dependência é simulada para retornar valores controlados.

---

## O que é um Stub?

Um Stub é um objeto de teste usado quando precisamos controlar o retorno de uma dependência.

Neste exercício, o serviço de pagamento foi simulado para retornar:

- `true`, representando pagamento aprovado;
- `false`, representando pagamento recusado.

Assim, conseguimos testar a finalização do pedido sem acessar uma API real de pagamento.

---

## Classes criadas

### `Pedido`

Representa um pedido da aplicação de delivery.

O pedido possui id, valor e status.

### `StatusPedido`

Enum que representa os possíveis status do pedido:

- `PENDENTE`
- `FINALIZADO`
- `RECUSADO`

### `PagamentoService`

Interface que representa o serviço externo de pagamento.

### `FinalizacaoPedidoService`

Classe responsável por finalizar o pedido após consultar o pagamento.

---

## Regra de negócio

A regra implementada foi:

1. Se o pagamento for aprovado, o pedido é finalizado.
2. Se o pagamento for recusado, o pedido é recusado.

---

## Testes realizados

Foram criados dois testes automatizados:

1. Deve finalizar o pedido quando o pagamento for aprovado.
2. Deve recusar o pedido quando o pagamento for recusado.

Nos testes, o serviço externo de pagamento foi simulado com retornos controlados.

---

## Exemplo de Stub no teste

```java
when(pagamentoServiceStub.pagamentoAprovado(pedido))
        .thenReturn(true);