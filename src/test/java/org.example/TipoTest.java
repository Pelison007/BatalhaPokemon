package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TipoTest {

    @Test
    void eletricoContraAguaDeveSerSuperEfetivo() {
        assertEquals(
                2.0,
                Tipo.ELETRICO.Multiplicador(Tipo.AGUA)
        );
    }

    @Test
    void eletricoContraTerraDeveSerImune() {
        assertEquals(
                0.0,
                Tipo.ELETRICO.Multiplicador(Tipo.GROUND)
        );
    }

    @Test
    void fogoContraFogoDeveSerPoucoEfetivo() {
        assertEquals(
                0.5,
                Tipo.FOGO.Multiplicador(Tipo.FOGO)
        );
    }

    @Test
    void fogoContraEletricoDeveSerNeutro() {

        assertEquals(
                1.0,
                Tipo.FOGO.Multiplicador(Tipo.ELETRICO)
        );
    }
}