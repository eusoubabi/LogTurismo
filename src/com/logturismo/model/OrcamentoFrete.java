package com.logturismo.model;

import java.time.LocalDate;

public class OrcamentoFrete {
    private int id;
    private int clienteId;
    private String origem;
    private String destino;
    private double peso; // em kg
    private double comprimento; // em cm
    private double largura; // em cm
    private double altura; // em cm
    private String urgencia; // NORMAL, URGENTE, EXPRESS
    private double valor;
    private int diasPrazo;
    private LocalDate dataSolicitacao;
    private String status; // PENDENTE, ACEITO, RECUSADO
    private LocalDate dataExpiracao;

    public OrcamentoFrete() {}

    public OrcamentoFrete(int clienteId, String origem, String destino) {
        this.clienteId = clienteId;
        this.origem = origem;
        this.destino = destino;
        this.status = "PENDENTE";
        this.dataSolicitacao = LocalDate.now();
        this.dataExpiracao = LocalDate.now().plusDays(7);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getComprimento() { return comprimento; }
    public void setComprimento(double comprimento) { this.comprimento = comprimento; }

    public double getLargura() { return largura; }
    public void setLargura(double largura) { this.largura = largura; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public String getUrgencia() { return urgencia; }
    public void setUrgencia(String urgencia) { this.urgencia = urgencia; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public int getDiasPrazo() { return diasPrazo; }
    public void setDiasPrazo(int diasPrazo) { this.diasPrazo = diasPrazo; }

    public LocalDate getDataSolicitacao() { return dataSolicitacao; }
    public void setDataSolicitacao(LocalDate dataSolicitacao) { this.dataSolicitacao = dataSolicitacao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getDataExpiracao() { return dataExpiracao; }
    public void setDataExpiracao(LocalDate dataExpiracao) { this.dataExpiracao = dataExpiracao; }
}
