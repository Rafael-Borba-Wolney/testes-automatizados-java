# Exercício 3 - Mock

## Descrição do exercício

Este projeto representa uma loja virtual que envia notificações por e-mail sempre que um novo cliente conclui o cadastro no sistema.

O objetivo é validar se o componente responsável pelo envio da mensagem foi chamado corretamente, sem disparar e-mails reais durante a execução dos testes.

Para isso, foi utilizado um **Mock**.

---

## O que é um Mock?

Um **Mock** é um objeto de teste usado para verificar interações entre objetos.

Ele permite validar se determinado método foi chamado, quantas vezes foi chamado e com quais parâmetros foi chamado.

Neste exercício, o `EmailService` foi substituído por um Mock durante o teste.

Assim, nenhum e-mail real é enviado.

---

## Classes criadas

### `Cliente`

Representa o cliente cadastrado na loja virtual.

### `EmailService`

Interface que representa o componente responsável pelo envio de e-mails.

### `CadastroClienteService`

Classe responsável por cadastrar o cliente e chamar o serviço de envio de e-mail.

---

## Teste realizado

Foi criado um teste automatizado para validar se, ao cadastrar um cliente, o método `enviarEmailBoasVindas` do `EmailService` é chamado corretamente.

O teste utiliza Mockito para criar o Mock:

```java
EmailService emailServiceMock = mock(EmailService.class);