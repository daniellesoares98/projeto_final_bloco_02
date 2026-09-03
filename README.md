# 💊 Farmácia | API REST

API REST de uma farmácia desenvolvida individualmente como **Performance Goal do Bloco 02** durante o Bootcamp Java Full Stack da Generation Brasil.

O projeto representa a etapa de Back-end da aplicação Farmácia e foi desenvolvido utilizando **Java, Spring Boot e MySQL**, com implementação de operações CRUD e relacionamento entre entidades.

Posteriormente, durante o Bloco 03 do bootcamp, o projeto recebeu uma interface desenvolvida com **React e TypeScript**, permitindo aplicar na prática a integração entre Front-end e Back-end.

O objetivo desta etapa foi colocar em prática conceitos relacionados ao desenvolvimento de APIs REST, organização em camadas, persistência de dados com JPA e relacionamento entre entidades.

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

## 🔗 Continuação no Front-end

Após o desenvolvimento desta API durante o Bloco 02, o projeto Farmácia continuou sendo desenvolvido durante o módulo de Front-end do bootcamp.

A interface foi construída utilizando **React e TypeScript** e realiza a integração com a API desenvolvida nesta etapa.

### Fluxo da aplicação

`React + TypeScript` → `Axios` → `API REST` → `Java + Spring Boot` → `MySQL`

### Repositório Front-end

`projeto_final_bloco_03`

Interface da Farmácia desenvolvida durante o Bloco 03 do Bootcamp Java Full Stack da Generation Brasil.
---

## 👩‍💻 Desenvolvido por

**Danielle Soares**

Projeto desenvolvido como parte do Bootcamp Java Full Stack - Generation Brasil.
