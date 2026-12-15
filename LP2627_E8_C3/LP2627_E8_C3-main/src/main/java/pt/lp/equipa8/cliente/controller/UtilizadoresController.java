package pt.lp.equipa8.cliente.controller;

import java.util.regex.Pattern;
import java.net.URL;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import pt.lp.equipa8.cliente.dto.CriarUtilizadorRequest;
import pt.lp.equipa8.cliente.dto.UtilizadorDTO;
import pt.lp.equipa8.cliente.service.UtilizadorService;

/** Eventos e validação da vista de criação de conta (US20). */
public class UtilizadoresController {
    private static final int COMPRIMENTO_MINIMO_PASSWORD = 8;
    private static final Pattern FORMATO_EMAIL =
            Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    @FXML private VBox painel;
    @FXML private TextField nomeField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Button criarButton;
    @FXML private Label aviso;

    private final UtilizadorService service = new UtilizadorService();

    @FXML
    private void criarConta() {
        String nome = nomeField.getText().strip();
        String email = emailField.getText().strip();
        String password = passwordField.getText();

        if (nome.isEmpty() || email.isEmpty() || password.isEmpty()) {
            aviso.setText("Preenche o nome, o email e a palavra-passe.");
            return;
        }
        if (!FORMATO_EMAIL.matcher(email).matches()) {
            aviso.setText("Introduz um endereço de email válido.");
            emailField.requestFocus();
            return;
        }
        if (password.length() < COMPRIMENTO_MINIMO_PASSWORD) {
            aviso.setText("A palavra-passe deve ter pelo menos 8 caracteres.");
            passwordField.requestFocus();
            return;
        }

        CriarUtilizadorRequest pedido = new CriarUtilizadorRequest(nome, email, password);
        Task<UtilizadorDTO> tarefa = new Task<>() {
            @Override
            protected UtilizadorDTO call() {
                return service.criarConta(pedido);
            }
        };

        criarButton.setDisable(true);
        aviso.setText("A criar a conta…");
        tarefa.setOnSucceeded(evento -> {
            criarButton.setDisable(false);
            UtilizadorDTO utilizador = tarefa.getValue();
            nomeField.clear();
            emailField.clear();
            passwordField.clear();
            aviso.setText("Conta criada com o código " + utilizador.codigo() + ".");
        });
        tarefa.setOnFailed(evento -> {
            criarButton.setDisable(false);
            aviso.setText("Não foi possível criar a conta.");
            mostrarErro(tarefa.getException().getMessage());
        });

        Thread.startVirtualThread(tarefa);
    }

    private void mostrarErro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.initOwner(painel.getScene().getWindow());
        alerta.setTitle("Erro ao criar conta");
        alerta.setHeaderText("A API não criou a conta.");
        alerta.setContentText(mensagem == null || mensagem.isBlank()
                ? "Verifica a ligação à API e tenta novamente." : mensagem);
        URL css = getClass().getResource("/styles.css");
        if (css != null) alerta.getDialogPane().getStylesheets().add(css.toExternalForm());
        alerta.showAndWait();
    }
}
