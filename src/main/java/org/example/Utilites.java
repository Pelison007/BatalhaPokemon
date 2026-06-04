package org.example;

import java.util.Scanner;

public class Utilites {

    // Limpar tela
    public static void limparTela() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    // Pausar execução
    public static void pause(){
        int milissegundos = 3500;
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void pauseComTecla() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\nPressione ENTER para voltar ao MENU...");
        scanner.nextLine();
    }
}
