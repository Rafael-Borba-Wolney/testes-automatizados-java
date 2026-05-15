# Exercício 2 - Stub

## Descrição do exercício

Este projeto representa uma plataforma acadêmica que precisa verificar se um estudante pode participar de eventos restritos a maiores de idade.

A idade do estudante é obtida por meio de uma dependência chamada `ConsultaAlunoService`, responsável pela consulta dos dados do aluno.

Durante os testes, essa dependência não acessa nenhuma fonte real de informação, como banco de dados, API ou arquivo externo.

Para controlar exatamente os valores retornados pela dependência, foi utilizado um **Stub**.

---

## O que é um Stub?

Um **Stub** é um objeto de teste utilizado quando precisamos controlar o retorno de uma dependência.

Ele substitui uma implementação real e retorna valores definidos previamente pelo teste.

Neste projeto, foram criadas três classes Stub:

- `ConsultaAlunoMaiorDeIdadeStub`, que sempre retorna `20`;
- `ConsultaAlunoMenorDeIdadeStub`, que sempre retorna `17`;
- `ConsultaAlunoComDezoitoAnosStub`, que sempre retorna `18`.

Dessa forma, conseguimos testar a regra de maioridade sem depender de dados reais.

---

## Regra implementada

A classe `VerificadorMaioridade` verifica se a idade retornada pela dependência é maior ou igual a 18.

Se a idade for maior ou igual a 18, o estudante pode participar do evento.

Se a idade for menor que 18, o estudante não pode participar.

---

## Testes realizados

Os testes foram criados com JUnit 5 e validam os seguintes cenários:

1. Aluno com 20 anos pode participar do evento.
2. Aluno com 17 anos não pode participar do evento.
3. Aluno com exatamente 18 anos pode participar do evento.

---

## Como executar os testes

No terminal, dentro da pasta do projeto, execute:

```bash
mvn test