# 💊 Farmácia API

Projeto desenvolvido durante o Bootcamp Java Full Stack da Generation Brasil.

# 💊 Farmácia API

Projeto desenvolvido durante o Bootcamp **Java Full Stack da Generation Brasil**.

A aplicação consiste em um sistema de comércio eletrônico (e-commerce) para uma farmácia, desenvolvido utilizando **Spring Boot**, com persistência de dados em banco MySQL e implementação de operações CRUD.

O projeto tem como objetivo aplicar conceitos de desenvolvimento de APIs REST, organização em camadas, persistência de dados com JPA/Hibernate e relacionamento entre entidades.

---

## 🚀 Tecnologias utilizadas

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* STS (Spring Tool Suite)
* Insomnia
* Git e GitHub

---

## 📌 Funcionalidades

A aplicação possui dois recursos principais:

### 📂 Categoria

Responsável pelo gerenciamento das categorias de produtos.

Funcionalidades disponíveis:

* Listar todas as categorias
* Buscar categoria por ID
* Buscar categoria pelo nome
* Cadastrar uma nova categoria
* Atualizar uma categoria existente
* Remover uma categoria

---

### 💊 Produto

Responsável pelo gerenciamento dos produtos da farmácia.

Funcionalidades disponíveis:

* Listar todos os produtos
* Buscar produto por ID
* Buscar produtos pelo nome
* Cadastrar um novo produto
* Atualizar um produto existente
* Remover um produto

---

## 🔗 Relacionamento entre entidades

O projeto possui um relacionamento **Um para Muitos (1:N)** entre Categoria e Produto.

Uma categoria pode possuir vários produtos:

```
Categoria (1) -------- (N) Produto
```

Exemplo:

```
Medicamentos
    |
    |-- Dipirona
    |-- Paracetamol
    |-- Ibuprofeno
```

---

## 🗂️ Estrutura do projeto

```
src/main/java/com/generation/farmacia

├── controller
│   ├── CategoriaController.java
│   └── ProdutoController.java
│
├── model
│   ├── Categoria.java
│   └── Produto.java
│
├── repository
│   ├── CategoriaRepository.java
│   └── ProdutoRepository.java
│
└── FarmaciaApplication.java
```

---

## 🛢️ Banco de dados

Banco utilizado:

```
MySQL
```

As tabelas criadas:

```
tb_categorias
tb_produtos
```

O relacionamento entre as tabelas é realizado através da chave estrangeira:

```
categoria_id
```

presente na tabela de produtos.

---

## 🧪 Testes da API

Os testes dos endpoints foram realizados utilizando o **Insomnia**.

Principais endpoints:

### Categoria

```
GET    /categorias
GET    /categorias/{id}
GET    /categorias/nome/{nome}
POST   /categorias
PUT    /categorias
DELETE /categorias/{id}
```

### Produto

```
GET    /produtos
GET    /produtos/{id}
GET    /produtos/nome/{nome}
POST   /produtos
PUT    /produtos
DELETE /produtos/{id}
```

---

## 🌱 Controle de versão

O desenvolvimento foi organizado utilizando Git Flow com branches por etapa:

```
main
│
├── 01_Configurando_Projeto
│
├── 02_CRUD_Categoria
│
└── 03_CRUD_Produto_Relacionamento
```

---

## 👩‍💻 Desenvolvido por

**Danielle Soares**

Projeto desenvolvido como parte do Bootcamp Java Full Stack - Generation Brasil.
