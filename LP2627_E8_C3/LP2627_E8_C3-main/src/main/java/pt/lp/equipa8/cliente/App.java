package pt.lp.equipa8.cliente;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Parent raiz = ViewLoader.carregar("/main.fxml");
        Scene cena = new Scene(raiz, 1280, 800);
        stage.setTitle("Perdidos e Achados · Equipa 8");
        stage.setMinWidth(980);
        stage.setMinHeight(650);
        stage.setScene(cena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
