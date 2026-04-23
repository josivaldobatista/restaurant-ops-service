# 🍽️ Restaurant Ops Service

Backend para gerenciamento operacional de restaurantes, focado em comandas, pedidos, cozinha e fluxo de atendimento em tempo real.

---

## 🎯 Objetivo

Este projeto tem como objetivo fornecer uma API robusta para:

- Controle de comandas por mesa
- Gestão de pedidos (salão → cozinha → entrega)
- Comunicação entre garçom, cozinha e caixa
- Fechamento de contas e pagamentos
- Geração de comprovantes (PDF / impressão térmica)
- Base para sistema SaaS de restaurantes

---

## 🧠 Visão do Produto

O sistema não é apenas um CRUD de pedidos.

Ele representa o fluxo real de operação de um restaurante:

Garçom → Pedido → Cozinha → Pronto → Entrega → Caixa → Pagamento

Cada etapa possui regras e estados bem definidos.

---

## 🧱 Stack Tecnológica

- Java 21
- Spring Boot 3
- Spring Web (REST API)
- Spring Data JPA
- Spring Security
- PostgreSQL
- Flyway (versionamento de banco)
- MapStruct (mapeamento DTO ↔ entidade)
- Lombok
- SpringDoc OpenAPI (Swagger)
- Actuator (monitoramento)

---

## 📦 Estrutura do Projeto (base)
```
com.jfb.restaurantops
├── common
│   ├── api
│   ├── exception
│   └── model
├── config
├── auth
│   ├── api
│   │   ├── request
│   │   └── response
│   ├── application
│   ├── domain
│   │   ├── model
│   │   ├── repository
│   │   └── service
│   ├── infrastructure
│   │   └── security
│   └── mapper
├── user
│   ├── api
│   │   ├── request
│   │   └── response
│   ├── application
│   ├── domain
│   │   ├── model
│   │   ├── repository
│   │   └── enums
│   ├── infrastructure
│   │   └── persistence
│   └── mapper
├── product
│   ├── api
│   │   ├── request
│   │   └── response
│   ├── application
│   ├── domain
│   │   ├── model
│   │   ├── repository
│   │   └── enums
│   ├── infrastructure
│   │   └── persistence
│   └── mapper
├── table
│   ├── api
│   │   ├── request
│   │   └── response
│   ├── application
│   ├── domain
│   │   ├── model
│   │   ├── repository
│   │   └── enums
│   ├── infrastructure
│   │   └── persistence
│   └── mapper
├── order
│   ├── api
│   │   ├── request
│   │   └── response
│   ├── application
│   ├── domain
│   │   ├── model
│   │   ├── repository
│   │   ├── enums
│   │   └── service
│   ├── infrastructure
│   │   └── persistence
│   └── mapper
├── payment
│   ├── api
│   │   ├── request
│   │   └── response
│   ├── application
│   ├── domain
│   │   ├── model
│   │   ├── repository
│   │   └── enums
│   ├── infrastructure
│   │   └── persistence
│   └── mapper
└── receipt
    ├── api
    │   ├── request
    │   └── response
    ├── application
    ├── domain
    │   ├── model
    │   └── service
    ├── infrastructure
    └── mapper
```

---

## 🧩 Domínio (MVP)

Principais entidades planejadas:

- User (usuário do sistema)
- Role (perfil: GARCOM, COZINHA, CAIXA, GERENTE)
- Table (mesa)
- Product (produto do cardápio)
- Category (categoria de produto)
- Order (comanda/pedido)
- OrderItem (itens do pedido)
- Payment (pagamento)
- Receipt (comprovante)

---

## 🔄 Ciclo de Vida do Pedido

ABERTO → ENVIADO_PARA_COZINHA → EM_PREPARO → PRONTO → ENTREGUE → FECHADO

Regras importantes:

- Pedido fechado não pode ser alterado
- Item não pode ser adicionado após fechamento
- Status segue ordem controlada (sem pular etapas)

---

## 🔐 Segurança

- Autenticação baseada em Spring Security
- Controle por perfil (RBAC)
- Isolamento por restaurante (futuro multi-tenant)

---

## 📡 API Docs

Após subir a aplicação:

http://localhost:8080/swagger-ui.html

---

## 🚀 Como rodar o projeto

### Pré-requisitos

- Java 21
- Maven
- PostgreSQL

---

### 1. Clonar o projeto

git clone https://github.com/seu-usuario/restaurant-ops-service.git
cd restaurant-ops-service

---

### 2. Configurar banco de dados

Crie um banco PostgreSQL:

CREATE DATABASE restaurant_ops;

Configure o application.yml:

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/restaurant_ops
    username: postgres
    password: postgres

  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: true

  flyway:
    enabled: true

---

### 3. Rodar a aplicação

./mvnw spring-boot:run

ou

mvn spring-boot:run

---

## 🧪 Testes

mvn test

---

## 🧭 Roadmap

### MVP
- [ ] Autenticação e usuários
- [ ] CRUD de produtos
- [ ] CRUD de mesas
- [ ] Criar comanda/pedido
- [ ] Adicionar itens
- [ ] Cálculo de total
- [ ] Fechamento de pedido

### Próximos passos
- [ ] Atualização em tempo real (WebSocket)
- [ ] Tela de cozinha
- [ ] Impressão térmica
- [ ] Geração de PDF
- [ ] Relatórios
- [ ] Multi-tenant

---

## ⚠️ Decisões de Arquitetura

- Separação clara entre Controller, Service e Domain
- DTOs para entrada/saída (não expor entidades)
- Regras de negócio centralizadas no domínio
- Uso de MapStruct para evitar código boilerplate
- Flyway para controle de schema (evitar ddl-auto=update)

---

## 🧠 Aprendizados esperados

Este projeto foi pensado para evoluir habilidades em:

- Modelagem de domínio real
- Controle de estado (workflow)
- Concorrência
- Arquitetura limpa
- Boas práticas de backend
- Sistemas distribuídos (futuro)

---

## 📌 Observação

Este projeto está em evolução contínua e serve como base para um produto real.

---

## 📄 Licença

Uso educacional / portfólio.
