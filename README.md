# 📘 Sistema de Reserva de Salas — AP2

Este projeto foi desenvolvido como Avaliação de Produto 2 (AP2) da disciplina, atendendo ao requisito de criar uma aplicação completa com CRUD, banco de dados, API em funcionamento e demonstração em vídeo.

A aplicação permite gerenciar salas, usuários e reservas, utilizando Spring Boot, MySQL e Docker.

---

## 🚀 Tecnologias Utilizadas
- Java 21  
- Spring Boot 3  
- Spring Web  
- Spring Data JPA  
- Spring Security (Autenticação Basic)  
- MySQL 8  
- Docker + Docker Compose  
- Maven  

---

## 📂 Estrutura do Projeto

### **Camada de Modelo (Entities)**
- Sala  
- Reserva  
- Usuario  

### **Camada de Repositório**
- SalaRepository  
- ReservaRepository  
- UsuarioRepository  

### **Camada de Controller**
- SalaController  
- ReservaController  
- UsuarioController  

### **Configurações**
- SecurityConfig  
  - Autenticação Basic usando usuários cadastrados na tabela `usuarios`

---

## 🔐 Autenticação

A API utiliza Basic Auth com login e senha armazenados no banco.

### Exemplo de usuário padrão:

| Campo | Valor |
|-------|--------|
| Email | alfredo@example.com |
| Senha | 123 |

### Uso em requisições:
```bash
curl -u alfredo@example.com:123 http://localhost:8080/api/salas
```

---

## 🐳 Como Executar com Docker

Certifique-se de ter Docker e Docker Compose instalados.

### **1️⃣ Subir toda a aplicação**
```bash
docker-compose up -d --build
```

### **2️⃣ Verificar containers**
```bash
docker ps
```

Você verá:
- API rodando em `localhost:8080`
- MySQL rodando em `localhost:3306`

### **3️⃣ Acessar o banco (opcional)**
```bash
docker exec -it sistemareservasalas-ap2-final-mysql-1 mysql -ualfredo -p123
```

---

## 📌 Endpoints da API

### **Salas**
| Método | Endpoint          | Descrição        |
|--------|-------------------|------------------|
| GET    | /api/salas        | Lista salas      |
| POST   | /api/salas        | Cadastra sala    |
| PUT    | /api/salas/{id}   | Atualiza sala    |
| DELETE | /api/salas/{id}   | Remove sala      |

### **Reservas**
| Método | Endpoint          | Descrição        |
|--------|-------------------|------------------|
| GET    | /api/reservas     | Lista reservas   |
| POST   | /api/reservas     | Cadastra reserva |

### **Usuários**
| Método | Endpoint          | Descrição             |
|--------|-------------------|------------------------|
| GET    | /api/usuarios     | Lista usuários         |
| POST   | /api/usuarios     | Cadastra novo usuário  |

---

## 🧪 Exemplos de Requisições

### Listar salas
```bash
curl -u alfredo@example.com:123 http://localhost:8080/api/salas
```

### Listar usuários
```bash
curl -u alfredo@example.com:123 http://localhost:8080/api/usuarios
```

### Listar reservas
```bash
curl -u alfredo@example.com:123 http://localhost:8080/api/reservas
```

---

## 📝 Banco de Dados

As tabelas são criadas automaticamente via script `banco.sql`:

- salas  
- reservas  
- usuarios  

O arquivo é carregado automaticamente pelo Docker na criação do MySQL.
