package org.example;

public class Ataque {
    private String nome;
    private int dano;
    protected Tipo tipo;

    public Ataque(String nome, int dano, Tipo tipo){
        this.nome = nome;
        this.dano = dano;
        this.tipo = tipo;
    }

    public int getDano(){
        return this.dano;
    }

    public String getNome(){
        return this.nome;
    }

    public Tipo getTipo() {
        return tipo;
    }
}
