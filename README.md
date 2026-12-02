# L2627_E8 - 2º Componente

Engenharia Informática | Laboratório de Programação - 2026/2027

## Descrição

API REST para registar e consultar objetos perdidos e encontrados. Cada registo identifica o utilizador que o criou, a categoria e a subcategoria do objeto. Também permite indicar a marca, o local e a hora da ocorrência, atualizar o estado do objeto e consultar o histórico.

## Objetivo

O objetivo do sistema é auxiliar os alunos a recuperarem os seus objetos perdidos na universidade de forma mais intuitiva e rápida.

## Funcionalidades



## Estrutura do Projeto



## Equipa Nº 8

- Arthur Carvalho (53987)
- Afonso Pinto (54290)
- Diana Santos (53267)
- Tomás Santos (54379)
- João Lima (53779)

## Distribuição de Tarefas

- Arthur Carvalho | Sub-Categorias |
- Afonso Pinto | Registos |
- Diana Santos | Categorias |
- Tomás Santos | Utilizadores |
- João Lima | Marcas |

## Tecnologias

- Java 21
- Eclipse IDE
- Git
- GitHub
- Maven
- MySQL
- Hibernate
- Jakarta
- SpringBoot
- Postman

## Instruções de Execução

### 1. Configurar a base de dados

Com o MySQL em execução, cria a base de dados de desenvolvimento:

```sql
CREATE DATABASE perdidosapi;
```

Configura a ligação em `src/main/resources/application.properties`. Este exemplo lê as credenciais das variáveis de ambiente `DB_USER` e `DB_PASSWORD`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/perdidosapi
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
```

No Eclipse, podes definir essas variáveis em **Run → Run Configurations → Environment**. Com `ddl-auto=update`, o Hibernate atualiza as tabelas ao arrancar. O utilizador MySQL precisa de permissões para criar e alterar tabelas nessa base.

### 2. Iniciar a aplicação

No Eclipse:

1. Seleciona **File → Import → Maven → Existing Maven Projects**.
2. Escolhe a pasta que contém o `pom.xml`.
3. Abre a configuração de execução de `PerdidosapiApplication`.
4. Em **Arguments → Program arguments**, coloca:

   ```text
   --spring.profiles.active=dev --server.address=127.0.0.1
   ```

5. Executa a aplicação e confirma na consola que aparece `Started PerdidosapiApplication`.

Também podes arrancar a aplicação a partir da raiz do projeto:

```sh
./mvnw spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=dev --server.address=127.0.0.1"
```

No Windows PowerShell, usa `.\mvnw.cmd` em vez de `./mvnw`.

### 3. Abrir a documentação

- [Swagger UI](http://localhost:8080/swagger-ui.html) — permite explorar os pedidos, enviar dados e consultar as respostas.
- [OpenAPI em JSON](http://localhost:8080/v3/api-docs) — apresenta a especificação gerada pela aplicação em execução.
- [Swagger Editor](https://editor.swagger.io/) — abre o ficheiro `docs/openapi.json` do projeto e cola o seu conteúdo no editor para visualizar a documentação e verificar a especificação.

Com o perfil `dev` ativo, a versão documentada disponibiliza **29 operações em seis grupos**, incluindo os pedidos de administradores.

## Funcionalidades

| Área | Caminho base | Operações |
|---|---|---|
| Utilizadores | `/api/utilizadores` | Criar, listar e consultar um utilizador pelo código. |
| Administradores | `/api/administradores` | Criar e consultar um administrador pelo código de funcionário. Disponível no perfil `dev`. |
| Categorias | `/api/categorias` | Criar, listar, procurar por ID ou nome, consultar subcategorias, editar e eliminar. |
| Subcategorias | `/api/subcategorias` | Criar numa categoria, listar por categoria, procurar por ID ou nome, editar e eliminar. |
| Marcas | `/api/marcas` | Criar, listar, consultar, editar e eliminar. O nome da marca é único e contém apenas letras. |
| Registos | `/api/registos` | Criar, listar, consultar por ID, atualizar, eliminar e consultar o histórico. |

## Criar o primeiro registo no Postman

Seleciona **Body → raw → JSON** para os pedidos `POST`. Se a base de dados estiver vazia, cria primeiro o utilizador, a categoria e a subcategoria. Todos os caminhos abaixo usam `http://localhost:8080` como endereço base.

| Passo | Pedido | Corpo JSON de exemplo | Valor a guardar |
|---|---|---|---|
| 1 | `POST /api/utilizadores` | `{"nome":"Ana Silva","email":"ana@example.com","password":"ExemploLocal123"}` | `codigo` do utilizador |
| 2 | `POST /api/categorias` | `{"nome":"Vestuário"}` | `id` da categoria |
| 3 | `POST /api/subcategorias/categoria/{categoriaId}` | `{"nome":"Casacos"}` | `id` da subcategoria |

No terceiro pedido, substitui `{categoriaId}` pelo ID devolvido no segundo. Em seguida, envia um **POST** para `http://localhost:8080/api/registos`. Substitui os IDs do exemplo pelos valores recebidos:

```json
{
  "utilizadorId": 1,
  "titulo": "Casaco azul perdido",
  "descricao": "Casaco deixado na biblioteca.",
  "categoriaId": 2,
  "subcategoriaId": 3,
  "local": "Biblioteca",
  "data": "2026-12-01",
  "hora": "14:30:00",
  "estado": "PERDIDO"
}
```

Se o pedido for válido, a API devolve `201 Created`, o registo com o ID gerado e o cabeçalho `Location`. Envia um `GET` para o endereço indicado em `Location` para consultar o registo criado.

## Regras dos registos

- **Criação:** `utilizadorId`, `titulo`, `descricao`, `categoriaId`, `subcategoriaId`, `data` e `estado` são obrigatórios. A subcategoria tem de pertencer à categoria indicada. A marca é opcional.
- **Estado:** os valores aceites são `PERDIDO` e `ENCONTRADO`.
- **Atualização:** `PUT /api/registos/{id}` exige o mesmo `utilizadorId` do registo original. Envia os campos obrigatórios e mantém no corpo os campos opcionais que pretendes conservar.
- **Histórico:** `GET /api/registos/historico` devolve os registos por data e hora decrescentes. Quando o histórico está vazio, a resposta inclui uma mensagem e uma lista vazia.
- **Eliminação:** `DELETE /api/registos/{id}?codigoFuncionario={codigo}` exige um código existente na tabela de administradores. A resposta de sucesso é `204 No Content`. Esta verificação confirma a existência do código, mas não autentica a identidade de quem envia o pedido.

## Verificar o contrato da API

Importa a [coleção de testes](docs/verificar-guia.postman_collection.json) no Postman e executa as pastas por ordem, usando uma base de desenvolvimento. A primeira pasta cria os dados de exemplo e guarda os identificadores. A segunda permite comparar as respostas com as documentadas no Swagger.

| Cenário para `POST /api/registos` | Resposta esperada |
|---|---|
| Campos válidos e identificadores existentes | `201 Created`, com o cabeçalho `Location` |
| Falta o campo `utilizadorId` | `400 Bad Request` |
| O `utilizadorId` indicado não existe | `404 Not Found` |
