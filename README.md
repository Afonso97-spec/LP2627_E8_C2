<div align="center">

# 📍 Perdidos e Achados

### 🌐 2.ª Componente — Desenvolvimento do Serviço Web REST

**Universidade Portucalense**  
Laboratório de Programação  
Equipa 8 | Ano Letivo 2026/2027

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.9-green?logo=springboot)
![Spring Security](https://img.shields.io/badge/Spring_Security-Security-darkgreen?logo=springsecurity)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue?logo=mysql)
![Maven](https://img.shields.io/badge/Maven-Build-red?logo=apachemaven)
![Postman](https://img.shields.io/badge/Postman-API_Testing-orange?logo=postman)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-brightgreen?logo=swagger)
![REST](https://img.shields.io/badge/REST-API-purple)

---

### 🔗 Acessos Rápidos

[📚 Swagger Editor Online](https://editor.swagger.io/) •
[📄 OpenAPI JSON](docs/openapi.json) •
[🌐 Swagger UI Local](http://localhost:8080/swagger-ui/index.html) •
[💻 Terceira Componente](https://github.com/Afonso97-spec/LP2627_E8_C3)

</div>

---

> [!TIP]
> **Consulta rápida da documentação da API**
>
> Para visualizar a documentação sem executar o servidor, basta abrir
> o ficheiro [openapi.json](docs/openapi.json), copiar todo o seu
> conteúdo e colá-lo no [Swagger Editor](https://editor.swagger.io/).

---

## 📑 Índice

- [📖 Descrição do Projeto](#descricao)
- [🎯 Objetivos](#objetivos)
- [🛠️ Tecnologias Utilizadas](#tecnologias)
- [🏗️ Arquitetura do Projeto](#arquitetura)
- [📂 Estrutura do Projeto](#estrutura)
- [⚙️ Configuração do Projeto](#configuracao)
- [🗄️ Configuração da Base de Dados](#database)
- [🚀 Execução da Aplicação](#execucao)
- [🔐 Sistema de Autenticação](#autenticacao)
- [👥 Perfis e Permissões](#permissoes)
- [🌐 Endpoints da API REST](#endpoints)
- [📦 Estados dos Registos](#estados)
- [📚 Swagger e OpenAPI](#swagger)
- [📬 Utilização do Postman](#postman)
- [🧪 Exemplos de Pedidos](#exemplos)
- [✅ Testes Funcionais](#testes)
- [⚠️ Tratamento de Erros](#erros)
- [🔒 Segurança e Confidencialidade](#seguranca)
- [🔄 Integração com a Terceira Componente](#integracao)
- [📋 Organização do Trabalho](#organizacao)
- [👨‍💻 Equipa de Desenvolvimento](#equipa)

---

<a id="descricao"></a>

## 📖 Descrição do Projeto

O projeto **Perdidos e Achados** foi desenvolvido no âmbito da unidade
curricular de Laboratório de Programação, da Universidade Portucalense.

O objetivo principal do projeto consiste no desenvolvimento de um sistema
que permita a gestão de objetos perdidos e encontrados, facilitando o seu
registo, classificação, pesquisa e recuperação.

A segunda componente consiste no desenvolvimento de um serviço web
através de uma API REST, utilizando Java, Spring Boot e MySQL.

A API é responsável pela gestão dos dados, aplicação das regras de
negócio, autenticação das contas, controlo de permissões e comunicação
com a base de dados.

Este serviço disponibiliza os recursos necessários para a utilização
da aplicação gráfica desenvolvida na terceira componente, em JavaFX.

---

<a id="objetivos"></a>

## 🎯 Objetivos

Os principais objetivos desta componente são:

- Desenvolver uma API REST utilizando Spring Boot.
- Implementar operações CRUD.
- Garantir a persistência dos dados através do MySQL.
- Implementar um sistema de autenticação.
- Diferenciar utilizadores e administradores.
- Implementar mecanismos de controlo de permissões.
- Permitir a gestão de objetos perdidos e encontrados.
- Permitir a gestão de categorias, subcategorias e marcas.
- Disponibilizar funcionalidades de consulta e pesquisa.
- Permitir a consulta do histórico de registos.
- Implementar a recuperação e devolução de objetos.
- Garantir a validação dos dados recebidos.
- Implementar tratamentos de erros HTTP.
- Documentar os endpoints através do OpenAPI e Swagger.
- Testar os pedidos HTTP através do Postman.
- Disponibilizar um serviço web para a terceira componente.

---

<a id="tecnologias"></a>

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Finalidade |
|------------|------------|
| ☕ Java 21 | Linguagem de programação |
| 🍃 Spring Boot 4.0.9 | Desenvolvimento da API REST |
| 🔐 Spring Security | Autenticação e controlo de acessos |
| 📦 Spring Data JPA | Comunicação com a base de dados |
| 🗃️ Hibernate | Mapeamento objeto-relacional |
| 🗄️ MySQL | Armazenamento persistente dos dados |
| 🔑 BCrypt | Proteção das palavras-passe |
| 📦 Maven | Gestão de dependências e compilação |
| 🔄 JSON | Formato de troca de dados |
| 📬 Postman | Realização de testes à API REST |
| 📚 Swagger UI | Visualização interativa da documentação |
| 📝 Swagger Editor | Consulta e edição da especificação OpenAPI |
| 📄 OpenAPI | Especificação dos endpoints |
| 💻 Eclipse | Ambiente de desenvolvimento |
| 🐙 GitHub | Controlo de versões e trabalho colaborativo |
| 📋 Microsoft Planner | Organização e distribuição das tarefas |

---

<a id="arquitetura"></a>

## 🏗️ Arquitetura do Projeto

A aplicação encontra-se organizada segundo uma arquitetura por camadas,
permitindo uma melhor separação de responsabilidades, organização do
código e manutenção do sistema.

```mermaid
flowchart TD
    A[Postman / Aplicação JavaFX] -->|Pedido HTTP| B[Spring Security]
    B --> C[Controller]
    C --> D[Service]
    D --> E[Mapper]
    D --> F[Repository]
    F --> G[(MySQL)]
    E --> H[DTO / Entity]
```

### 🎛️ Controller

Responsável por receber os pedidos HTTP, encaminhar os dados para os
respetivos serviços e devolver as respostas ao cliente.

### ⚙️ Service

Responsável pela implementação das regras de negócio, validação dos
dados, verificação de permissões e coordenação das operações.

### 🔄 Mapper

Responsável pela conversão entre entidades e DTOs, permitindo separar
a representação dos dados da base de dados dos objetos enviados pela API.

### 📦 DTO — Data Transfer Object

Responsável pelo transporte dos dados entre o cliente e o servidor,
permitindo controlar a informação recebida e disponibilizada.

### 🗄️ Repository

Responsável pela comunicação com a base de dados através do Spring Data
JPA, permitindo realizar operações de criação, consulta, atualização
e eliminação.

### 📋 Entity

Representa os objetos persistentes da aplicação e estabelece o respetivo
mapeamento com as tabelas da base de dados.

### 🔐 Spring Security

Responsável pela autenticação, gestão das sessões e controlo de acesso
aos recursos disponibilizados pela API.

### 🔄 Exemplo do fluxo de criação de um registo

```mermaid
sequenceDiagram
    participant C as Cliente
    participant A as Controller
    participant S as Service
    participant M as Mapper
    participant R as Repository
    participant B as MySQL

    C->>A: POST /api/registos
    A->>S: criarRegisto(dto)
    S->>S: Validar dados e permissões
    S->>M: toEntity(dto)
    M-->>S: Entidade Registo
    S->>R: save(registo)
    R->>B: Guardar registo
    B-->>R: Registo guardado
    R-->>S: Entidade persistida
    S->>M: toDTO(registo)
    M-->>S: RegistoDTO
    S-->>A: Registo criado
    A-->>C: 201 Created
```

---

<a id="estrutura"></a>

## 📂 Estrutura do Projeto

```text
perdidosapi/
│
├── docs/
│   └── openapi.json
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/upt/lp/perdidosapi/
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   ├── AdministradorController.java
│   │   │       │   ├── AutenticacaoController.java
│   │   │       │   ├── CategoriaController.java
│   │   │       │   ├── ConsultaRegistosController.java
│   │   │       │   ├── MarcaController.java
│   │   │       │   ├── RegistoController.java
│   │   │       │   ├── SubCategoriaController.java
│   │   │       │   └── UtilizadorController.java
│   │   │       │
│   │   │       ├── entity/
│   │   │       │   ├── Administrador.java
│   │   │       │   ├── Categoria.java
│   │   │       │   ├── Estado.java
│   │   │       │   ├── Marca.java
│   │   │       │   ├── Papel.java
│   │   │       │   ├── Registo.java
│   │   │       │   ├── SubCategoria.java
│   │   │       │   └── Utilizador.java
│   │   │       │
│   │   │       ├── entityDTOs/
│   │   │       ├── mapper/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       │
│   │   │       └── PerdidosapiApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── pom.xml
└── README.md
```

### 📁 Organização dos Packages e Diretórios

| Package / Diretório | Responsabilidade |
|---------------------|------------------|
| `docs` | Documentação da API em formato OpenAPI |
| `controller` | Receção e processamento dos pedidos HTTP |
| `entity` | Representação das entidades e enumerações |
| `entityDTOs` | Objetos de transferência de dados |
| `mapper` | Conversão entre entidades e DTOs |
| `repository` | Acesso à base de dados |
| `service` | Regras de negócio e validações |
| `resources` | Ficheiros de configuração da aplicação |

---

<a id="configuracao"></a>

## ⚙️ Configuração do Projeto

### 📌 Pré-requisitos

Antes de executar a aplicação, é necessário ter instalado:

- Java Development Kit (JDK) 21;
- Apache Maven;
- MySQL Server;
- MySQL Workbench ou outro cliente MySQL;
- Eclipse IDE ou outro ambiente compatível;
- Postman, para realização dos testes;
- Git, para clonar o repositório.

### 1️⃣ Clonar o Repositório

```bash
git clone https://github.com/Afonso97-spec/LP2627_E8_C2.git
```

Entrar na pasta do projeto.

```bash
cd LP2627_E8_C2
```

Caso o projeto Maven se encontre numa subpasta, entrar na pasta
que contém o ficheiro `pom.xml`.

### 2️⃣ Verificar a instalação do Java

```bash
java -version
```

Deve estar instalada a versão 21 do Java.

### 3️⃣ Verificar a instalação do Maven

```bash
mvn -version
```

Confirmar que o Maven está a utilizar o JDK 21.

### 4️⃣ Obter as dependências

Na pasta que contém o ficheiro `pom.xml`, executar:

```bash
mvn clean compile
```

O Maven irá obter as dependências necessárias e compilar o projeto.

---

<a id="database"></a>

## 🗄️ Configuração da Base de Dados

A aplicação utiliza o MySQL para garantir a persistência dos dados.

### 1️⃣ Criar a base de dados

Abrir o MySQL Workbench e executar o seguinte comando SQL:

```sql
CREATE DATABASE IF NOT EXISTS perdidosapi_perfis
CHARACTER SET utf8mb4;
```

Selecionar a base de dados criada.

```sql
USE perdidosapi_perfis;
```

### 2️⃣ Configurar o ficheiro application.properties

O ficheiro de configuração encontra-se na seguinte localização:

```text
src/main/resources/application.properties
```

Exemplo de configuração utilizando variáveis de ambiente:

```properties
spring.application.name=perdidosapi

# Configuração da base de dados
spring.datasource.url=${SPRING_DATASOURCE_URL}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Configuração do Hibernate
spring.jpa.hibernate.ddl-auto=update

# Configuração do servidor
server.address=localhost
server.port=8080
server.forward-headers-strategy=none

# Configuração da sessão
server.servlet.session.timeout=30m
server.servlet.session.cookie.same-site=strict
```

### 3️⃣ Configurar as variáveis de ambiente

No Eclipse, selecionar:

1. `Run`
2. `Run Configurations`
3. `Java Application`
4. `PerdidosapiApplication`
5. `Environment`
6. `New`

Adicionar as seguintes variáveis:

| Variável | Valor |
|----------|-------|
| `SPRING_DATASOURCE_URL` | `jdbc:mysql://localhost:3306/perdidosapi_perfis?serverTimezone=UTC` |
| `SPRING_DATASOURCE_USERNAME` | Nome de utilizador local do MySQL |
| `SPRING_DATASOURCE_PASSWORD` | Palavra-passe local do MySQL |

Após adicionar as variáveis, selecionar `Apply` e `Run`.

> [!IMPORTANT]
> As credenciais da base de dados devem ser configuradas individualmente
> por cada elemento da equipa e mantidas fora do repositório GitHub.

### 4️⃣ Criação das tabelas

A propriedade seguinte permite ao Hibernate atualizar a estrutura das
tabelas durante o desenvolvimento local.

```properties
spring.jpa.hibernate.ddl-auto=update
```

A conta utilizada no MySQL deve possuir as permissões necessárias
para criar e atualizar as tabelas.

### 5️⃣ Consultar as tabelas criadas

Após iniciar a aplicação, executar no MySQL Workbench:

```sql
USE perdidosapi_perfis;

SHOW TABLES;
```

---

<a id="execucao"></a>

## 🚀 Execução da Aplicação

A aplicação pode ser executada através do Eclipse ou da linha de comandos.

### 💻 Executar através do Eclipse

1. Abrir o Eclipse.
2. Selecionar `File`.
3. Selecionar `Import`.
4. Escolher `Maven`.
5. Selecionar `Existing Maven Projects`.
6. Escolher a pasta que contém o ficheiro `pom.xml`.
7. Clicar em `Finish`.
8. Aguardar pela instalação das dependências.
9. Confirmar que o MySQL se encontra em execução.
10. Configurar as variáveis de ambiente.
11. Abrir a classe `PerdidosapiApplication.java`.
12. Selecionar `Run As → Java Application`.

### ⌨️ Executar através do terminal

Com as variáveis de ambiente configuradas no terminal, executar:

```bash
mvn spring-boot:run
```

### 📦 Compilar e executar através de um ficheiro JAR

```bash
mvn clean package
```

Após a compilação, executar:

```bash
java -jar target/perdidosapi-0.0.1-SNAPSHOT.jar
```

### ✅ Verificar o funcionamento

Quando a aplicação iniciar corretamente, deverá aparecer na consola
uma mensagem semelhante a:

```text
Tomcat started on port 8080 (http)
Started PerdidosapiApplication
```

O servidor ficará disponível em:

```text
http://localhost:8080
```

O endereço base da API REST será:

```text
http://localhost:8080/api
```

### 🔗 Endereços úteis

| Recurso | Endereço |
|---------|----------|
| 🌐 Servidor | [localhost:8080](http://localhost:8080) |
| 📡 API REST | `http://localhost:8080/api` |
| 🔐 Token CSRF | [Obter token CSRF](http://localhost:8080/api/csrf) |
| 📚 Swagger UI Local | [Abrir Swagger UI](http://localhost:8080/swagger-ui/index.html) |
| 📘 Swagger Local Alternativo | [Abrir Swagger](http://localhost:8080/swagger-ui.html) |
| 📝 Swagger Editor Online | [Abrir Swagger Editor](https://editor.swagger.io/) |
| 📄 OpenAPI Local | [Consultar documentação JSON](http://localhost:8080/v3/api-docs) |
| 📂 OpenAPI do Repositório | [Consultar openapi.json](docs/openapi.json) |

> [!TIP]
> Para verificar rapidamente se o servidor está disponível, abrir o
> Swagger UI local ou realizar um pedido GET ao endpoint `/api/csrf`.

---

<a id="autenticacao"></a>

## 🔐 Sistema de Autenticação

Foi implementado um sistema de autenticação através do Spring Security,
permitindo identificar as contas e controlar o acesso às funcionalidades
da aplicação.

O sistema utiliza sessões HTTP e cookies para manter a autenticação
entre os diferentes pedidos.

### 👤 Utilizador

O utilizador pode criar uma conta através do fornecimento dos seguintes
dados:

- Nome;
- Email;
- Palavra-passe.

A autenticação é realizada através do email e da palavra-passe.

### 🛡️ Administrador

O administrador possui um código de funcionário que permite identificar
a respetiva conta.

A autenticação pode ser realizada através do código de funcionário
e da palavra-passe.

A criação do primeiro administrador sem sessão autenticada encontra-se
limitada à configuração inicial local.

A criação de administradores adicionais exige uma sessão com permissões
de administrador.

### 🔑 Fluxo de autenticação

```mermaid
flowchart TD
    A[Cliente] --> B[Introdução das credenciais]
    B --> C[POST /api/login]
    C --> D[Spring Security]
    D --> E[Consultar conta]
    E --> F[Verificar palavra-passe com BCrypt]
    F --> G{Credenciais válidas?}
    G -->|Sim| H[Criar sessão autenticada]
    G -->|Não| I[401 Unauthorized]
    H --> J[Cookie JSESSIONID]
    J --> K[GET /api/sessao]
    K --> L[Identificar perfil]
```

### 🔒 Proteção das palavras-passe

As palavras-passe são protegidas através do algoritmo BCrypt.

Durante a criação das contas, são aplicadas as seguintes validações:

- A palavra-passe não pode ser nula;
- A palavra-passe não pode estar vazia;
- Deve possuir pelo menos 12 caracteres;
- Não pode ultrapassar 72 bytes em UTF-8.

A verificação das credenciais é realizada através do hash armazenado
na base de dados.

### 🍪 Gestão de sessões

Após uma autenticação bem-sucedida, o servidor estabelece uma sessão
autenticada.

O cliente utiliza o cookie `JSESSIONID` nos pedidos seguintes,
permitindo ao servidor identificar a conta autenticada.

### 🛡️ Proteção CSRF

A aplicação disponibiliza um endpoint para obtenção do token CSRF.

```http
GET /api/csrf
```

A aplicação JavaFX gere automaticamente a obtenção e utilização
deste token nos pedidos que alteram dados.

Para testes locais através do Postman, existe uma configuração
específica limitada a pedidos locais elegíveis.

As verificações de autenticação, autorização e autoria dos registos
continuam a ser aplicadas.

### 🚪 Terminar sessão

O encerramento da sessão é realizado através do seguinte pedido:

```http
POST /api/logout
```

Esta operação invalida a sessão autenticada e remove o cookie
de sessão.

---

<a id="permissoes"></a>

## 👥 Perfis e Permissões

A aplicação disponibiliza dois perfis de acesso, com diferentes
responsabilidades.

| Funcionalidade | 👤 Utilizador | 🛡️ Administrador |
|----------------|:-------------:|:----------------:|
| Iniciar sessão | ✅ | ✅ |
| Terminar sessão | ✅ | ✅ |
| Consultar sessão | ✅ | ✅ |
| Criar registos | ✅ | ✅ |
| Consultar registos pessoais | ✅ | ✅ |
| Consultar todos os registos | ❌ | ✅ |
| Editar registos próprios | ✅ | ❌ |
| Eliminar registos | ❌ | ✅ |
| Consultar objetos encontrados | ✅ | ✅ |
| Marcar como recuperado | ✅ | ❌ |
| Marcar como devolvido | ✅ | ❌ |
| Consultar histórico global | ❌ | ✅ |
| Consultar categorias | ✅ | ✅ |
| Gerir categorias | ❌ | ✅ |
| Consultar subcategorias | ✅ | ✅ |
| Gerir subcategorias | ❌ | ✅ |
| Consultar marcas | ✅ | ✅ |
| Gerir marcas | ❌ | ✅ |
| Consultar utilizadores | ❌ | ✅ |
| Criar administradores adicionais | ❌ | ✅ |

> [!NOTE]
> A edição e a confirmação da recuperação de um objeto estão limitadas
> ao utilizador proprietário do respetivo registo.

---

<a id="endpoints"></a>

## 🌐 Endpoints da API REST

Todos os endpoints apresentados utilizam o seguinte endereço base:

```text
http://localhost:8080/api
```

### 📡 Métodos HTTP

| Método | Finalidade |
|--------|------------|
| 🟢 GET | Consultar informações |
| 🟡 POST | Criar recursos e realizar autenticação |
| 🔵 PUT | Atualizar recursos existentes |
| 🔴 DELETE | Eliminar recursos |

### 🔐 Autenticação

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| 🟢 GET | `/csrf` | Obter token CSRF |
| 🟡 POST | `/login` | Iniciar sessão |
| 🟢 GET | `/sessao` | Consultar conta autenticada |
| 🟡 POST | `/logout` | Terminar sessão |

### 🛡️ Administradores

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| 🟡 POST | `/administradores` | Criar administrador |
| 🟢 GET | `/administradores/{codigoFuncionario}` | Consultar administrador |

### 👤 Utilizadores

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| 🟡 POST | `/utilizadores` | Criar utilizador |
| 🟢 GET | `/utilizadores` | Listar utilizadores |
| 🟢 GET | `/utilizadores/{codigo}` | Consultar utilizador |

### 📋 Registos

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| 🟡 POST | `/registos` | Criar registo |
| 🟢 GET | `/registos` | Listar registos |
| 🟢 GET | `/registos/{id}` | Consultar registo pelo ID |
| 🔵 PUT | `/registos/{id}` | Atualizar registo |
| 🔴 DELETE | `/registos/{id}` | Eliminar registo |
| 🟢 GET | `/registos/historico` | Consultar histórico global |
| 🟢 GET | `/registos/encontrados` | Consultar objetos encontrados |
| 🔵 PUT | `/registos/{id}/recuperado` | Confirmar recuperação ou devolução |

### 📁 Categorias

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| 🟡 POST | `/categorias` | Criar categoria |
| 🟢 GET | `/categorias` | Listar categorias |
| 🟢 GET | `/categorias/{id}` | Consultar categoria |
| 🟢 GET | `/categorias/buscar` | Procurar categoria pelo nome |
| 🟢 GET | `/categorias/{id}/subcategorias` | Consultar subcategorias associadas |
| 🔵 PUT | `/categorias/{id}` | Atualizar categoria |
| 🔴 DELETE | `/categorias/{id}` | Eliminar categoria |

### 🗂️ Subcategorias

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| 🟡 POST | `/subcategorias/categoria/{idCategoria}` | Criar subcategoria |
| 🟢 GET | `/subcategorias` | Listar subcategorias |
| 🟢 GET | `/subcategorias/{id}` | Consultar subcategoria |
| 🟢 GET | `/subcategorias/buscar` | Procurar subcategoria pelo nome |
| 🟢 GET | `/subcategorias/categoria/{idCategoria}` | Consultar por categoria |
| 🔵 PUT | `/subcategorias/{idSubcategoria}/categoria/{idCategoria}` | Atualizar subcategoria |
| 🔴 DELETE | `/subcategorias/{idSubcategoria}/categoria/{idCategoria}` | Eliminar subcategoria |

### 🏷️ Marcas

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| 🟡 POST | `/marcas` | Criar marca |
| 🟢 GET | `/marcas` | Listar marcas |
| 🟢 GET | `/marcas/{id}` | Consultar marca |
| 🔵 PUT | `/marcas/{id}` | Atualizar marca |
| 🔴 DELETE | `/marcas/{id}` | Eliminar marca |

---

<a id="estados"></a>

## 📦 Estados dos Registos

Os registos podem assumir três estados diferentes.

| Estado | Descrição |
|--------|-----------|
| 🟠 PERDIDO | Objeto perdido pelo respetivo proprietário |
| 🔵 ENCONTRADO | Objeto encontrado e ainda não devolvido |
| 🟢 RECUPERADO | Objeto recuperado ou devolvido ao proprietário |

### 🔄 Ciclo de vida de um registo

```mermaid
flowchart TD
    A[Novo Registo] --> B[PERDIDO]
    A --> C[ENCONTRADO]
    B -->|Proprietário recupera o objeto| D[RECUPERADO]
    C -->|Objeto devolvido ao proprietário| D
    D --> E[Manter no histórico]
```

### 📌 Regras de negócio

- Um registo pode ser criado como PERDIDO ou ENCONTRADO.
- Um registo não pode ser criado diretamente como RECUPERADO.
- Apenas o autor pode confirmar a recuperação ou devolução.
- Um objeto recuperado permanece no histórico.
- Um objeto devolvido deixa de aparecer na listagem de encontrados.
- A recuperação mantém o identificador original do registo.
- A repetição da confirmação mantém o mesmo estado final.
- A marca é opcional.
- A subcategoria deve pertencer à categoria selecionada.
- Apenas os administradores podem eliminar registos.

---

<a id="swagger"></a>

## 📚 Documentação da API — Swagger e OpenAPI

A documentação da API REST foi desenvolvida através do Springdoc
OpenAPI, permitindo consultar as operações disponíveis e compreender
o funcionamento dos serviços implementados.

A documentação pode ser consultada de duas formas:

- 🌍 Através do Swagger Editor online, utilizando o ficheiro OpenAPI.
- 💻 Através do Swagger UI local, com o servidor em execução.

<div align="center">

### 🚀 Aceder à documentação

[![Swagger Editor](https://img.shields.io/badge/ABRIR_SWAGGER_EDITOR-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)](https://editor.swagger.io/)

[![OpenAPI JSON](https://img.shields.io/badge/CONSULTAR_OPENAPI_JSON-0085CA?style=for-the-badge&logo=openapiinitiative&logoColor=white)](docs/openapi.json)

[![Swagger Local](https://img.shields.io/badge/ABRIR_SWAGGER_LOCAL-228B22?style=for-the-badge&logo=swagger&logoColor=white)](http://localhost:8080/swagger-ui/index.html)

</div>

---

### 🌍 Opção 1 — Swagger Editor Online

Esta opção permite consultar a documentação da API sem ser necessário
executar o servidor Spring Boot ou iniciar a base de dados MySQL.

O ficheiro que contém a especificação OpenAPI da aplicação encontra-se
disponível na pasta `docs` do repositório.

```text
docs/openapi.json
```

#### 📋 Como consultar a documentação

1. Aceder à pasta [docs](docs/) do repositório.

2. Abrir o ficheiro [openapi.json](docs/openapi.json).

3. Clicar na opção `Raw` do GitHub para visualizar o conteúdo original
   do ficheiro.

4. Selecionar todo o conteúdo do ficheiro através de `Ctrl + A`.

5. Copiar o conteúdo através de `Ctrl + C`.

6. Aceder ao seguinte endereço:

   **[https://editor.swagger.io/](https://editor.swagger.io/)**

7. Selecionar e apagar o conteúdo de exemplo apresentado no painel
   esquerdo do Swagger Editor.

8. Colar o conteúdo do ficheiro `openapi.json` através de `Ctrl + V`.

9. Caso seja apresentada uma opção de conversão para YAML, pode ser
   aceite para facilitar a leitura da especificação.

10. Consultar a documentação da API apresentada no painel direito.

```mermaid
flowchart TD
    A[Abrir a pasta docs] --> B[Abrir openapi.json]
    B --> C[Copiar todo o conteúdo]
    C --> D[Aceder ao Swagger Editor]
    D --> E[Apagar o conteúdo de exemplo]
    E --> F[Colar o conteúdo do openapi.json]
    F --> G[Visualizar a documentação da API]
```

> [!IMPORTANT]
> Para consultar a documentação através do Swagger Editor online,
> deve ser copiado todo o conteúdo do ficheiro `docs/openapi.json`,
> incluindo as chavetas iniciais e finais.
>
> A consulta da documentação não exige a execução do servidor local.
> A execução dos pedidos HTTP requer acesso ao servidor da API.

---

### 💻 Opção 2 — Swagger UI Local

O Swagger UI disponibiliza uma interface gráfica que permite explorar
os endpoints implementados na aplicação.

Para utilizar esta opção, é necessário iniciar o servidor Spring Boot.

#### 📋 Como consultar a documentação local

1. Iniciar o MySQL.
2. Executar a classe `PerdidosapiApplication.java`.
3. Aguardar pelo arranque completo do servidor.
4. Abrir o seguinte endereço no navegador.

**[📚 Abrir Swagger UI Local](http://localhost:8080/swagger-ui/index.html)**

```text
http://localhost:8080/swagger-ui/index.html
```

Também é possível utilizar o endereço alternativo:

**[📘 Abrir Swagger Local Alternativo](http://localhost:8080/swagger-ui.html)**

```text
http://localhost:8080/swagger-ui.html
```

---

### 📄 Consultar a especificação OpenAPI diretamente

Com o servidor em execução, a especificação OpenAPI gerada
automaticamente pelo Springdoc pode ser consultada através do seguinte
endereço:

**[📄 Consultar OpenAPI JSON Local](http://localhost:8080/v3/api-docs)**

```text
http://localhost:8080/v3/api-docs
```

O ficheiro disponibilizado na pasta `docs` inclui ainda a documentação
das operações de login e logout implementadas através do Spring Security.

---

### 🔗 Resumo dos acessos à documentação

| Recurso | Acesso | Servidor necessário |
|---------|--------|:-------------------:|
| 🌍 Swagger Editor Online | [Abrir Swagger Editor](https://editor.swagger.io/) | ❌ |
| 📂 OpenAPI do Repositório | [Abrir openapi.json](docs/openapi.json) | ❌ |
| 📚 Swagger UI Local | [Abrir Swagger UI](http://localhost:8080/swagger-ui/index.html) | ✅ |
| 📘 Swagger Local Alternativo | [Abrir Swagger](http://localhost:8080/swagger-ui.html) | ✅ |
| 📄 OpenAPI Local | [Consultar JSON](http://localhost:8080/v3/api-docs) | ✅ |

### 📋 Informação disponível na documentação

- ✅ Endpoints disponíveis;
- ✅ Métodos HTTP;
- ✅ Parâmetros obrigatórios e opcionais;
- ✅ Estrutura dos objetos JSON;
- ✅ Exemplos de pedidos e respostas;
- ✅ Códigos de resposta HTTP;
- ✅ Modelos de dados;
- ✅ Descrição das operações;
- ✅ Informação sobre autenticação e permissões.

### 🧪 Como testar um endpoint através do Swagger UI

1. Iniciar o servidor Spring Boot.
2. Abrir o [Swagger UI](http://localhost:8080/swagger-ui/index.html).
3. Selecionar o Controller pretendido.
4. Selecionar o endpoint que se pretende consultar.
5. Clicar em `Try it out`.
6. Preencher os parâmetros necessários.
7. Clicar em `Execute`.
8. Analisar o código HTTP e o conteúdo da resposta.

Os endpoints protegidos continuam sujeitos às regras de autenticação,
autorização e proteção CSRF configuradas no servidor.

### 🧩 Anotações utilizadas

| Anotação | Finalidade |
|----------|------------|
| `@Operation` | Descrever uma operação |
| `@ApiResponse` | Documentar uma resposta HTTP |
| `@Schema` | Documentar os atributos dos modelos |
| `@RestController` | Identificar um controlador REST |
| `@RequestMapping` | Definir o caminho base de um recurso |
| `@GetMapping` | Receber pedidos GET |
| `@PostMapping` | Receber pedidos POST |
| `@PutMapping` | Receber pedidos PUT |
| `@DeleteMapping` | Receber pedidos DELETE |
| `@RequestBody` | Receber dados presentes no corpo do pedido |
| `@PathVariable` | Receber parâmetros presentes no URL |
| `@RequestParam` | Receber parâmetros de pesquisa |

### 📊 Informação técnica da documentação

| Informação | Valor |
|------------|-------|
| Especificação | OpenAPI 3.1.0 |
| Biblioteca | Springdoc OpenAPI |
| Versão do Springdoc | 3.0.3 |
| Formato da documentação | JSON |
| Caminhos documentados no ficheiro | 24 |
| Operações HTTP documentadas no ficheiro | 36 |
| Documentação online | Swagger Editor |
| Documentação local | Swagger UI |
| Localização | `docs/openapi.json` |

---

<a id="postman"></a>

## 📬 Utilização do Postman

O Postman permite testar os endpoints da aplicação através da realização
de pedidos HTTP e da análise das respostas devolvidas pelo servidor.

### 📥 Importar a coleção

1. Abrir o Postman.
2. Selecionar a opção `Import`.
3. Selecionar o ficheiro da coleção da equipa.
4. Confirmar a importação.
5. Abrir a coleção importada.
6. Confirmar que o servidor está em execução.
7. Executar os pedidos pela ordem recomendada.

Coleção de testes da equipa:

```text
PerdidosAPI-Manual-V3.postman_collection.json
```

### 📁 Organização da coleção

```text
📬 Perdidos API — Equipa 8
│
├── 📁 01 · Criar contas
├── 📁 02 · Administrador | Contas
├── 📁 03 · Administrador | Catálogo
├── 📁 04 · Utilizador | Histórico e filtros
├── 📁 05 · Utilizador | Recuperação e permissões
├── 📁 06 · Administrador | Ocorrências
├── 📁 07 · Utilizadores | Encontrados e privacidade
├── 📁 08 · Opcional | Eliminar dados de teste
└── 📁 09 · Diagnóstico opcional
```

### 📌 Ordem recomendada de execução

1. Criar o primeiro administrador.
2. Criar os utilizadores de teste.
3. Iniciar sessão como administrador.
4. Consultar a sessão autenticada.
5. Criar categorias.
6. Criar subcategorias.
7. Criar marcas.
8. Terminar a sessão de administrador.
9. Iniciar sessão como utilizador.
10. Criar registos de objetos perdidos e encontrados.
11. Consultar os registos.
12. Atualizar os registos.
13. Confirmar a recuperação de objetos.
14. Testar as permissões de acesso.
15. Terminar sessão.
16. Iniciar sessão como administrador.
17. Consultar o histórico global.
18. Eliminar apenas os dados de teste pretendidos.

> [!IMPORTANT]
> Os identificadores utilizados nos pedidos devem corresponder aos
> identificadores existentes na base de dados local.

### 🔧 Configuração dos pedidos locais

Nos pedidos realizados através do Postman, utilizar sempre o mesmo
endereço base:

```text
http://localhost:8080/api
```

Na secção `Authorization`, selecionar:

```text
No Auth
```

Para os testes locais elegíveis, configurar o seguinte cabeçalho:

| Key | Value |
|-----|-------|
| `X-Cliente-Local` | `postman` |

Nos pedidos com corpo JSON utilizar também:

| Key | Value |
|-----|-------|
| `Content-Type` | `application/json` |

Nos pedidos de login utilizar:

| Key | Value |
|-----|-------|
| `Content-Type` | `application/x-www-form-urlencoded` |

O Postman deve manter a gestão automática dos cookies ativa para
conservar a sessão entre pedidos.

> [!TIP]
> Utilizar sempre `localhost` durante os testes para garantir que os
> cookies são enviados para o mesmo endereço.

---

<a id="exemplos"></a>

## 🧪 Exemplos de Pedidos

Os exemplos seguintes utilizam dados fictícios destinados exclusivamente
a testes locais.

### 1️⃣ Criar administrador

**Método:** POST

```text
http://localhost:8080/api/administradores
```

**Body → raw → JSON**

```json
{
    "codigoFuncionario": 1002,
    "nome": "Administrador Teste",
    "email": "admin@example.com",
    "password": "ExemploAdmin123!"
}
```

### 2️⃣ Criar utilizador

**Método:** POST

```text
http://localhost:8080/api/utilizadores
```

**Body → raw → JSON**

```json
{
    "nome": "Ana Martins",
    "email": "ana@example.com",
    "password": "ExemploSenha456!"
}
```

### 3️⃣ Login de administrador

**Método:** POST

```text
http://localhost:8080/api/login
```

**Headers**

| Key | Value |
|-----|-------|
| `X-Cliente-Local` | `postman` |

**Body → x-www-form-urlencoded**

| Key | Value |
|-----|-------|
| `username` | `1002` |
| `password` | `ExemploAdmin123!` |

**Resposta esperada**

```http
204 No Content
```

### 4️⃣ Consultar sessão

**Método:** GET

```text
http://localhost:8080/api/sessao
```

Permite consultar os dados da conta autenticada e o respetivo perfil.

### 5️⃣ Criar categoria

**Método:** POST

```text
http://localhost:8080/api/categorias
```

**Body → raw → JSON**

```json
{
    "nome": "Eletrónica"
}
```

### 6️⃣ Criar subcategoria

**Método:** POST

```text
http://localhost:8080/api/subcategorias/categoria/1
```

**Body → raw → JSON**

```json
{
    "nome": "Computadores"
}
```

### 7️⃣ Criar marca

**Método:** POST

```text
http://localhost:8080/api/marcas
```

**Body → raw → JSON**

```json
{
    "nome": "Lenovo"
}
```

### 8️⃣ Terminar sessão

**Método:** POST

```text
http://localhost:8080/api/logout
```

**Headers**

| Key | Value |
|-----|-------|
| `X-Cliente-Local` | `postman` |

**Resposta esperada**

```http
204 No Content
```

### 9️⃣ Login de utilizador

**Método:** POST

```text
http://localhost:8080/api/login
```

**Headers**

| Key | Value |
|-----|-------|
| `X-Cliente-Local` | `postman` |

**Body → x-www-form-urlencoded**

| Key | Value |
|-----|-------|
| `username` | `ana@example.com` |
| `password` | `ExemploSenha456!` |

### 🔟 Criar registo de objeto perdido

**Método:** POST

```text
http://localhost:8080/api/registos
```

**Body → raw → JSON**

```json
{
    "utilizadorId": 1,
    "titulo": "Computador perdido",
    "descricao": "Computador portátil Lenovo de cor preta",
    "categoriaId": 1,
    "subcategoriaId": 1,
    "marcaId": 1,
    "local": "Biblioteca",
    "data": "2026-12-17",
    "hora": "14:30:00",
    "estado": "PERDIDO"
}
```

**Resposta esperada**

```http
201 Created
```

### 1️⃣1️⃣ Criar registo de objeto encontrado

**Método:** POST

```text
http://localhost:8080/api/registos
```

**Body → raw → JSON**

```json
{
    "utilizadorId": 1,
    "titulo": "Computador encontrado",
    "descricao": "Computador portátil de cor cinzenta",
    "categoriaId": 1,
    "subcategoriaId": 1,
    "marcaId": null,
    "local": "Cantina",
    "data": "2026-12-17",
    "hora": "16:00:00",
    "estado": "ENCONTRADO"
}
```

### 1️⃣2️⃣ Consultar registos

**Método:** GET

```text
http://localhost:8080/api/registos
```

A informação devolvida depende das permissões da conta autenticada.

### 1️⃣3️⃣ Consultar um registo pelo ID

**Método:** GET

```text
http://localhost:8080/api/registos/1
```

### 1️⃣4️⃣ Atualizar um registo

**Método:** PUT

```text
http://localhost:8080/api/registos/1
```

**Body → raw → JSON**

```json
{
    "utilizadorId": 1,
    "titulo": "Computador portátil perdido",
    "descricao": "Computador Lenovo preto com carregador",
    "categoriaId": 1,
    "subcategoriaId": 1,
    "marcaId": 1,
    "local": "Sala de estudo",
    "data": "2026-12-17",
    "hora": "15:30:00",
    "estado": "PERDIDO"
}
```

### 1️⃣5️⃣ Consultar objetos encontrados

**Método:** GET

```text
http://localhost:8080/api/registos/encontrados
```

### 1️⃣6️⃣ Marcar um objeto como recuperado

**Método:** PUT

```text
http://localhost:8080/api/registos/1/recuperado
```

**Body → raw → JSON**

```json
{}
```

**Resposta esperada**

```http
200 OK
```

O estado do registo passa para `RECUPERADO`.

### 1️⃣7️⃣ Consultar histórico global

Esta operação requer uma sessão de administrador.

**Método:** GET

```text
http://localhost:8080/api/registos/historico
```

### 1️⃣8️⃣ Eliminar registo

Esta operação requer uma sessão de administrador.

**Método:** DELETE

```text
http://localhost:8080/api/registos/1
```

**Resposta esperada**

```http
204 No Content
```

> [!WARNING]
> A eliminação remove o registo da base de dados.
> Durante a demonstração, utilizar exclusivamente registos de teste.

---

<a id="testes"></a>

## ✅ Testes Funcionais

A seguinte lista pode ser utilizada para verificar o funcionamento
da API durante o desenvolvimento e a demonstração.

### 🔐 Autenticação

- [ ] Criar um utilizador.
- [ ] Criar o primeiro administrador.
- [ ] Iniciar sessão com credenciais válidas.
- [ ] Tentar iniciar sessão com credenciais inválidas.
- [ ] Consultar a sessão autenticada.
- [ ] Terminar sessão.
- [ ] Verificar o acesso sem autenticação.

### 📁 Categorias e Subcategorias

- [ ] Criar uma categoria.
- [ ] Consultar uma categoria.
- [ ] Atualizar uma categoria.
- [ ] Criar uma subcategoria.
- [ ] Associar uma subcategoria a uma categoria.
- [ ] Consultar as subcategorias de uma categoria.
- [ ] Testar uma associação inválida.

### 🏷️ Marcas

- [ ] Criar uma marca.
- [ ] Consultar uma marca.
- [ ] Atualizar uma marca.
- [ ] Eliminar uma marca de teste.

### 📋 Registos

- [ ] Criar um registo de objeto perdido.
- [ ] Criar um registo de objeto encontrado.
- [ ] Criar um registo sem marca.
- [ ] Consultar os registos.
- [ ] Atualizar um registo.
- [ ] Confirmar a recuperação de um objeto.
- [ ] Confirmar a devolução de um objeto.
- [ ] Consultar o histórico global.
- [ ] Eliminar um registo de teste.

### 🛡️ Permissões

- [ ] Impedir um utilizador de eliminar registos.
- [ ] Impedir um utilizador de editar registos de outra conta.
- [ ] Impedir o acesso de utilizadores ao histórico global.
- [ ] Impedir a criação direta de um registo recuperado.
- [ ] Impedir a gestão do catálogo por utilizadores comuns.
- [ ] Verificar a privacidade dos objetos encontrados.

### 📚 Documentação

- [ ] Verificar o acesso ao Swagger UI.
- [ ] Consultar a especificação OpenAPI JSON.
- [ ] Importar o ficheiro openapi.json no Swagger Editor.
- [ ] Verificar os modelos dos DTOs.
- [ ] Consultar os parâmetros dos endpoints.
- [ ] Verificar os códigos de resposta documentados.

### 🔄 Cenário de teste de recuperação

| Passo | Ação | Resultado esperado |
|:-----:|------|--------------------|
| 1 | Utilizador A cria um objeto encontrado | Registo criado |
| 2 | Utilizador B consulta os encontrados | Objeto disponível |
| 3 | Utilizador B tenta alterar o registo de A | Operação impedida |
| 4 | Utilizador A confirma a devolução | Estado RECUPERADO |
| 5 | Utilizador B consulta novamente os encontrados | Objeto deixa de aparecer |
| 6 | Utilizador A consulta o histórico | Registo permanece recuperado |
| 7 | Administrador consulta o histórico global | Estado atualizado |

---

<a id="erros"></a>

## ⚠️ Tratamento de Erros

A aplicação implementa validações e mecanismos de tratamento de erros
para garantir a consistência dos dados e o correto funcionamento
das operações.

### 📌 Validações implementadas

- Verificação dos campos obrigatórios.
- Validação das credenciais.
- Validação das palavras-passe.
- Verificação da existência dos registos.
- Verificação das permissões da conta autenticada.
- Verificação da autoria dos registos.
- Validação da associação entre categorias e subcategorias.
- Validação dos estados dos objetos.
- Verificação da existência das entidades associadas.

### 🌐 Códigos de resposta HTTP

| Código | Estado | Descrição |
|--------|--------|-----------|
| 🟢 200 | OK | Pedido realizado com sucesso |
| 🟢 201 | Created | Recurso criado com sucesso |
| 🟢 204 | No Content | Operação realizada sem corpo de resposta |
| 🟠 400 | Bad Request | Dados inválidos ou incompletos |
| 🔴 401 | Unauthorized | Autenticação necessária ou inválida |
| 🔴 403 | Forbidden | Acesso proibido |
| 🔴 404 | Not Found | Recurso não encontrado ou indisponível |
| 🔴 409 | Conflict | Conflito com o estado atual do recurso |
| 🔴 500 | Internal Server Error | Erro interno do servidor |

### 🔧 Resolução de problemas frequentes

| Problema | Possível solução |
|----------|------------------|
| Unknown database | Criar a base de dados no MySQL |
| Access denied for user | Verificar as credenciais locais |
| Failed to configure a DataSource | Verificar as variáveis de ambiente |
| Communications link failure | Confirmar se o MySQL está em execução |
| Porta 8080 ocupada | Verificar os processos em execução |
| Erro 401 | Confirmar a autenticação e os cookies |
| Erro 403 | Verificar permissões e proteção CSRF |
| Erro 404 | Confirmar o endpoint, o ID e as permissões |
| Dependências em falta | Atualizar o projeto Maven |
| Versão Java incompatível | Configurar o JDK 21 |
| Swagger local indisponível | Confirmar o arranque da aplicação |
| Swagger sem documentação | Verificar o endpoint `/v3/api-docs` |
| Erro no Swagger Editor | Confirmar se foi copiado todo o conteúdo do ficheiro JSON |

---

<a id="seguranca"></a>

## 🔒 Segurança e Confidencialidade

De acordo com os requisitos definidos para o projeto, as credenciais
da base de dados e as configurações locais que contenham informações
confidenciais devem permanecer fora do repositório Git.

### 🛡️ Medidas de segurança

- Utilização do Spring Security.
- Proteção das palavras-passe através de BCrypt.
- Gestão de sessões HTTP.
- Utilização de cookies de sessão.
- Proteção CSRF com configuração específica para testes locais.
- Controlo de acesso baseado em perfis.
- Validação dos dados recebidos.
- Verificação da autoria dos registos.
- Utilização de variáveis de ambiente para configuração local.

### 📄 Configuração recomendada do .gitignore

```gitignore
# Maven
target/

# Eclipse
.classpath
.project
.settings/

# IntelliJ IDEA
.idea/
*.iml

# Visual Studio Code
.vscode/

# Configurações locais e confidenciais
.env
.env.local
application-local.properties
application-dev.properties
application-local.yml
application-dev.yml

# Ficheiros temporários
*.log

# Sistema operativo
.DS_Store
Thumbs.db
```

O ficheiro `application.properties` pode permanecer no repositório
quando utilizar variáveis de ambiente e não contiver credenciais
ou outras informações confidenciais.

> [!CAUTION]
> Antes de realizar um commit, verificar se existem palavras-passe,
> tokens, cookies, credenciais ou configurações confidenciais entre
> os ficheiros adicionados.

---

<a id="integracao"></a>

## 🔄 Integração com a Terceira Componente

A API REST desenvolvida nesta componente serve de base à aplicação
cliente desenvolvida em JavaFX.

```mermaid
flowchart LR
    A[Aplicação JavaFX] -->|Pedidos HTTP| B[API REST]
    B -->|Consultar e guardar| C[(MySQL)]
    C -->|Dados| B
    B -->|Respostas JSON| A
```

| Segunda Componente | Terceira Componente |
|--------------------|---------------------|
| Serviço web REST | Aplicação cliente JavaFX |
| Spring Boot | JavaFX e FXML |
| Regras de negócio | Interação com o utilizador |
| Gestão da base de dados | Apresentação dos dados |
| Autenticação no servidor | Formulário de login |
| Controlo de permissões | Menus de acordo com o perfil |
| Respostas em JSON | Tabelas e formulários |
| Endpoints HTTP | Comunicação através do HttpClient |

### 🔗 Repositórios do projeto

| Componente | Repositório |
|------------|-------------|
| 🌐 2.ª Componente | [API REST — Spring Boot](https://github.com/Afonso97-spec/LP2627_E8_C2) |
| 🖥️ 3.ª Componente | [Aplicação Cliente — JavaFX](https://github.com/Afonso97-spec/LP2627_E8_C3) |

---

<a id="organizacao"></a>

## 📋 Organização do Trabalho

A organização das tarefas da equipa é realizada através do Microsoft
Planner, permitindo acompanhar o desenvolvimento do projeto.

A organização do trabalho contempla:

- Distribuição das User Stories pelos elementos da equipa.
- Definição dos critérios de aceitação.
- Identificação dos responsáveis pelas tarefas.
- Atualização do estado das tarefas.
- Desenvolvimento das funcionalidades.
- Integração do código.
- Realização de testes.
- Preparação da coleção do Postman.
- Documentação da API através do OpenAPI.
- Preparação da apresentação e demonstração.

### 🔧 Ferramentas de colaboração

| Ferramenta | Utilização |
|------------|------------|
| 🐙 GitHub | Gestão do código-fonte |
| 🌿 Git | Controlo de versões e integração do código |
| 📋 Microsoft Planner | Gestão das User Stories e tarefas |
| 📬 Postman | Organização dos pedidos HTTP |
| 📚 Swagger | Documentação e consulta da API |
| 💻 Eclipse | Desenvolvimento e execução do projeto |

---

<a id="equipa"></a>

## 👥 Equipa de Desenvolvimento

### Equipa 8

| Nome | Número de Aluno |
|------|:---------------:|
| 👨‍💻 Afonso Pinto | 54290 |
| 👨‍💻 Arthur Carvalho | 53987 |
| 👩‍💻 Diana Santos | 53267 |
| 👨‍💻 João Lima | 53779 |
| 👨‍💻 Tomás Santos | 54379 |

---

## 🎓 Informação Académica

| Informação | Descrição |
|------------|-----------|
| 🏫 Instituição | Universidade Portucalense |
| 📚 Unidade Curricular | Laboratório de Programação |
| 📅 Ano Letivo | 2026/2027 |
| 👥 Equipa | 8 |
| 💻 Componente | 2.ª Componente |
| 🌐 Tipo de aplicação | Serviço Web REST |
| 📍 Projeto | Perdidos e Achados |

---

<div align="center">

### 📍 Perdidos e Achados

**Universidade Portucalense**

Laboratório de Programação • Equipa 8 • 2026/2027

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-REST_API-green?logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue?logo=mysql)
![OpenAPI](https://img.shields.io/badge/OpenAPI-3.1.0-brightgreen?logo=swagger)

[📚 Swagger Editor](https://editor.swagger.io/) •
[📄 Documentação OpenAPI](docs/openapi.json) •
[⬆️ Voltar ao início](#-perdidos-e-achados)

</div>
