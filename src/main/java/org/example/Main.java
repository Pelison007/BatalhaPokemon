package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pokedex pokedex = new Pokedex();

        int opcao = 0;

        System.out.println(" ------ Bem Vindo a Arena Pokemon ------");

        while (opcao != 3) {

            System.out.println(" ------ selecione o tipo de Batalha ------");
            System.out.println("[1] - Player vs Player");
            System.out.println("[2] - Player vs IA");
            System.out.println("[3] - Sair");
            System.out.println("---------------");
            System.out.print("Escolha ---> ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    Utilites.limparTela();
                    System.out.println("-------------- MODO PLAYER VS PLAYER --------------");

                    // Escolha do Player 1
                    System.out.println("vez do player 1");
                    Pokemon p1 = Player.selecionarPokemon(sc, pokedex);
                    Player player1 = new Player(p1);

                    // Escolha do Player 2
                    Utilites.limparTela();
                    System.out.println("vez do player 2");
                    Pokemon p2 = Player.selecionarPokemon(sc, pokedex);
                    Player player2 = new Player(p2);

                    //lógica PvP
                    Batalha batalha = new BatalhaPVP(sc);
                    batalha.Lutar(player1, player2);
                    break;

                case 2:
                    Utilites.limparTela();
                    System.out.println("Você escolheu Player vs IA");
                    // Escolha do Player 1
                    Pokemon p = Player.selecionarPokemon(sc, pokedex);
                    Player player = new Player(p);

                    // selecionar Pokemon IA
                    Pokemon pokeIA = JogadorIA.escolherPokemonIA(pokedex);
                    JogadorIA IA = new JogadorIA(pokeIA);
                    Utilites.pause();
                    Utilites.limparTela();

                    //batalha IA
                    Batalha batalhaIA = new BatalhaPvIA(sc);
                    batalhaIA.Lutar(player, IA);

                    break;
                case 3:
                    Utilites.limparTela();
                    System.out.println("Saindo do jogo...");
                    break;
                default:
                    Utilites.limparTela();
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }
}