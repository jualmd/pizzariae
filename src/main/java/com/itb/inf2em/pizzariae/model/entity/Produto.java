package com.itb.inf2em.pizzariae.model.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "Produto") // o uso é facultativo quando o nome da classe é igual ao nome da tabela
public class Produto {
    @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-incremento, ou seja, sequecial de 1 em 1
    private Long id;
    @Column(length =  45, nullable = false) // nullable: false (NOT NULL) true (NULL)
    private String nome;
    @Column(length =  45, nullable = true)
    private String tipo;
    @Column(length =  255, nullable = true)
    private String descricao;
    @Column(columnDefinition = "DECIMAL(5,2)", nullable = true) //DECIMAL(5,2) Ex: valor até R$ 99.999,99
    private Double valorCompra;
    @Column(columnDefinition = "DECIMAL(5,2)", nullable = true)
    private Double valorVenda;
    @Column( nullable = true)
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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
