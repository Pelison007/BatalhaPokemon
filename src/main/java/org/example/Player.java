package org.example;

import java.util.Scanner;

public class Player extends Jogador{

    private static int contador = 1;

    Player(Pokemon pokemon){
        super("Player " + contador, pokemon);
        contador++;
    }

    public static Pokemon selecionarPokemon(Scanner sc, Pokedex pokedex) throws PokemonInvalidoException {
        Pokemon escolhido = null;

        while (escolhido == null) {
            pokedex.exibirPokedex();
            System.out.println("==================================================");
            System.out.print("escolha seu Pokémon: ");

            if (sc.hasNextInt()) {
                int indice = sc.nextInt();
                escolhido = Pokedex.getPokemonPorIndice(indice);
            } else {
                sc.next(); // Limpa se digitarem letra
                throw new PokemonInvalidoException("ERRO... Você deve digitar um número");
            }
            if (escolhido == null) {
                throw new PokemonInvalidoException("Pokemon não encontrado, tente novamente ");
            }
        }
        return escolhido;
    }

    @Override
    public Ataque selecionarAtaque(Scanner sc) {
        Ataque escolhido = null;

        while (escolhido == null) {
            this.getPokemon().mostrarAtaques(); // Mostra a lista de ataques do pokemon dele
            System.out.println("====================================");
            System.out.print(this.getNome() + ", escolha o seu ataque: ");

            if (sc.hasNextInt()) {
                int indice = sc.nextInt();
                // O Player pergunta para o seu Pokemon: Você tem esse ataque?
                escolhido = this.getPokemon().getAtaquePorIndice(indice);
                Utilites.limparTela();
            } else {
                sc.next(); // Limpa
            }

            if (escolhido == null) {
                System.out.println("⚠️ Ataque inválido! Tente novamente.");
            }
        }
        return escolhido;
    }

    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Player.contador = contador;
    }
}
