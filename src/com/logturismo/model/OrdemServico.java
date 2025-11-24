package com.logturismo.model;

import java.time.LocalDate;

public class OrdemServico {
    private int id;
    private int clienteId;
    private int orcamentoFreteId;
    private int veiculoId;
    private int motoristaId;
    private String origem;
    private String destino;
    private LocalDate dataSolicitacao;
    private LocalDate dataEntregaPrevista;
    private LocalDate dataEntregaReal;
    private String status; // PENDENTE, CONFIRMADA, EM_TRANSITO, ENTREGUE, CANCELADA
    private double valorfrete;
    private double pesoTotal;
    private int itensQuantidade;

    public OrdemServico() {}

    public OrdemServico(int clienteId, int orcamentoFreteId, String origem, String destino) {
        this.clienteId = clienteId;
        this.orcamentoFreteId = orcamentoFreteId;
        this.origem = origem;
        this.destino = destino;
        this.dataSolicitacao = LocalDate.now();
        this.status = "PENDENTE";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    public int getOrcamentoFreteId() { return orcamentoFreteId; }
    public void setOrcamentoFreteId(int orcamentoFreteId) { this.orcamentoFreteId = orcamentoFreteId; }

    public int getVeiculoId() { return veiculoId; }
    public void setVeiculoId(int veiculoId) { this.veiculoId = veiculoId; }

    public int getMotoristaId() { return motoristaId; }
    public void setMotoristaId(int motoristaId) { this.motoristaId = motoristaId; }

    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public LocalDate getDataSolicitacao() { return dataSolicitacao; }
    public void setDataSolicitacao(LocalDate dataSolicitacao) { this.dataSolicitacao = dataSolicitacao; }

    public LocalDate getDataEntregaPrevista() { return dataEntregaPrevista; }
    public void setDataEntregaPrevista(LocalDate dataEntregaPrevista) { this.dataEntregaPrevista = dataEntregaPrevista; }

    public LocalDate getDataEntregaReal() { return dataEntregaReal; }
    public void setDataEntregaReal(LocalDate dataEntregaReal) { this.dataEntregaReal = dataEntregaReal; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getValorfrete() { return valorfrete; }
    public void setValorfrete(double valorfrete) { this.valorfrete = valorfrete; }

    public double getPesoTotal() { return pesoTotal; }
    public void setPesoTotal(double pesoTotal) { this.pesoTotal = pesoTotal; }

    public int getItensQuantidade() { return itensQuantidade; }
    public void setItensQuantidade(int itensQuantidade) { this.itensQuantidade = itensQuantidade; }

    public boolean estaNoTempo() {
        if (dataEntregaReal == null) return true;
        return !dataEntregaReal.isAfter(dataEntregaPrevista);
    }
}
