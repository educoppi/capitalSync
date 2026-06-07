package Entities;

import java.util.List;
import java.util.ArrayList;

public class Pessoa {

    private String nome;
    private double salario;
    private String tipoGestao;

    private double necessidades;
    private double desejos;
    private double investimentos;
    
    private List<Movimentacao> historico = new ArrayList<>();

    public Pessoa(String nome, double salario, String tipoGestao) {
        this.nome = nome;
        this.salario = salario;
        this.tipoGestao = tipoGestao;

        calcularDistribuicao();
    }

    public Pessoa() {
    }

    private void calcularDistribuicao() {

        switch (tipoGestao) {

            case "50/30/20":
                necessidades = salario * 0.50;
                desejos = salario * 0.30;
                investimentos = salario * 0.20;
                break;

            case "70/30":
                necessidades = salario * 0.70;
                desejos = 0;
                investimentos = salario * 0.30;
                break;

            case "60/40":
                necessidades = salario * 0.60;
                desejos = 0;
                investimentos = salario * 0.40;
                break;
        }
    }  
    
    
    public List<Movimentacao> getHistorico() {
        return historico;
    }

    public void adicionarMovimentacao(Movimentacao movimentacao) {
        historico.add(movimentacao);
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public String getTipoGestao() {
        return tipoGestao;
    }

    public double getNecessidades() {
        return necessidades;
    }

    public double getDesejos() {
        return desejos;
    }

    public double getInvestimentos() {
        return investimentos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSalario(double salario) {
        this.salario = salario;
        calcularDistribuicao();
    }

    public void setTipoGestao(String tipoGestao) {
        this.tipoGestao = tipoGestao;
        calcularDistribuicao();
    }

    public void setNecessidades(double necessidades) {
        this.necessidades = necessidades;
    }

    public void setDesejos(double desejos) {
        this.desejos = desejos;
    }

    public void setInvestimentos(double investimentos) {
        this.investimentos = investimentos;
    }
}