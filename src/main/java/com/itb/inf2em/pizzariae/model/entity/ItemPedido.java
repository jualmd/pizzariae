package com.itb.inf2em.pizzariae.model.entity;

public class ItemPedido {


    private long id;
    private int quantidadeItem;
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
