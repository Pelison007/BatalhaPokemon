package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AtaqueTest {

    @Test
    void deveCriarAtaqueCorretamente() {

        Ataque ataque = new Ataque(
                "Choque do Trovão",
                40,
                Tipo.ELETRICO
        );

        assertEquals("Choque do Trovão", ataque.getNome());
        assertEquals(40, ataque.getDano());
        assertEquals(Tipo.ELETRICO, ataque.getTipo());
    }
}