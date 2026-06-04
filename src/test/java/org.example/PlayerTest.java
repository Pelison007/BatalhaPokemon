package org.example;

import org.junit.jupiter.api.Test;

import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTest {

    @Test
    void deveCriarPlayerComNomeCorreto() {

        Player.setContador(1);

        Pokemon pikachu = Pokedex.getPokemonPorIndice(1);

        Player player = new Player(pikachu);

        assertEquals("Player 1", player.getNome());
    }

    @Test
    void contadorDeveIncrementar() {

        Player.setContador(1);

        Pokemon p1 = Pokedex.getPokemonPorIndice(1);
        Pokemon p2 = Pokedex.getPokemonPorIndice(2);

        Player player1 = new Player(p1);
        Player player2 = new Player(p2);

        assertEquals("Player 1", player1.getNome());
        assertEquals("Player 2", player2.getNome());
    }

    @Test
    void deveSelecionarPokemonValido() throws PokemonInvalidoException {

        Scanner sc = new Scanner("1");

        Pokemon pokemon =
                Player.selecionarPokemon(
                        sc,
                        new Pokedex()
                );

        assertEquals(
                "Pikachu",
                pokemon.getNome()
        );
    }

    @Test
    void deveLancarExcecaoQuandoDigitarLetra() {

        Scanner sc = new Scanner("abc");

        assertThrows(PokemonInvalidoException.class, () -> Player.selecionarPokemon(sc,new Pokedex()));
    }

    @Test
    void deveLancarExcecaoQuandoPokemonNaoExiste() {

        Scanner sc = new Scanner("999");

        assertThrows(PokemonInvalidoException.class, () -> Player.selecionarPokemon(sc,new Pokedex()));
    }
}