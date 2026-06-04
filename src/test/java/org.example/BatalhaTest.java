package org.example;

import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BatalhaTest {


    private static class BatalhaFake extends Batalha {

        public BatalhaFake() {
            super(new Scanner(System.in));
        }

        @Override
        public void tipoDeBatalha() {
        }

        public double testarCalculo(
                Pokemon atacante,
                Pokemon defensor,
                Ataque ataque) {

            return calcularDano(atacante, defensor, ataque);
        }
    }

    @Test
    void danoEletricoContraAguaDeveDobrar() {

        Pokemon pikachu = Pokedex.getPokemonPorIndice(1);
        Pokemon squirtle = Pokedex.getPokemonPorIndice(3);

        Ataque ataque = pikachu.getAtaques().get(0);

        BatalhaFake batalha = new BatalhaFake();

        double dano = batalha.testarCalculo(
                pikachu,
                squirtle,
                ataque
        );

        assertEquals(
                ataque.getDano() * 2,
                dano
        );
    }
}