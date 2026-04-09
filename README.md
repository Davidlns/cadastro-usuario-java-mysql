# Cadastro de Usuarios com Login em Java Swing

Projeto desktop em Java com interface Swing, cadastro de usuarios, autenticacao de login e integracao com MySQL via JDBC.

O objetivo principal deste projeto foi praticar fundamentos importantes de desenvolvimento Java em um contexto mais proximo de uma aplicacao real: organizacao em camadas, orientacao a objetos, validacoes, tratamento de excecoes, eventos de interface grafica e persistencia em banco de dados.

## Nome sugerido para o repositorio

`cadastro-usuario-java-swing`

Outras opcoes validas:

- `sistema-cadastro-login-java`
- `java-swing-user-auth`
- `cadastro-usuarios-jdbc-mysql`

## Visao geral

O sistema permite:

- cadastrar usuarios a partir de uma interface grafica;
- validar nome, usuario e senha antes da persistencia;
- salvar os dados no banco MySQL;
- autenticar login comparando os dados digitados com os dados cadastrados;
- abrir a tela inicial apos autenticacao bem-sucedida.

## Tecnologias

- Java 17
- Maven
- Swing
- JDBC
- MySQL Connector/J
- MySQL/MariaDB via XAMPP
- JUnit 5

## Skills e conceitos praticados

Este projeto foi construido praticando as seguintes skills:

- orientacao a objetos;
- modelagem de entidade com encapsulamento;
- separacao de responsabilidades em camadas;
- programacao orientada a eventos com Swing;
- validacao de entrada de dados;
- tratamento de excecoes customizadas;
- integracao Java com banco de dados via JDBC;
- uso de `PreparedStatement` e `ResultSet`;
- estrutura de projeto com Maven;
- testes unitarios e testes de integracao;
- fluxo completo de cadastro e login.

## Estrutura do projeto

```text
src/main/java/com/david/cadastrousuario
|
+-- app
+-- config
+-- controller
+-- dto
+-- exception
+-- model
+-- repository
+-- service
+-- util
+-- view
```

### Responsabilidade dos pacotes

- `app`: ponto de entrada da aplicacao.
- `config`: configuracao de conexao com banco de dados.
- `exception`: excecoes personalizadas de validacao.
- `model`: entidade principal `Usuario`.
- `repository`: acesso ao banco e consultas SQL.
- `service`: regras de negocio e fluxo de cadastro/login.
- `util`: validacoes reutilizaveis.
- `view`: telas Swing e eventos da interface.
- `test/unit`: testes das regras locais.
- `test/integration`: testes de integracao com banco.

## Funcionamento da aplicacao

### Cadastro

1. O usuario preenche nome, usuario e senha na aba de cadastro.
2. O evento do botao chama o service responsavel pelo cadastro.
3. O service instancia a entidade `Usuario`.
4. A entidade e validada antes de ser persistida.
5. O repository executa o `INSERT` no banco usando JDBC.
6. Em caso de sucesso, a interface limpa os campos e exibe mensagem.

### Login

1. O usuario informa usuario e senha na aba de login.
2. O service delega ao repository a consulta ao banco.
3. O repository executa um `SELECT` para localizar os dados do usuario.
4. A senha informada e comparada com a senha cadastrada.
5. Em caso de sucesso, a aplicacao abre a tela inicial.

## Regras implementadas

As validacoes do projeto cobrem:

- nome obrigatorio;
- nome com pelo menos 3 caracteres;
- nome com nome e sobrenome;
- nome sem numeros;
- usuario obrigatorio;
- usuario com pelo menos 5 caracteres;
- usuario com pelo menos um numero;
- senha obrigatoria;
- senha com pelo menos 8 caracteres;
- senha com numero;
- senha com caractere especial;
- senha com letra maiuscula.

## Banco de dados

O projeto foi integrado a um banco MySQL/MariaDB executado localmente via XAMPP.

Exemplo de conexao:

```java
jdbc:mysql://localhost:3306/cadastroUsuario
```

O repository utiliza JDBC com `PreparedStatement` para evitar concatenacao manual de SQL.

## Testes

O projeto possui:

- testes unitarios para validacoes e comportamento da entidade `Usuario`;
- testes de integracao para validar conexao e persistencia no banco.

## Pontos fortes do projeto

- estrutura organizada em camadas;
- fluxo completo de cadastro e login;
- integracao real com banco de dados;
- aplicacao desktop funcional com Swing;
- validacoes centralizadas;
- uso de excecoes customizadas;
- pratica de testes desde cedo.

## Melhorias futuras

- armazenar senha com hash em vez de texto puro;
- evitar consultas duplicadas no service;
- melhorar gerenciamento de conexao e fechamento de recursos;
- trocar eventos de mouse por `ActionListener` nos botoes;
- adicionar validacao para usuario duplicado;
- expandir os testes de integracao;
- externalizar configuracoes de banco.

## Como executar

### Pre-requisitos

- Java 17
- Maven
- XAMPP com MySQL/MariaDB em execucao
- banco `cadastroUsuario` criado
- tabela `usuarios` criada

### Passos

1. Inicie o MySQL no XAMPP.
2. Confira a configuracao de conexao na classe `ConexaoMysql`.
3. Abra o projeto como Maven.
4. Execute a classe principal da interface.

## Observacao importante

Este projeto foi desenvolvido com foco em aprendizagem e consolidacao de fundamentos. Algumas decisoes atuais sao adequadas para estudo, mas ainda podem ser evoluidas para um padrao mais robusto de producao.
