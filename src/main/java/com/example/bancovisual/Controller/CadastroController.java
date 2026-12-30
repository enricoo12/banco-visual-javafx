package com.example.bancovisual.Controller;

import com.example.bancovisual.Dao.BancoDao;
import com.example.bancovisual.HelloApplication;
import com.example.bancovisual.Util.AlertaUtil;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class CadastroController {

    @FXML private TextField campoTitularCriar;
    @FXML private TextField campoLoginCriar;
    @FXML private PasswordField campoSenhaCriar;
    @FXML private TextField campoIdadeCriar;

    BancoDao dao = new BancoDao();

    @FXML
    public void botaoCriarContaClicado() {

        String titularDigitado = campoTitularCriar.getText().trim();
        String loginDigitado = campoLoginCriar.getText();
        String senhaDigitada = campoSenhaCriar.getText();
        String idadeDigitada = campoIdadeCriar.getText().trim();

        int idadeValida;

        if (titularDigitado.isBlank() || loginDigitado.isBlank() || senhaDigitada.isBlank() || idadeDigitada.isBlank()) {
            AlertaUtil.mostrarAlerta(Alert.AlertType.WARNING, "Erro", "Os campos devem estar preenchidos corretamente!");
            return;
        }

        try {
            idadeValida = Integer.parseInt(idadeDigitada);
        } catch (NumberFormatException erro) {
            AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Digite apenas números no campo idade!");
            return;
        }

        if (idadeValida < 18) {
            AlertaUtil.mostrarAlerta(Alert.AlertType.WARNING, "Atenção", "Você precisa ser maior de idade para realizar criação de contas!");
            return;
        }

        String email = loginDigitado.trim();
        String regexEmail = "^[A-Za-z0-9+_.-]+@([A-Za-z0-9-]+\\.)+[A-Za-z]{2,}$";
        if (!email.matches(regexEmail) || email.length() > 50) {
            AlertaUtil.mostrarAlerta(Alert.AlertType.WARNING, "Erro", "Digite um e-mail válido! (ex.: nome@email.com, máximo de 50 caracteres)!");
            return;
        }

        String resultado = dao.cadastrarUsuario(titularDigitado, email, senhaDigitada, idadeValida);

        if (resultado.equals("OK")) {
            AlertaUtil.mostrarAlerta(Alert.AlertType.INFORMATION, "Conta Criada!", "Sua conta foi criada, já é possível realizar o login!");
            botaoVoltarLoginClicado();
        } else if (resultado.equals("DUPLICADO")) {
            AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "E-mail já cadastrado!", "Já existe uma conta utilizando este e-mail. Tente fazer login ou use outro!");
        } else {
            AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Erro no cadastro", "Tente Novamente!");
        }
    }

    @FXML
    public void botaoVoltarLoginClicado() {
        try {
            FXMLLoader carregador = new FXMLLoader(getClass().getResource("/com/example/bancovisual/hello-view.fxml"));
            Scene cenaLogin = new Scene(carregador.load(), HelloApplication.LARGURA_TELA, HelloApplication.ALTURA_TELA);

            Stage janelaAtual = (Stage) campoTitularCriar.getScene().getWindow();
            janelaAtual.setScene(cenaLogin);
            janelaAtual.setTitle("BANCO VISUAL - Login");

        } catch (Exception erro) {
            erro.printStackTrace();
            AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao voltar para tela de login!");
        }
    }
}
