package com.logturismo.model;

import java.time.LocalDate;

public class Manutencao {
    private int id;
    private int veiculoId;
    private String tipo; // PREVENTIVA, CORRETIVA
    private String descricao;
    private LocalDate dataManutencao;
    private double custo;
    private int quilometragem;
    private String oficina;
    private String status; // AGENDADA, REALIZADA, CANCELADA

    public Manutencao() {}

    public Manutencao(int veiculoId, String tipo, String descricao) {
        this.veiculoId = veiculoId;
        this.tipo = tipo;
        this.descricao = descricao;
        this.dataManutencao = LocalDate.now();
        this.status = "AGENDADA";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getVeiculoId() { return veiculoId; }
    public void setVeiculoId(int veiculoId) { this.veiculoId = veiculoId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDate getDataManutencao() { return dataManutencao; }
    public void setDataManutencao(LocalDate dataManutencao) { this.dataManutencao = dataManutencao; }

    public double getCusto() { return custo; }
    public void setCusto(double custo) { this.custo = custo; }

    public int getQuilometragem() { return quilometragem; }
    public void setQuilometragem(int quilometragem) { this.quilometragem = quilometragem; }

    public String getOficina() { return oficina; }
    public void setOficina(String oficina) { this.oficina = oficina; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
