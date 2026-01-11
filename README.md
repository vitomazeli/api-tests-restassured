# API Test Automation – RestAssured

Projeto de automação de testes de APIs REST desenvolvido em Java, com foco em boas práticas de organização, legibilidade e manutenção de testes automatizados.

Este projeto foi criado com o objetivo de demonstrar conhecimentos em automação de testes de APIs, utilizando ferramentas amplamente adotadas no mercado e uma estrutura compatível com ambientes corporativos.

---

## 🛠️ Tecnologias Utilizadas

- Java (JDK 21, com target Java 17)
- Maven
- RestAssured
- JUnit 5
- Hamcrest Matchers
- IntelliJ IDEA

---

## 📁 Estrutura do Projeto

src/test/java
├── base
│ └── BaseTest.java
├── tests
│ ├── UserTest.java
│ └── PostTest.java
└── utils
└── DataFactory.java


### Descrição dos componentes:
- **BaseTest**: centraliza configurações comuns, como a URL base da API.
- **Tests**: contém os testes automatizados de APIs (GET e POST).
- **DataFactory**: responsável por gerar dados de teste, separando dados da lógica de teste.

---

## 🧪 Tipos de Testes Implementados

- Testes de API REST
- Testes GET com validação de contrato
- Testes POST com validação de criação de recurso
- Validação de status code e campos obrigatórios da resposta

---

## 🌐 API Utilizada

API pública para testes:  
https://jsonplaceholder.typicode.com

Endpoints testados:
- `GET /users`
- `POST /posts`

---

## ▶️ Como Executar os Testes

### Pela IDE (IntelliJ):
- Clique com o botão direito sobre a classe de teste
- Selecione **Run**

### Pelo Maven:
```bash
mvn test
