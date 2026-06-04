
package org.example;

import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PokemonInvalidoExceptionTest {

    @Test
    void deveCriarExceptionComMensagem() {

        PokemonInvalidoException ex =
                new PokemonInvalidoException("Erro");

        assertEquals(
                "Erro",
                ex.getMessage()
        );
    }
}
