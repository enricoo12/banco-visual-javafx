package com.example.bancovisual.Controller;

import com.example.bancovisual.Dao.BancoDao;
import com.example.bancovisual.HelloApplication;
import com.example.bancovisual.Model.Conta;
import com.example.bancovisual.Model.Transacao;
import com.example.bancovisual.Util.AlertaUtil;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import java.util.List;

public class DashboardController {

    @FXML private Label labelBemVindo;
    @FXML private Label labelSaldo;
    private Conta contaLogada;
    @FXML private TextField campoValor;

    @FXML private TableView<Transacao> tabelaExtrato;
    @FXML private TableColumn<Transacao, String> colData;
    @FXML private TableColumn<Transacao, String> colTipo;
    @FXML private TableColumn<Transacao, Double> colValor;

    BancoDao dao = new BancoDao();

    public void iniciarSessao(Conta conta) {
        this.contaLogada = conta;
        labelBemVindo.setText("Bem Vindo, " + conta.getTitular() + "!");
        labelSaldo.setText(String.format("Saldo Atual: R$ %.2f", conta.getSaldo()));

        atualizarTabelaExtrato();
    }

    @FXML
    public void botaoSacarClicado() {
        try {
            double valorDigitado = Double.parseDouble(campoValor.getText().replace(",", "."));

            if (valorDigitado > 0) {
                double saldoAtual = dao.buscarSaldo(contaLogada.getUsuario());

                if (saldoAtual >= valorDigitado) {
                    double novoSaldo = saldoAtual - valorDigitado;

                    if (dao.realizarTransacao(contaLogada.getUsuario(), novoSaldo, "SAQUE", valorDigitado, "OPERAÇÃO REALIZADA")) {
                        contaLogada.setSaldo(novoSaldo);
                        labelSaldo.setText(String.format("Saldo Atual: R$ %.2f", novoSaldo));
                        campoValor.clear();
                        atualizarTabelaExtrato();
                        AlertaUtil.mostrarAlerta(Alert.AlertType.INFORMATION, "Saque", "Saque de R$" + valorDigitado +" realizado com sucesso!");
                    }
                } else {
                    AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Transação Negada!", "Saldo insuficiente para saque!");
                }
            } else {
                AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Transação Negada", "Não é possível sacar valores negativos ou nulos!");
            }
        } catch (Exception erro) {
            AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Digite apenas valores númericos na área de transferências!");
        }
    }


    @FXML
    public void botaoDepositarClicado() {
        try {
            double valorDigitado = Double.parseDouble(campoValor.getText().replace(",", "."));

            if (valorDigitado > 0) {
                double saldoAtual = dao.buscarSaldo(contaLogada.getUsuario());
                double novoSaldo = saldoAtual + valorDigitado;

                if (dao.realizarTransacao(contaLogada.getUsuario(), novoSaldo, "DEPOSITO", valorDigitado, "OPERAÇÃO REALIZADA")) {
                    contaLogada.setSaldo(novoSaldo);
                    labelSaldo.setText(String.format("Saldo Atual: R$ %.2f", novoSaldo));
                    campoValor.clear();
                    atualizarTabelaExtrato();
                    AlertaUtil.mostrarAlerta(Alert.AlertType.INFORMATION, "Depósito", "Depósito de R$" + valorDigitado + " realizado com sucesso!");
                }
            } else {
                AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Transação Negada!", "Não é possível depositar valores negativos ou nulos!");
            }

        } catch (Exception erro) {
            AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Digite apenas valores númericos na área de transferências!");
        }
    }

    @FXML
    public void botaoSairClicado() {
        try {
            FXMLLoader carregador = new FXMLLoader(getClass().getResource("/com/example/bancovisual/hello-view.fxml"));
            Scene cenaLogin = new Scene(carregador.load(), HelloApplication.LARGURA_TELA, HelloApplication.ALTURA_TELA);

            Stage janelaAtual = (Stage) labelSaldo.getScene().getWindow();
            janelaAtual.setScene(cenaLogin);
            janelaAtual.setTitle("BANCO VISUAL - Login");

        } catch (Exception erro) {
            System.out.println("Erro ao sair: " + erro.getMessage());
        }
    }

    @FXML
    public void botaoExcluirClicado() {
        Alert alertaConfirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        alertaConfirmacao.setTitle("Excluir Conta");
        alertaConfirmacao.setHeaderText("Certeza que deseja excluir a conta?");
        alertaConfirmacao.setContentText("Esta ação não poderá ser desfeita.");

        java.util.Optional<javafx.scene.control.ButtonType> resultado = alertaConfirmacao.showAndWait();
        if (resultado.isPresent() && resultado.get() == javafx.scene.control.ButtonType.OK) {
            boolean deletarConta = dao.excluirConta(contaLogada.getId());

            if (deletarConta) {
                AlertaUtil.mostrarAlerta(Alert.AlertType.INFORMATION, "Conta Excluída!", "Sua conta foi excluída com sucesso!");
                try {
                    FXMLLoader carregador = new FXMLLoader(getClass().getResource("/com/example/bancovisual/hello-view.fxml"));
                    Scene cenaLogin = new Scene(carregador.load(), HelloApplication.LARGURA_TELA, HelloApplication.ALTURA_TELA);

                    Stage janelaAtual = (Stage) labelSaldo.getScene().getWindow();
                    janelaAtual.setScene(cenaLogin);
                    janelaAtual.setTitle("BANCO VISUAL - Login");

                } catch (Exception erro) {
                    System.out.println("Erro ao sair: " + erro.getMessage());
                }
            } else {
                AlertaUtil.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível excluir o perfil! Tente novamente.");
            }
        }
    }

    @FXML
    public void initialize() {
        colData.setCellValueFactory(new PropertyValueFactory<>("data"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("valor"));
    }

    public void atualizarTabelaExtrato() {
        List<Transacao> historico = dao.obterHistorico(contaLogada.getUsuario());
        tabelaExtrato.setItems(FXCollections.observableArrayList(historico));
    }
}