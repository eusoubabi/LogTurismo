package com.logturismo.model;

import java.time.LocalDate;

public class ContaPagar {
    private int id;
    private int parceiroId;
    private int pacoteTuristicoId;
    private double valorTotal;
    private double valorPago;
    private LocalDate dataVencimento;
    private LocalDate dataPagamento;
    private String status; // PENDENTE, PARCIAL, PAGO
    private String descricao;
    private String tipoServico; // HOTEL, PASSAGEM, RECEPTIVO

    public ContaPagar() {}

    public ContaPagar(int parceiroId, double valorTotal, LocalDate dataVencimento) {
        this.parceiroId = parceiroId;
        this.valorTotal = valorTotal;
        this.dataVencimento = dataVencimento;
        this.status = "PENDENTE";
        this.valorPago = 0;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getParceiroId() { return parceiroId; }
    public void setParceiroId(int parceiroId) { this.parceiroId = parceiroId; }

    public int getPacoteTuristicoId() { return pacoteTuristicoId; }
    public void setPacoteTuristicoId(int pacoteTuristicoId) { this.pacoteTuristicoId = pacoteTuristicoId; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }

    public double getValorPago() { return valorPago; }
    public void setValorPago(double valorPago) { this.valorPago = valorPago; }

    public LocalDate getDataVencimento() { return dataVencimento; }
    public void setDataVencimento(LocalDate dataVencimento) { this.dataVencimento = dataVencimento; }

    public LocalDate getDataPagamento() { return dataPagamento; }
    public void setDataPagamento(LocalDate dataPagamento) { this.dataPagamento = dataPagamento; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getTipoServico() { return tipoServico; }
    public void setTipoServico(String tipoServico) { this.tipoServico = tipoServico; }

    public double getSaldoPendente() {
        return valorTotal - valorPago;
    }

    public boolean estaVencida() {
        return LocalDate.now().isAfter(dataVencimento) && !status.equals("PAGO");
    }
}
