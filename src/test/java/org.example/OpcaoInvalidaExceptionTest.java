package org.example;

import org.junit.jupiter.api.Test;

import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class OpcaoInvalidaExceptionTest {
    @Test
    void deveCriarExceptionComMensagem() {

        OpcaoInvalidaException ex =
                new OpcaoInvalidaException("Erro");

        assertEquals(
                "Erro",
                ex.getMessage()
        );
    }
}
