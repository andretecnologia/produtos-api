package com.example.demo;

public class Estoque {

    private Local local;

    public Estoque(){}

    public Estoque(Local local, Produto produto, Double quantidade) {
        this.local = local;
        this.produto = produto;
        this.quantidade = quantidade;
    }

    private Produto produto;
    private Double quantidade;


    public Double getQuantidade() {
        return quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public Local getLocal() {
        return local;
    }



}
