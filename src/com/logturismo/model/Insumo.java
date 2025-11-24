package com.logturismo.model;

public class Insumo {
    private int id;
    private String nome;
    private String descricao;
    private String tipo; // PNEU, OLEO, COMBUSTIVEL, PECA, OUTRO
    private int quantidade;
    private int pontoMinimo;
    private double valorUnitario;
    private String unidade; // L, UN, KG
    private String localizacao; // Setor/local do almoxarifado
    private boolean ativo;

    public Insumo() {}

    public Insumo(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
        this.quantidade = 0;
        this.ativo = true;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public int getPontoMinimo() { return pontoMinimo; }
    public void setPontoMinimo(int pontoMinimo) { this.pontoMinimo = pontoMinimo; }

    public double getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(double valorUnitario) { this.valorUnitario = valorUnitario; }

    public String getUnidade() { return unidade; }
    public void setUnidade(String unidade) { this.unidade = unidade; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    public boolean precisaPedido() {
        return quantidade <= pontoMinimo;
    }

    @Override
    public String toString() {
        return nome + " (Estoque: " + quantidade + " " + unidade + ")";
    }
}
