package org.example;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class JogadorIA extends Jogador{

    private static Random random = new Random();

    JogadorIA(Pokemon pokemon){
        super("PlayerIA ", pokemon);
    }

    public static Pokemon escolherPokemonIA(Pokedex pokedex) {

        int indice = random.nextInt(pokedex.tamanho()) + 1;

        Pokemon escolhido = Pokedex.getPokemonPorIndice(indice);

        System.out.println("[IA escolheu]: " + escolhido.getNome());

        return escolhido;
    }

    @Override
    public Ataque selecionarAtaque(Scanner sc){

        List<Ataque> ataques = getPokemon().getAtaques();

        int indiceAleatorio = random.nextInt(ataques.size());

        Ataque ataque = ataques.get(indiceAleatorio);

        System.out.println("[IA escolheu]: " + ataque.getNome());

        return ataque;
    }
}
