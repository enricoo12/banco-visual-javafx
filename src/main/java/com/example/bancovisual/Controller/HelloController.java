package com.example.bancovisual.Controller;

import com.example.bancovisual.Dao.BancoDao;
import com.example.bancovisual.HelloApplication;
import com.example.bancovisual.Model.Conta;
import com.example.bancovisual.Util.AlertaUtil;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class HelloController {
    @FXML private TextField campoUsuario;
    @FXML private PasswordField campoSenha;
    BancoDao dao = new BancoDao();

    @FXML
    public void botaoEntrarClicado() {
            String usuarioDigitado = campoUsuario.getText();
            String senhaDigitada = campoSenha.getText();

            Conta contaAprovada = dao.loginUsuario(usuarioDigitado, senhaDigitada);

            if (contaAprovada != null) {
                AlertaUtil.mostrarAlerta(Alert.AlertType.INFORMATION, "Login", "Login realizado com sucesso!");

                try {
                    FXMLLoader carregador = new FXMLLoader(getClass().getResource("/com/example/bancovisual/dashboard-view.fxml"));
                    Parent novaTela = carregador.load();

                    DashboardController gerenteDashboard = carregador.getController();
                    gerenteDashboard.iniciarSessao(contaAprovada);

                    Stage janelaAtual = (Stage) campoUsuario.getScene().getWindow();
                    Scene novaCena = new Scene(novaTela, HelloApplication.LARGURA_TELA, HelloApplication.ALTURA_TELA);
                    janelaAtual.setScene(novaCena);
                    janelaAtual.setTitle("Seu Banco - Dashboard");



                } catch (Exception erro) {
                    erro.printStackTrace();
                    System.out.println("Erro ao carregar tela do dashboard: " + erro.getMessage());
                }

            } else {
                AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Conta não encontrada!");
            }
        }

        @FXML
        public void botaoLoginCriarContaClicado() {
                try {
                    FXMLLoader carregador = new FXMLLoader(getClass().getResource("/com/example/bancovisual/create-account-view.fxml"));
                    Scene cenaLogin = new Scene(carregador.load(), HelloApplication.LARGURA_TELA, HelloApplication.ALTURA_TELA);

                    Stage janelaAtual = (Stage) campoUsuario.getScene().getWindow();
                    janelaAtual.setScene(cenaLogin);
                    janelaAtual.setTitle("BANCO VISUAL - Cadastro");

                } catch (Exception erro) {
                    erro.printStackTrace();
                    AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao ir pra tela de criação de conta!");
                }
            }

        }