# 🐍 Snake Game — Java

Um jogo da cobrinha desenvolvido em **Java**, executado diretamente no terminal.

O projeto foi criado como prática dos fundamentos da linguagem Java, utilizando matrizes, classes, objetos, `ArrayList` e manipulação de entrada do teclado.

## 🎮 Como jogar

O objetivo é controlar a cobra, comer as maçãs e aumentar sua pontuação sem bater nas paredes ou no próprio corpo.

### Controles

| Tecla | Movimento   |
| ----- | ----------- |
| `W`   | ⬆️ Cima     |
| `A`   | ⬅️ Esquerda |
| `S`   | ⬇️ Baixo    |
| `D`   | ➡️ Direita  |

## 🛠️ Tecnologias utilizadas

* **Java 26**
* **Maven**
* **JLine**
* `ArrayList`
* Matrizes (`char[][]`)
* Programação Orientada a Objetos

## 📋 Pré-requisitos

Para executar o projeto, você precisa ter instalado:

* Java JDK 26 ou compatível
* Maven

Verifique as instalações com:

```bash
java -version
mvn -version
```

## 🚀 Como executar

Clone o repositório:

```bash
git clone https://github.com/jvok44/snake-game-java.git
```

Entre na pasta:

```bash
cd snake-game-java
```

Compile o projeto:

```bash
mvn clean compile
```

Execute:

```bash
mvn exec:java
```

## 📁 Estrutura do projeto

```text
snakeGame/
├── src/
│   └── main/
│       └── java/
│           ├── Program.java
│           └── Posicao.java
├── .gitignore
├── pom.xml
└── README.md
```

## 📚 Objetivo do projeto

Este projeto faz parte dos meus estudos de **Java** e foi desenvolvido para praticar conceitos fundamentais da linguagem através de um projeto prático.

## 👨‍💻 Autor

**João Victor**

GitHub: [@jvok44](https://github.com/jvok44)
