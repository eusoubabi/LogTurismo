package com.logturismo.model;

import java.time.LocalDate;

public class PacoteTuristico {
    private int id;
    private String nome;
    private String descricao;
    private String destino;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private int diasDuracao;
    private double precoCusto; // O que a empresa pagará aos parceiros
    private double precoVenda; // O que será vendido ao cliente
    private String tipo; // LAZER, NEGOCIOS, AVENTURA, CULTURAL
    private int quantidadeDisponivelLugar;
    private int quantidadeReservada;
    private boolean ativo;

    public PacoteTuristico() {}

    public PacoteTuristico(String nome, String destino, LocalDate dataInicio, LocalDate dataFim) {
        this.nome = nome;
        this.destino = destino;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.diasDuracao = (int) java.time.temporal.ChronoUnit.DAYS.between(dataInicio, dataFim);
        this.ativo = true;
        this.quantidadeDisponivelLugar = 50;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }

    public LocalDate getDataFim() { return dataFim; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }

    public int getDiasDuracao() { return diasDuracao; }
    public void setDiasDuracao(int diasDuracao) { this.diasDuracao = diasDuracao; }

    public double getPrecoCusto() { return precoCusto; }
    public void setPrecoCusto(double precoCusto) { this.precoCusto = precoCusto; }

    public double getPrecoVenda() { return precoVenda; }
    public void setPrecoVenda(double precoVenda) { this.precoVenda = precoVenda; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getQuantidadeDisponivelLugar() { return quantidadeDisponivelLugar; }
    public void setQuantidadeDisponivelLugar(int quantidadeDisponivelLugar) { this.quantidadeDisponivelLugar = quantidadeDisponivelLugar; }

    public int getQuantidadeReservada() { return quantidadeReservada; }
    public void setQuantidadeReservada(int quantidadeReservada) { this.quantidadeReservada = quantidadeReservada; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    public int getLugaresDisponiveis() {
        return quantidadeDisponivelLugar - quantidadeReservada;
    }

    public double getMargemLucro() {
        if (precoVenda == 0) return 0;
        return ((precoVenda - precoCusto) / precoVenda) * 100;
    }

    @Override
    public String toString() {
        return nome + " - " + destino + " (R$ " + String.format("%.2f", precoVenda) + ")";
    }
}
