package com.logturismo.model;

import java.time.LocalDate;

public class Veiculo {
    private int id;
    private String placa;
    private String modelo;
    private String marca;
    private int ano;
    private double capacidadePeso; // em kg
    private double capacidadeVolume; // em m³
    private String tipoVeiculo; // CARRO, CAMINHAO, MOTO
    private double custoAquisicao;
    private LocalDate dataAquisicao;
    private double custoAluguel; // por dia, se for alugado
    private String status; // ATIVO, INATIVO, MANUTENCAO
    private double quilometragem;
    private LocalDate dataProximaManutencao;

    public Veiculo() {}

    public Veiculo(String placa, String modelo, String marca, int ano) {
        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.status = "ATIVO";
        this.quilometragem = 0;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public double getCapacidadePeso() { return capacidadePeso; }
    public void setCapacidadePeso(double capacidadePeso) { this.capacidadePeso = capacidadePeso; }

    public double getCapacidadeVolume() { return capacidadeVolume; }
    public void setCapacidadeVolume(double capacidadeVolume) { this.capacidadeVolume = capacidadeVolume; }

    public String getTipoVeiculo() { return tipoVeiculo; }
    public void setTipoVeiculo(String tipoVeiculo) { this.tipoVeiculo = tipoVeiculo; }

    public double getCustoAquisicao() { return custoAquisicao; }
    public void setCustoAquisicao(double custoAquisicao) { this.custoAquisicao = custoAquisicao; }

    public LocalDate getDataAquisicao() { return dataAquisicao; }
    public void setDataAquisicao(LocalDate dataAquisicao) { this.dataAquisicao = dataAquisicao; }

    public double getCustoAluguel() { return custoAluguel; }
    public void setCustoAluguel(double custoAluguel) { this.custoAluguel = custoAluguel; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getQuilometragem() { return quilometragem; }
    public void setQuilometragem(double quilometragem) { this.quilometragem = quilometragem; }

    public LocalDate getDataProximaManutencao() { return dataProximaManutencao; }
    public void setDataProximaManutencao(LocalDate dataProximaManutencao) { this.dataProximaManutencao = dataProximaManutencao; }

    @Override
    public String toString() {
        return placa + " - " + marca + " " + modelo + " (" + ano + ")";
    }
}
