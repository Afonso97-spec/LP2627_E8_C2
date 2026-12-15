package pt.lp.equipa8.cliente;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

/** Carrega vistas FXML para a aplicação ou para o menu da equipa. */
public final class ViewLoader {
    private ViewLoader() { }

    public static Parent carregar(String recurso) throws IOException {
        String caminho = recurso.startsWith("/") ? recurso : "/" + recurso;
        URL url = App.class.getResource(caminho);
        if (url == null) {
            throw new IOException("Vista não encontrada: " + caminho);
        }
        return new FXMLLoader(url).load();
    }
}
