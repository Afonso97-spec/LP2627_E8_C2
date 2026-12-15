package pt.lp.equipa8.cliente.controller;

import java.io.IOException;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import pt.lp.equipa8.cliente.ViewLoader;

/** Navegação de exemplo que pode ser integrada no menu partilhado da equipa. */
public class MainController {
    @FXML private StackPane conteudo;
    @FXML private Button botaoRegistos;
    @FXML private Button botaoHistorico;
    @FXML private Button botaoUtilizadores;
    @FXML private Button botaoMarcas;

    @FXML
    private void initialize() {
        abrir("/registos.fxml", botaoRegistos);
    }

    @FXML private void abrirRegistos() { abrir("/registos.fxml", botaoRegistos); }
    @FXML private void abrirHistorico() { abrir("/historico.fxml", botaoHistorico); }
    @FXML private void abrirUtilizadores() { abrir("/utilizadores.fxml", botaoUtilizadores); }
    @FXML private void abrirMarcas() { abrir("/marcas.fxml", botaoMarcas); }

    private void abrir(String recurso, Button selecionado) {
        try {
            Parent vista = ViewLoader.carregar(recurso);
            conteudo.getChildren().setAll(vista);
            for (Button botao : List.of(botaoRegistos, botaoHistorico,
                    botaoUtilizadores, botaoMarcas)) {
                botao.getStyleClass().remove("nav-active");
            }
            selecionado.getStyleClass().add("nav-active");
        } catch (IOException e) {
            conteudo.getChildren().setAll(new Label(
                    "Não foi possível abrir o ecrã: " + e.getMessage()));
        }
    }
}
