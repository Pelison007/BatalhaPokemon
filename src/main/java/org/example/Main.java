package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static void validarOpcao(int opcao)
            throws OpcaoInvalidaException {

        if (opcao < 1 || opcao > 3) {
            throw new OpcaoInvalidaException("Opção inválida! Escolha entre 1 e 3.");
        }
    }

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

            // try adicionado com cath
            try {
                System.out.print("Escolha ---> ");
                opcao = sc.nextInt();
                validarOpcao(opcao);
            }catch (InputMismatchException e){ // erro se for letras
                System.out.println("Digite um número do menu... aguarde");
                sc.nextLine();
                Utilites.pause();
                Utilites.limparTela();
                continue;
            }catch (OpcaoInvalidaException e){
                Utilites.limparTela();
                System.out.println(e.getMessage());
                continue;
            }
            switch (opcao) {
                case 1:
                    Utilites.limparTela();
                    System.out.println("-------------- MODO PLAYER VS PLAYER --------------");

                    // Escolha do Player 1
                    Pokemon p1 = null;
                    Player player1 = null;
                    while (p1 == null) {
                        try {
                            System.out.println("vez do player 1");
                            p1 = Player.selecionarPokemon(sc, pokedex);
                            player1 = new Player(p1);
                        }catch(PokemonInvalidoException e){
                            System.out.println(e.getMessage());
                            Utilites.pause();
                            Utilites.limparTela();
                            continue;
                        }
                    }
                    Utilites.limparTela();
                    // Escolha do Player 2
                    Pokemon p2 = null;
                    Player player2 = null;
                    while (p2 == null){
                        try {
                            System.out.println("vez do player 2");
                            p2 = Player.selecionarPokemon(sc, pokedex);
                            player2 = new Player(p2);
                        }catch(PokemonInvalidoException e){
                            System.out.println(e.getMessage());
                            Utilites.pause();
                            Utilites.limparTela();
                            continue;
                        }
                    }
                    //lógica PvP
                    Batalha batalha = new BatalhaPVP(sc);
                    batalha.Lutar(player1, player2);
                    break;

                case 2:
                    Utilites.limparTela();
                    System.out.println("Você escolheu Player vs IA");
                    // Escolha do Player 1
                    Pokemon p = null;
                    Player player = null;
                    while (p == null){
                        try{
                            p = Player.selecionarPokemon(sc, pokedex);
                            player = new Player(p);
                        }catch (PokemonInvalidoException e){
                            System.out.println(e.getMessage());
                            Utilites.pause();
                            Utilites.limparTela();
                            continue;
                        }
                    }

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
            }
        }
    }
}