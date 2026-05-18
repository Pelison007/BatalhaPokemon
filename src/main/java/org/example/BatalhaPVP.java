package org.example;
import java.util.Scanner;

public class BatalhaPVP extends Batalha{

    public BatalhaPVP(Scanner sc) {
        super(sc);
    }

    @Override
    public void tipoDeBatalha() {
        System.out.println("===== Batalha vs Player =====");
    }
}
