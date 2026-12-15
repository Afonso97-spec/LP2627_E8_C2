package pt.lp.equipa8.cliente.controller;

import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import pt.lp.equipa8.cliente.dto.HistoricoRegistosDTO;
import pt.lp.equipa8.cliente.dto.RegistoDTO;
import pt.lp.equipa8.cliente.service.HistoricoService;
import pt.lp.equipa8.cliente.service.RegistoService;

/** Consulta o histórico (US03) e permite eliminar o registo selecionado (US06). */
public class HistoricoController {
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    @FXML private VBox painel;
    @FXML private TableView<RegistoDTO> tabela;
    @FXML private TableColumn<RegistoDTO, Long> idColuna;
    @FXML private TableColumn<RegistoDTO, String> objetoColuna;
    @FXML private TableColumn<RegistoDTO, LocalDate> dataColuna;
    @FXML private TableColumn<RegistoDTO, LocalTime> horaColuna;
    @FXML private TableColumn<RegistoDTO, String> estadoColuna;
    @FXML private Button atualizarButton;
    @FXML private Button eliminarButton;
    @FXML private Label selecionadoLabel;
    @FXML private Label aviso;

    private final HistoricoService historicoService = new HistoricoService();
    private final RegistoService registoService = new RegistoService();
    private final SimpleBooleanProperty pedidoAtivo = new SimpleBooleanProperty(false);

    @FXML
    private void initialize() {
        idColuna.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().id()));
        objetoColuna.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().titulo()));
        dataColuna.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().data()));
        horaColuna.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().hora()));
        estadoColuna.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().estado().name()));
        dataColuna.setCellFactory(coluna -> new TableCell<>() {
            @Override protected void updateItem(LocalDate valor, boolean vazio) {
                super.updateItem(valor, vazio);
                setText(vazio || valor == null ? "—" : valor.format(FORMATO_DATA));
            }
        });
        horaColuna.setCellFactory(coluna -> new TableCell<>() {
            @Override protected void updateItem(LocalTime valor, boolean vazio) {
                super.updateItem(valor, vazio);
                setText(vazio || valor == null ? "—" : valor.format(FORMATO_HORA));
            }
        });
        estadoColuna.setCellFactory(coluna -> new TableCell<>() {
            private final Label etiqueta = new Label();
            @Override protected void updateItem(String valor, boolean vazio) {
                super.updateItem(valor, vazio);
                setText(null);
                if (vazio || valor == null) {
                    setGraphic(null);
                    return;
                }
                boolean perdido = "PERDIDO".equals(valor);
                etiqueta.setText(perdido ? "Perdido" : "Encontrado");
                etiqueta.getStyleClass().setAll("label", "etiqueta",
                        perdido ? "perdido" : "encontrado");
                setGraphic(etiqueta);
            }
        });
        tabela.setPlaceholder(new Label("No records found"));
        atualizarBindings();
        tabela.getSelectionModel().selectedItemProperty().addListener((obs, antigo, atual) -> {
            if (atual == null) {
                selecionadoLabel.setText("Seleciona um registo para ver os detalhes.");
            } else {
                selecionadoLabel.setText("#" + atual.id() + " · " + atual.titulo()
                        + " · " + (atual.local() == null ? "Local não indicado" : atual.local()));
            }
        });
        atualizar();
    }

    @FXML
    private void atualizar() {
        pedidoAtivo.set(true);
        aviso.setText("A carregar o histórico…");
        Task<HistoricoRegistosDTO> tarefa = new Task<>() {
            @Override protected HistoricoRegistosDTO call() {
                return historicoService.consultar();
            }
        };
        tarefa.setOnSucceeded(evento -> {
            pedidoAtivo.set(false);
            HistoricoRegistosDTO resposta = tarefa.getValue();
            tabela.setItems(FXCollections.observableArrayList(resposta.registos()));
            aviso.setText(resposta.registos().isEmpty()
                    ? resposta.mensagem() : resposta.registos().size() + " registos.");
        });
        tarefa.setOnFailed(evento -> {
            pedidoAtivo.set(false);
            aviso.setText("Não foi possível carregar o histórico.");
            mostrarErro("Erro ao consultar o histórico", tarefa.getException());
        });
        Thread.startVirtualThread(tarefa);
    }

    @FXML
    private void eliminar() {
        RegistoDTO selecionado = tabela.getSelectionModel().getSelectedItem();
        if (selecionado == null) return;

        ButtonType apagar = new ButtonType("Eliminar", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION,
                "Esta operação não pode ser desfeita.", apagar, cancelar);
        confirmacao.initOwner(painel.getScene().getWindow());
        confirmacao.setTitle("Confirmar eliminação");
        confirmacao.setHeaderText("Eliminar o registo #" + selecionado.id()
                + " — " + selecionado.titulo() + "?");
        aplicarEstilo(confirmacao);
        if (confirmacao.showAndWait().orElse(cancelar) != apagar) return;

        TextInputDialog codigoDialogo = new TextInputDialog();
        codigoDialogo.initOwner(painel.getScene().getWindow());
        codigoDialogo.setTitle("Código de funcionário");
        codigoDialogo.setHeaderText("Confirma a autorização de funcionário");
        codigoDialogo.setContentText("Código de funcionário:");
        aplicarEstilo(codigoDialogo);
        var codigoTexto = codigoDialogo.showAndWait();
        if (codigoTexto.isEmpty()) return;

        final long codigo;
        try {
            codigo = Pedido.codigo(codigoTexto.get(), "O código de funcionário");
        } catch (IllegalArgumentException e) {
            aviso.setText(e.getMessage());
            return;
        }

        pedidoAtivo.set(true);
        aviso.setText("A eliminar o registo…");
        long id = selecionado.id();
        Task<Void> tarefa = new Task<>() {
            @Override protected Void call() {
                registoService.eliminarRegisto(id, codigo);
                return null;
            }
        };
        tarefa.setOnSucceeded(evento -> {
            pedidoAtivo.set(false);
            aviso.setText("Registo #" + id + " eliminado.");
            atualizar();
        });
        tarefa.setOnFailed(evento -> {
            pedidoAtivo.set(false);
            aviso.setText("Não foi possível eliminar o registo.");
            mostrarErro("Erro ao eliminar registo", tarefa.getException());
        });
        Thread.startVirtualThread(tarefa);
    }

    private void mostrarErro(String titulo, Throwable erro) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.initOwner(painel.getScene().getWindow());
        alerta.setTitle(titulo);
        alerta.setHeaderText("A operação não foi concluída.");
        alerta.setContentText(erro == null || erro.getMessage() == null
                ? "Verifica a ligação à API e tenta novamente." : erro.getMessage());
        aplicarEstilo(alerta);
        alerta.showAndWait();
    }

    private void aplicarEstilo(javafx.scene.control.Dialog<?> dialogo) {
        URL css = getClass().getResource("/styles.css");
        if (css != null) dialogo.getDialogPane().getStylesheets().add(css.toExternalForm());
    }

    private void atualizarBindings() {
        atualizarButton.disableProperty().bind(pedidoAtivo);
        eliminarButton.disableProperty().bind(
                tabela.getSelectionModel().selectedItemProperty().isNull().or(pedidoAtivo));
    }
}
