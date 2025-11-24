package com.logturismo.model;

import java.time.LocalDate;

public class Reserva {
    private int id;
    private int clienteId;
    private int pacoteTuristicoId;
    private LocalDate dataReserva;
    private LocalDate dataConfirmacao;
    private int quantidadePassageiros;
    private double valorTotal;
    private double valorPago;
    private String status; // PENDENTE, CONFIRMADA, CANCELADA, REALIZADO
    private String voucher;

    public Reserva() {}

    public Reserva(int clienteId, int pacoteTuristicoId, int quantidadePassageiros) {
        this.clienteId = clienteId;
        this.pacoteTuristicoId = pacoteTuristicoId;
        this.quantidadePassageiros = quantidadePassageiros;
        this.dataReserva = LocalDate.now();
        this.status = "PENDENTE";
        this.valorPago = 0;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    public int getPacoteTuristicoId() { return pacoteTuristicoId; }
    public void setPacoteTuristicoId(int pacoteTuristicoId) { this.pacoteTuristicoId = pacoteTuristicoId; }

    public LocalDate getDataReserva() { return dataReserva; }
    public void setDataReserva(LocalDate dataReserva) { this.dataReserva = dataReserva; }

    public LocalDate getDataConfirmacao() { return dataConfirmacao; }
    public void setDataConfirmacao(LocalDate dataConfirmacao) { this.dataConfirmacao = dataConfirmacao; }

    public int getQuantidadePassageiros() { return quantidadePassageiros; }
    public void setQuantidadePassageiros(int quantidadePassageiros) { this.quantidadePassageiros = quantidadePassageiros; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }

    public double getValorPago() { return valorPago; }
    public void setValorPago(double valorPago) { this.valorPago = valorPago; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getVoucher() { return voucher; }
    public void setVoucher(String voucher) { this.voucher = voucher; }

    public double getSaldoPendente() {
        return valorTotal - valorPago;
    }

    public void gerarVoucher() {
        this.voucher = "VOUCHER-" + id + "-" + System.currentTimeMillis();
    }
}
