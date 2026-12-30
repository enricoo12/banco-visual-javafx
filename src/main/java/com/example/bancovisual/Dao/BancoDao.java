package com.example.bancovisual.Dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.example.bancovisual.Model.Conta;
import com.example.bancovisual.Model.Transacao;

public class BancoDao {

    public String cadastrarUsuario(String titular, String usuario, String senha, int idade) {
        String sql = "INSERT INTO contas (titular, usuario, senha, idade) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titular);
            stmt.setString(2, usuario);
            stmt.setString(3, senha);
            stmt.setInt(4, idade);

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
               System.out.println("Informacoes gravadas com sucesso!");
               return "OK";
            } else {
                System.out.println("Erro ao gravar informacoes no banco!");
                return "ERRO";
            }
        } catch (SQLException erro) {
            if (erro.getErrorCode() == 1062) {
                System.out.println("E-mail já cadastrado: " + usuario);
                return "DUPLICADO";
            }
            System.out.println("Erro ao inserir informações no banco de dados! " + erro.getMessage());
            return "ERRO";
        }
    }

    public Conta loginUsuario(String usuario, String senha) {
        String sql = "SELECT * FROM contas WHERE usuario = ? AND senha = ?";
        Conta conta = null;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    conta = new Conta();
                    conta.setId(rs.getInt("id"));
                    conta.setTitular(rs.getString("titular"));
                    conta.setSaldo(rs.getDouble("saldo"));
                    conta.setIdade(rs.getInt("idade"));
                    conta.setUsuario(rs.getString("usuario"));
                    conta.setSenha(rs.getString("senha"));
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao realizar login do usuário! " + erro.getMessage());
        }
    return conta;
    }

    public double buscarSaldo(String usuario) {
        double saldoEncontrado = 0.0;

        String sql = "SELECT saldo FROM contas WHERE usuario = ?";
        try (Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    saldoEncontrado = rs.getDouble("saldo");
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao buscar saldo: " + erro.getMessage());
        }
    return saldoEncontrado;
    }

    public boolean realizarTransacao(String usuario, double novoSaldo, String tipo, double valor, String descricao) {
        String sqlSaldo = "UPDATE contas SET saldo = ? WHERE usuario = ?";
        String sqlExtrato = "INSERT INTO extratos (usuario_dono, tipo, valor, descricao) VALUES (?, ?, ?, ?)";

        Connection conn = null;
        try {
            conn = Conexao.conectar();
            conn.setAutoCommit(false);

            try (PreparedStatement stmtSaldo = conn.prepareStatement(sqlSaldo)) {
                stmtSaldo.setDouble(1, novoSaldo);
                stmtSaldo.setString(2, usuario);
                stmtSaldo.executeUpdate();
            }

            try (PreparedStatement stmtExtrato = conn.prepareStatement(sqlExtrato)) {
                stmtExtrato.setString(1, usuario);
                stmtExtrato.setString(2, tipo);
                stmtExtrato.setDouble(3, valor);
                stmtExtrato.setString(4, descricao);
                stmtExtrato.executeUpdate();
            }

            conn.commit();
            return true;

        } catch (SQLException erro) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            erro.printStackTrace();
            return false;

        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException erro) {
                    erro.printStackTrace();
                }
            }
        }

    }

    public List<Transacao> obterHistorico(String usuario) {
        List<Transacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM extratos WHERE usuario_dono = ? ORDER BY data_hora DESC";

        try (Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario);

            try (ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                    Transacao t = new Transacao(
                            rs.getInt("id"),
                            rs.getString("tipo"),
                            rs.getDouble("valor"),
                            rs.getString("data_hora"));
                    lista.add(t);
                }
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao consultar extrato: " + erro.getMessage());
        }
        return lista;
    }

    public boolean excluirConta(int id) {
        String sql = "DELETE FROM contas WHERE id = ?";

        try (Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Informacoes deletadas com sucesso!");
                return true;
            } else {
                System.out.println("Erro ao deletar informacoes!");
                return false;
            }
        } catch (SQLException erro) {
            System.out.println("Erro ao deletar dados do banco de dados! " + erro.getMessage());
        }
        return false;
    }
}
