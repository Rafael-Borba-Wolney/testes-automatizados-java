# Exercício 8 - Teste de Integração

## Descrição do exercício

Este projeto representa um pequeno sistema de gerenciamento de produtos.

O sistema permite cadastrar produtos, consultar produtos existentes e listar todos os itens cadastrados.

O objetivo principal é diferenciar testes unitários de testes de integração.

Neste exercício, foram utilizadas classes reais trabalhando em conjunto.

---

## Objetivo

O objetivo do exercício é validar o funcionamento da integração entre diferentes partes do sistema.

Em vez de testar uma classe isolada, o teste utiliza o serviço de produtos junto com uma implementação real de repositório em memória.

---

## Classes criadas

### `Produto`

Representa um produto do sistema.

Possui id, nome e preço.

### `ProdutoRepository`

Interface responsável pelas operações de armazenamento de produtos.

### `ProdutoRepositoryMemoria`

Implementação real do repositório usando uma lista em memória.

Ela permite salvar, buscar e listar produtos.

### `ProdutoService`

Classe responsável pelas regras de negócio do sistema.

Ela permite cadastrar, consultar e listar produtos.

---

## Funcionalidades implementadas

O sistema permite:

1. Cadastrar produtos.
2. Consultar produto por ID.
3. Listar todos os produtos cadastrados.
4. Validar produto com nome obrigatório.
5. Validar produto com preço maior que zero.

---

## Testes realizados

Foram criados testes automatizados para validar:

1. Cadastro e consulta de produto.
2. Listagem de todos os produtos cadastrados.
3. Retorno nulo quando o produto não existe.
4. Erro ao cadastrar produto com nome vazio.
5. Erro ao cadastrar produto com preço inválido.

---

## Por que é teste de integração?

Este exercício utiliza múltiplos componentes reais trabalhando juntos:

- `ProdutoService`
- `ProdutoRepositoryMemoria`
- `Produto`

O teste valida se o serviço consegue interagir corretamente com o repositório.

Dessa forma, não estamos testando apenas uma unidade isolada, mas sim a integração entre partes reais do sistema.

---

## Diferença entre teste unitário e teste de integração

### Teste unitário

Valida uma unidade isolada do sistema.

Normalmente testa apenas uma classe ou método específico.

### Teste de integração

Valida se duas ou mais partes reais do sistema funcionam corretamente em conjunto.

Neste projeto, o teste verifica a integração entre o serviço de produtos e o repositório em memória.

---

## Como executar os testes

No terminal, dentro da pasta do projeto, execute:

```bash
mvn test