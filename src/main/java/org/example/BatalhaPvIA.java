package org.example;
import java.util.Scanner;

public class BatalhaPvIA extends Batalha{

    public BatalhaPvIA(Scanner sc) {
        super(sc);
    }
    @Override
    public void tipoDeBatalha() {
        System.out.println("===== Batalha vs IA =====");
    }
}
