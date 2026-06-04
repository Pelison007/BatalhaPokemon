package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PokemonTest {

    @Test
    void eletricoContraAgua_DeveSerSuperEfetivo() {

        Pokemon pikachu = Pokedex.getPokemonPorIndice(1);
        Pokemon squirtle = Pokedex.getPokemonPorIndice(3);

        Ataque choqueTrovao = pikachu.ataques.get(0);

        double multiplicador =
                choqueTrovao.getTipo().Multiplicador(squirtle.getTipo1());

        assertEquals(2.0, multiplicador);
    }

    @Test
    void fogoContraAgua_DeveSerPoucoEfetivo() {

        Pokemon charmander = Pokedex.getPokemonPorIndice(2);
        Pokemon squirtle = Pokedex.getPokemonPorIndice(3);

        Ataque brasa = charmander.ataques.get(0);

        double multiplicador =
                brasa.getTipo().Multiplicador(squirtle.getTipo1());

        assertEquals(0.5, multiplicador);
    }

    @Test
    void eletricoContraTerra_DeveSerImune() {

        Pokemon pikachu = Pokedex.getPokemonPorIndice(1);
        Pokemon geodude = Pokedex.getPokemonPorIndice(6);

        Ataque choqueTrovao = pikachu.ataques.get(0);

        double multiplicador =
                choqueTrovao.getTipo().Multiplicador(geodude.getTipo2());

        assertEquals(0.0, multiplicador);
    }

    @Test
    void fogoContraGrama_DeveSerSuperEfetivo() {

        Pokemon charmander = Pokedex.getPokemonPorIndice(2);
        Pokemon bulbasaur = Pokedex.getPokemonPorIndice(4);

        Ataque brasa = charmander.ataques.get(0);

        double multiplicador =
                brasa.getTipo().Multiplicador(bulbasaur.getTipo1());

        assertEquals(2.0, multiplicador);
    }

    @Test
    void gramaContraFogo_DeveSerPoucoEfetivo() {

        Pokemon bulbasaur = Pokedex.getPokemonPorIndice(4);
        Pokemon charmander = Pokedex.getPokemonPorIndice(2);

        Ataque chicoteVinha = bulbasaur.ataques.get(0);

        double multiplicador =
                chicoteVinha.getTipo().Multiplicador(charmander.getTipo1());

        assertEquals(0.5, multiplicador);
    }

    @Test
    void pokemonComVidaMaiorQueZeroDeveEstarVivo() {

        Pokemon pikachu = Pokedex.getPokemonPorIndice(1);

        assertTrue(pikachu.estaVivo());
    }

    @Test
    void receberDanoNaoPodeDeixarVidaNegativa() {

        Pokemon pikachu = Pokedex.getPokemonPorIndice(1);

        pikachu.receberDano(9999);

        assertEquals(0, pikachu.getVida());
    }

    @Test
    void deveRetornarAtaquePorIndice() {

        Pokemon pikachu = Pokedex.getPokemonPorIndice(1);

        Ataque ataque = pikachu.getAtaquePorIndice(1);

        assertNotNull(ataque);
    }

    @Test
    void indiceInvalidoDeveRetornarNull() {

        Pokemon pikachu = Pokedex.getPokemonPorIndice(1);

        Ataque ataque = pikachu.getAtaquePorIndice(999);

        assertNull(ataque);
    }
}