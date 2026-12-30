package com.example.bancovisual.Model;

public class Transacao {
    private final int id;
    private final String tipo;
    private final double valor;
    private final String data;

    public Transacao (int id, String tipo, double valor, String data) {
        this.id = id;
        this.tipo = tipo;
        this.valor = valor;
        this.data = data;
    }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public double getValor() { return valor; }
    public String getData() { return data; }
}
