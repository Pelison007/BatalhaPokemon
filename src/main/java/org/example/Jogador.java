package org.example;

import java.util.Scanner;

public abstract class Jogador {
    protected String nome;
    protected Pokemon pokemon;

    public Pokemon getPokemon() {
        return pokemon;
    }

    public String getNome() {
        return nome;
    }

    Jogador(String nome, Pokemon pokemon){
        this.nome = nome;
        this.pokemon = pokemon;
    }

    public abstract Ataque selecionarAtaque(Scanner sc);
}
