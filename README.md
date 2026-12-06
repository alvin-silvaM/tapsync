# TapSync

Sistema de gerenciamento de notificações desenvolvido em Java, com execução pelo console.

## Funcionalidades

- Seleção do canal de notificação: E-mail, SMS ou Push.
- Entrada e validação de mensagem e destinatário.
- Simulação do envio da notificação.
- Criação dos componentes de envio por meio do padrão Factory Method.
- Encapsulamento dos comportamentos de envio por meio do padrão Strategy.

> O envio é simulado. O projeto não realiza conexão com provedores ou serviços externos.

## Tecnologias

- Java 21
- Maven
- JUnit 4

## Como executar

É necessário ter o JDK 21 e o Maven instalados.

Compile e execute os testes:

```bash
mvn clean test
```

Para executar a aplicação pelo Maven, compile o projeto e execute a classe principal `br.com.tapsync.Main` pelo VS Code ou pela sua IDE.

## Estrutura

```text
src/
├── main/java/br/com/tapsync/
│   ├── Main.java
│   ├── factory/
│   ├── model/
│   ├── sender/
│   └── service/
└── test/java/br/com/tapsync/
    └── factory/
```
