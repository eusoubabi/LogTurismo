package com.logturismo.model;

public class Parceiro {
    private int id;
    private String nome;
    private String tipo; // HOTEL, AEREA, RECEPTIVO, OUTRO
    private String telefone;
    private String email;
    private String contato;
    private String cnpj;
    private String endereco;
    private String cidade;
    private double comissao; // em percentual
    private String status; // ATIVO, INATIVO
    private String condicoesPagamento;

    public Parceiro() {}

    public Parceiro(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
        this.status = "ATIVO";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContato() { return contato; }
    public void setContato(String contato) { this.contato = contato; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public double getComissao() { return comissao; }
    public void setComissao(double comissao) { this.comissao = comissao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCondicoesPagamento() { return condicoesPagamento; }
    public void setCondicoesPagamento(String condicoesPagamento) { this.condicoesPagamento = condicoesPagamento; }

    @Override
    public String toString() {
        return nome + " (" + tipo + ")";
    }
}
