# Rascunho de evidências de uso de IA — Equipa 8

Este rascunho não é o PDF final. Antes da submissão, a equipa deve rever cada decisão e substituir os resultados previstos pelos testes que realmente executou.

## Registo 1 — Vistas de utilizadores e histórico

**Finalidade:** gerar código novo e completar placeholders JavaFX da Componente 3.

**Tarefa, ferramenta e pedido:** OpenAI Codex (GPT-6), assistente de código integrado no ambiente local. Pedido resumido: implementar US20 (criação de conta) e US03 (consulta de histórico) no cliente JavaFX existente, seguindo o guia da Componente 3, usando o contrato da API C2 e preservando os serviços, pacotes e ecrãs já existentes.

**Sugestão da IA:** completar DTOs vazios; criar controllers, serviços e FXML próprios; usar `Task` para chamadas HTTP; mostrar o histórico devolvido por `GET /api/registos/historico`; validar o formulário de conta; criar um carregador de vistas para integração com a navegação.

**Decisão da equipa — a confirmar:** a implementação foi aplicada ao snapshot C3 fornecido. Foram reutilizados `ApiService`, `RegistoService`, `Pedido` e os ecrãs de Registos/Marcas. Rever e registar aqui o que a equipa aceita, altera ou rejeita. Ficheiros principais: `controller/HistoricoController.java`, `controller/UtilizadoresController.java`, `service/HistoricoService.java`, `service/UtilizadorService.java`, `dto/HistoricoRegistosDTO.java`, `dto/CriarUtilizadorRequest.java`, `src/main/resources/historico.fxml` e `utilizadores.fxml`.

**Verificação observada:** todos os ficheiros FXML foram analisados como XML válido. Os 31 ficheiros Java compilaram com `javac --release 21`. O objetivo Maven `compile` concluiu com sucesso usando `-Djackson.version=2.18.6` para aproveitar dependências já em cache. Com as versões finais do POM, a compilação Maven offline ficou bloqueada porque `jackson-datatype-jsr310:2.17.0` não está em cache. A execução visual e os pedidos à API ainda têm de ser testados pela equipa com Maven e a API disponíveis.

## Registo 2 — Confirmação explícita da eliminação

**Finalidade:** completar código existente para exigir confirmação antes de enviar um pedido DELETE.

**Tarefa, ferramenta e pedido:** OpenAI Codex (GPT-6). Pedido resumido: verificar a eliminação da US06 no cliente JavaFX e garantir que Cancelar, Esc, fechar o diálogo ou cancelar a introdução do código de funcionário não envia o pedido.

**Sugestão da IA:** mostrar um `Alert` do tipo `CONFIRMATION` com ações Eliminar e Cancelar; pedir o código de funcionário apenas depois da confirmação; enviar o DELETE numa tarefa de fundo; atualizar a tabela apenas após sucesso.

**Decisão da equipa — a confirmar:** foi acrescentado um passo `Alert.CONFIRMATION` ao ecrã de Registos existente e a vista do Histórico usa o mesmo fluxo com o código de funcionário exigido pela API. A equipa deve confirmar os textos e o comportamento final. Ficheiros: `controller/RegistosController.java` e `controller/HistoricoController.java`.

**Verificação prevista:** testar Cancelar, Esc e fechar no alerta de confirmação; cancelar o diálogo do código; confirmar com código inválido; confirmar com código válido e verificar `204` e remoção da linha. Registar aqui os resultados observados quando esses testes forem executados.
