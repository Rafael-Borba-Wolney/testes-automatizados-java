# Exercício 4 - Fake Object

## Descrição do exercício

Este projeto representa um sistema simples de gerenciamento de usuários criado por uma startup.

O banco de dados oficial ainda não foi disponibilizado pela equipe de infraestrutura, mas os desenvolvedores precisam continuar implementando e testando funcionalidades relacionadas ao armazenamento de informações.

Para resolver esse problema, foi criada uma implementação temporária em memória utilizando um **Fake Object**.

---

## O que é um Fake Object?

Um **Fake Object** é uma implementação simplificada, mas funcional, usada para substituir um componente real durante os testes.

Diferente de um Dummy, Stub ou Mock, o Fake possui comportamento real.

Neste projeto, a classe `UsuarioRepositoryFake` substitui temporariamente o banco de dados.

Ela armazena os usuários em uma lista em memória.

---

## Classes criadas

### `Usuario`

Representa o usuário do sistema, contendo nome e e-mail.

### `UsuarioRepository`

Interface que representa o componente responsável pelo armazenamento de usuários.

### `UsuarioService`

Classe responsável por cadastrar, listar e buscar usuários.

### `UsuarioRepositoryFake`

Implementação fake do repositório, usada nos testes automatizados.

Ela salva os usuários em uma lista temporária durante a execução dos testes.

---

## Funcionalidades implementadas

O sistema permite:

1. Cadastrar usuários.
2. Listar usuários cadastrados.
3. Buscar usuário por e-mail.

---

## Testes realizados

Foram criados testes automatizados para validar:

1. Cadastro de usuário.
2. Busca de usuário por e-mail.
3. Retorno nulo quando o e-mail pesquisado não existe.

---

## Como executar os testes

No terminal, dentro da pasta do projeto, execute:

```bash
mvn test