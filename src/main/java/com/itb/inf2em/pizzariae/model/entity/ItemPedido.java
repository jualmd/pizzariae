package com.itb.inf2em.pizzariae.model.entity;


import jakarta.persistence.*;



@Entity
@Table(name = "ItmPedido")
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private int quantidadeItem;
    @Column(columnDefinition = "Decimal(5,2)", nullable = false)
    private double valorUnitario;
    private boolean codSstatus;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getQuantidadeItem() {
        return quantidadeItem;
    }

    public void setQuantidadeItem(int quantidadeItem) {
        this.quantidadeItem = quantidadeItem;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public boolean isCodSstatus() {
        return codSstatus;
    }

    public void setCodSstatus(boolean codSstatus) {
        this.codSstatus = codSstatus;
    }
}
