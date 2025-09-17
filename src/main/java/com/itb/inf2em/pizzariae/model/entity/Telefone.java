package com.itb.inf2em.pizzariae.model.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "Telefone")
public class Telefone {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(length = 3, nullable = false)
    private String numero;
    @Column(length = 10, nullable = false)
    private boolean codStatus;
    private String ddd;


    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public boolean isCodStatus() {
        return codStatus;
    }

    public void setCodStatus(boolean codStatus) {
        this.codStatus = codStatus;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }
}
