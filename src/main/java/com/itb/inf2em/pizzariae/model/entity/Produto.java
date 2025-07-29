package com.itb.inf2em.pizzariae.model.entity;

public class Produto {

    private Long id;
    private String nome;
    private String descricao;
    private Double valorCompra;
    private Double valorVenda;
    private int quantiddaeEstoque;
    private boolean codStatus;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(Double valorCompra) {
        this.valorCompra = valorCompra;
    }

    public Double getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(Double valorVenda) {
        this.valorVenda = valorVenda;
    }

    public int getQuantiddaeEstoque() {
        return quantiddaeEstoque;
    }

    public void setQuantiddaeEstoque(int quantiddaeEstoque) {
        this.quantiddaeEstoque = quantiddaeEstoque;
    }

    public boolean isCodStatus() {
        return codStatus;
    }

    public void setCodStatus(boolean codStatus) {
        this.codStatus = codStatus;
    }

}
