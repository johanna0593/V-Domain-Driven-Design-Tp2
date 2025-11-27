# TP2 - Domain-Driven Design (DDD) e Arquitetura de Softwares Escaláveis com Java

> Trabalho Prático 2 - Curso de DDD e Arquitetura de Softwares Escaláveis com Java

---

## 📌 Introdução

Este trabalho prático apresenta exemplos de implementação de conceitos de **Domain-Driven Design (DDD)** e **Eventos de Domínio**, aplicados ao projeto **Pet Friends**.  
O objetivo é demonstrar a criação de agregados, métodos de negócio, eventos de domínio e conceitos de mensageria.

---

## 📋 Conteúdo do TP2

O TP2 responde às seguintes questões do curso:

### **Questão 6: Criação de uma entidade agregada com referência a outro agregado**
- Demonstra como modelar uma entidade que compõe um agregado e faz referência a outro agregado dentro do projeto Pet Friends.

### **Questão 7: Método de negócio com previsão de publicação de um evento de domínio**
- Mostra um exemplo de método de negócio que realiza uma operação e prevê a publicação de um evento de domínio correspondente.

### **Questão 9: Abstração de um objeto do tipo “evento de domínio”**
- Apresenta uma classe abstrata que representa um evento de domínio genérico, com informações básicas como data de ocorrência.

### **Questão 10: Implementação de um evento de domínio específico**
- Demonstra a implementação concreta de um evento de domínio no projeto, seguindo os conceitos de DDD.

---

## ⚡ Conceitos adicionais

- **Filas vs Tópicos**:  
  - **Filas (Queues)**: uma mensagem processada por apenas um consumidor.  
  - **Tópicos (Topics)**: uma mensagem enviada a vários assinantes.  
  - **Integração**: tópicos para broadcast de eventos, filas para processamento exclusivo.

---
