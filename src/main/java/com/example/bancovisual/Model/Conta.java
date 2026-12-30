package com.example.bancovisual.Model;

public class Conta {

    private int id;
    private String titular;
    private String usuario;
    private String senha;
    private int idade;
    private double saldo = 0;

    public Conta() {

    }

    public Conta (int id, String titular, String usuario, String senha, int idade, double saldo) {
        this.id = id;
        this.titular = titular;
        this.usuario = usuario;
        this.senha = senha;
        this.idade = idade;
        this.saldo = saldo;
    }

    public int getId() { return id; }
    public String getTitular() { return titular; }
    public String getUsuario() { return usuario; }
    public String getSenha() { return senha; }
    public int getIdade() { return idade; }
    public double getSaldo(){
        return saldo;
    }

    public void setId(int id) { this.id = id; }
    public void setTitular(String titular) { this.titular = titular; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public void setSenha(String senha) { this.senha = senha; }
    public void setIdade(int idade) { this.idade = idade; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

}