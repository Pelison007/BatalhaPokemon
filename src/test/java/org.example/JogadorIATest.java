package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JogadorIATest {

    @Test
    void deveCriarJogadorIAComNomeCorreto() {

        Pokemon pikachu = Pokedex.getPokemonPorIndice(1);

        JogadorIA ia = new JogadorIA(pikachu);

        assertEquals("PlayerIA ", ia.getNome());
    }

    @Test
    void deveEscolherPokemonValido() {

        Pokemon pokemon =
                JogadorIA.escolherPokemonIA(
                        new Pokedex()
                );

        assertNotNull(pokemon);
    }

    @Test
    void deveSelecionarAtaqueValido() {

        Pokemon pikachu = Pokedex.getPokemonPorIndice(1);

        JogadorIA ia = new JogadorIA(pikachu);

        Ataque ataque = ia.selecionarAtaque(null);

        assertNotNull(ataque);

        assertTrue(
                pikachu.getAtaques().contains(ataque)
        );
    }
}