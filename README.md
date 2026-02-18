# Escolha o Idioma | Choose your language

[Português](#sistema-de-pagamentos-com-spring-boot-stripe-e-thymeleaf) |
[English](#payment-system-with-spring-boot-stripe-and-thymeleaf)

---

# Sistema de pagamentos com Spring Boot, Stripe e Thymeleaf

Este repositório apresenta um exemplo de aplicação web desenvolvida com **Spring Boot**, integrada ao **Stripe** para processamento de pagamentos online e utilizando **Thymeleaf** para renderização de páginas no lado do servidor.

O objetivo do projeto é demonstrar, de forma simples e prática:

* Criação de fluxo de checkout com Stripe
* Integração segura entre backend Java e gateway de pagamento
* Renderização de páginas dinâmicas com Thymeleaf
* Estruturação de uma aplicação web moderna utilizando Spring

> "Aprender aumenta a probabilidade de a sorte te encontrar."

---

## 🛠 Tecnologias e Ferramentas

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/springboot-6DB33F.svg?style=for-the-badge&logo=springboot&logoColor=white)
![Spring AI](https://img.shields.io/badge/Spring%20AI-6DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Ollama](https://img.shields.io/badge/ollama-%23000000.svg?style=for-the-badge&logo=ollama&logoColor=white)
![Visual Studio Code](https://img.shields.io/badge/Visual%20Studio%20Code-0078d7.svg?style=for-the-badge&logo=visual-studio-code&logoColor=white)
![Linux](https://img.shields.io/badge/linux-FCC624.svg?style=for-the-badge&logo=linux&logoColor=black)
![Stripe](https://img.shields.io/badge/Stripe-5469d4?style=for-the-badge&logo=stripe&logoColor=ffffff)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-%23005C0F.svg?style=for-the-badge&logo=Thymeleaf&logoColor=white)

---

## 📌 Funcionalidades

* Página de listagem de produtos/serviços
* Integração com **Stripe Checkout**
* Redirecionamento após pagamento (sucesso ou cancelamento)
* Estrutura MVC com Spring Boot
* Templates dinâmicos utilizando Thymeleaf

---

## ▶️ Como executar o projeto

### Pré-requisitos

* Java 17+
* Maven instalado
* Conta no Stripe com **chave pública** e **chave secreta**

### Configuração

1. Clone o repositório:

   ```bash
   git clone <url-do-repositorio>
   cd <nome-do-projeto>
   ```

2. Configure as variáveis do Stripe no arquivo `application.properties`:

   ```properties
   stripe.public.key=SEU_PUBLIC_KEY
   stripe.secret.key=SEU_SECRET_KEY
   ```

3. Execute a aplicação:

   ```bash
   mvn spring-boot:run
   ```

4. Acesse no navegador:

   ```
   http://localhost:8080
   ```

---

## 🌐 Contato

* **LinkedIn:**
  https://www.linkedin.com/in/brenonun3s/

* **Email:**
  [morais.brenonunes@hotmail.com](mailto:morais.brenonunes@hotmail.com)

---

# Payment system with Spring Boot, Stripe and Thymeleaf

This repository provides an example of a web application built with **Spring Boot**, integrated with **Stripe** for online payment processing and using **Thymeleaf** for server-side page rendering.

The goal of the project is to demonstrate in a simple and practical way:

* Creating a checkout flow with Stripe
* Integration between Java backend and payment gateway
* Dynamic page rendering with Thymeleaf
* Structuring a modern web application using Spring

> "Learning increases the likelihood of luck finding you."

---

## 🛠 Technologies and Tools

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/springboot-6DB33F.svg?style=for-the-badge&logo=springboot&logoColor=white)
![Spring AI](https://img.shields.io/badge/Spring%20AI-6DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Ollama](https://img.shields.io/badge/ollama-%23000000.svg?style=for-the-badge&logo=ollama&logoColor=white)
![Visual Studio Code](https://img.shields.io/badge/Visual%20Studio%20Code-0078d7.svg?style=for-the-badge&logo=visual-studio-code&logoColor=white)
![Linux](https://img.shields.io/badge/linux-FCC624.svg?style=for-the-badge&logo=linux&logoColor=black)
![Stripe](https://img.shields.io/badge/Stripe-5469d4?style=for-the-badge&logo=stripe&logoColor=ffffff)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-%23005C0F.svg?style=for-the-badge&logo=Thymeleaf&logoColor=white)

---

## 📌 Features

* Product/service listing page
* **Stripe Checkout** integration
* Redirect after payment (success or cancel)
* Spring Boot MVC structure
* Dynamic templates using Thymeleaf

---

## ▶️ Running the project

### Requirements

* Java 17+
* Maven installed
* Stripe account with **public** and **secret** keys

### Setup

1. Clone the repository:

   ```bash
   git clone <repository-url>
   cd <project-name>
   ```

2. Configure Stripe keys in `application.properties`:

   ```properties
   stripe.public.key=YOUR_PUBLIC_KEY
   stripe.secret.key=YOUR_SECRET_KEY
   ```

3. Run the application:

   ```bash
   mvn spring-boot:run
   ```

4. Open in your browser:

   ```
   http://localhost:8080
   ```

---

## 🌐 Contact

* **LinkedIn:**
  https://www.linkedin.com/in/brenonun3s/

* **Email:**
  [morais.brenonunes@hotmail.com](mailto:morais.brenonunes@hotmail.com)
