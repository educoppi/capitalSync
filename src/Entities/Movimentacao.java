package Entities;

import java.time.LocalDateTime;

public class Movimentacao {

    private double valor;
    private String categoria;
    private LocalDateTime dataHora;

    public Movimentacao(double valor, String categoria) {
        this.valor = valor;
        this.categoria = categoria;
        this.dataHora = LocalDateTime.now();
    }
    
    public Movimentacao(double valor, String categoria, LocalDateTime dataHora) {
        this.valor = valor;
        this.categoria = categoria;
        this.dataHora = dataHora;
    }

    public double getValor() {
        return valor;
    }

    public String getCategoria() {
        return categoria;
    }
    
    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}