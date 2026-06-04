package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PokedexTest {

    @Test
    void tamanhoDaPokedexDeveSer10() {
        assertEquals(10, Pokedex.tamanho());
    }

    @Test
    void deveRetornarPikachuNoIndice1() {

        Pokemon pokemon = Pokedex.getPokemonPorIndice(1);

        assertNotNull(pokemon);
        assertEquals("Pikachu", pokemon.getNome());
    }

    @Test
    void indiceInvalidoDeveRetornarNull() {

        Pokemon pokemon = Pokedex.getPokemonPorIndice(999);

        assertNull(pokemon);
    }

    @Test
    void pokemonRetornadoDeveSerCopia() {

        Pokemon p1 = Pokedex.getPokemonPorIndice(1);
        Pokemon p2 = Pokedex.getPokemonPorIndice(1);

        assertNotSame(p1, p2);
    }
}