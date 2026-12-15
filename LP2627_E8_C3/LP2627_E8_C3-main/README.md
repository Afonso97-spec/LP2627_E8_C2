# LP2627_E8_C3 · Cliente JavaFX

Cliente JavaFX da Equipa 8 para a API REST Perdidos e Achados da Componente 2.

## Pré-requisitos

- JDK 21
- Maven 3.9 ou superior
- API Spring Boot da Componente 2 em execução em `http://localhost:8080`
- MySQL configurado para a API

O projeto usa JavaFX 21.0.13.1, Jackson 2.17.0 e `javafx-maven-plugin` 0.0.8.

## Executar

Na pasta que contém este `pom.xml`:

```bash
mvn javafx:run
```

No Eclipse, importa a pasta como **Existing Maven Project** e executa o objetivo Maven `javafx:run`.

## Iniciar a API

Inicia o MySQL e a API da Componente 2. Na pasta `perdidosapi` do checkout C2, executa:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=dev --server.address=127.0.0.1"
```

Confirma que a API responde em `http://localhost:8080`. A configuração da base de dados fica no projeto C2; o cliente não acede diretamente ao MySQL.

## Estrutura

- `src/main/java/pt/lp/equipa8/cliente/App.java` inicia a aplicação e carrega `main.fxml`.
- `controller/` contém os controllers de cada vista e o helper `Pedido` para tarefas assíncronas.
- `service/ApiService.java` centraliza os pedidos HTTP, JSON, timeouts e erros.
- `service/UtilizadorService.java` e `service/HistoricoService.java` agrupam as operações das histórias US20 e US03.
- `dto/` contém os pedidos e respostas JSON usados pela interface.
- `src/main/resources/` contém os FXML e a folha de estilos partilhada `styles.css`.

## Funcionalidades desta contribuição

- **US20 — Criar conta:** `POST /api/utilizadores`, com nome, email e palavra-passe. O cliente valida campos obrigatórios, formato do email e mínimo local de 8 caracteres para a palavra-passe. A API da Componente 2 só exige uma palavra-passe não vazia; o mínimo é uma regra de interface.
- **US03 — Histórico:** `GET /api/registos/historico`, apresentado por data/hora mais recente primeiro, com estado em etiqueta e placeholder `No records found`.
- **US06 — Eliminar:** confirmação explícita, código de funcionário e atualização da tabela depois do `204 No Content`.

O `ViewLoader.carregar("/historico.fxml")` e `ViewLoader.carregar("/utilizadores.fxml")` devolvem um `Parent`, para o menu partilhado poder colocar cada vista no centro do seu layout.

## Verificação manual

| Caso | Passos | Resultado esperado |
|---|---|---|
| Iniciar aplicação | Iniciar a API e executar `mvn javafx:run` | Abre o cliente com a navegação lateral. |
| Criar conta | Abrir Utilizadores e enviar nome, email e palavra-passe válidos | A API devolve `201`; o ecrã mostra o código criado e limpa os campos. |
| Dados inválidos | Deixar campos vazios, introduzir email inválido ou palavra-passe curta | O cliente apresenta validação e não envia o pedido. |
| Email duplicado | Criar outra conta com um email já registado | A conta não é criada; é apresentado o erro `409`. |
| Histórico com dados | Abrir Histórico ou clicar Atualizar | Mostra ID, objeto, data, hora e estado em ordem decrescente. |
| Histórico vazio | Usar uma base sem registos | A tabela mostra `No records found` e a mensagem devolvida pela API. |
| Cancelar eliminação | Selecionar um registo, clicar Eliminar e escolher Cancelar, Esc ou fechar | Não é enviado DELETE; o registo permanece. |
| Eliminar registo | Confirmar Eliminar e indicar código de funcionário válido | A API devolve `204`; o histórico é atualizado e a linha desaparece. |
| Código inválido | Confirmar eliminação e indicar um código sem administrador correspondente | A API devolve `403`; a linha permanece e é apresentado um erro. |
| API desligada | Parar a API e atualizar/criar/eliminar | Erro claro; o ecrã permanece aberto e permite tentar de novo. |
| Aspeto | Comparar ecrãs com `Menu-Equipa8.html` | Barra lateral, cores, tipografia, tabelas, botões e pílulas mantêm a identidade visual. |

## Equipa n.º 8

Arthur Carvalho (53987), Afonso Pinto (54290), Diana Santos (53267), Tomás Santos (54379) e João Lima (53779).
