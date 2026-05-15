# Exercício 7 - Stub em Autenticação

## Descrição do exercício

Este projeto representa um sistema de autenticação para acesso interno de funcionários.

O processo de login depende de um componente responsável por buscar usuários cadastrados.

Durante os testes, esse componente não deve acessar banco de dados real ou qualquer infraestrutura externa.

Para isso, foram utilizados Stubs.

---

## Objetivo

O objetivo do exercício é testar o processo de autenticação de forma isolada.

Os testes validam os seguintes cenários:

1. Usuário inexistente.
2. Senha incorreta.
3. Autenticação realizada com sucesso.

---

## O que é um Stub?

Um Stub é um objeto de teste usado para controlar o retorno de uma dependência.

Neste projeto, o componente `UsuarioRepository` foi substituído por implementações controladas nos testes.

Essas implementações retornam usuários previamente definidos ou retornam `null`, simulando um usuário inexistente.

---

## Classes criadas

### `Usuario`

Representa um funcionário cadastrado no sistema.

### `UsuarioRepository`

Interface responsável pela busca de usuários cadastrados.

### `AutenticacaoService`

Classe responsável por validar o login e a senha do usuário.

### `UsuarioExistenteStub`

Stub que retorna um usuário existente com login `rafael` e senha `123456`.

### `UsuarioInexistenteStub`

Stub que retorna `null`, simulando um usuário não encontrado.

---

## Regra de negócio

A autenticação segue as seguintes regras:

1. Se o usuário não existir, a autenticação deve falhar.
2. Se a senha estiver incorreta, a autenticação deve falhar.
3. Se o usuário existir e a senha estiver correta, a autenticação deve ser realizada com sucesso.

---

## Testes realizados

Foram criados três testes automatizados com JUnit 5:

1. `naoDeveAutenticarQuandoUsuarioNaoExistir`
2. `naoDeveAutenticarQuandoSenhaForIncorreta`
3. `deveAutenticarQuandoUsuarioESenhaForemCorretos`

---

## Como executar os testes

No terminal, dentro da pasta do projeto, execute:

```bash
mvn test