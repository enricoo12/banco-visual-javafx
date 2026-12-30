package com.example.bancovisual;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    public static final double LARGURA_TELA = 650;
    public static final double ALTURA_TELA = 400;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), LARGURA_TELA, ALTURA_TELA);
        stage.setTitle("Meu Projeto Banco Teste!");
        stage.setScene(scene);
        stage.show();
    }
}
