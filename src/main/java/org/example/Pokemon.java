package org.example;

import java.util.List;

public class Pokemon implements Atacavel {

    protected String nome;
    protected int vida;
    protected Tipo tipo1;
    protected Tipo tipo2;
    protected List<Ataque> ataques;

    public Pokemon(String nome, Tipo tipo1, Tipo tipo2, int vida, List<Ataque> ataques){
        this.nome = nome;
        this.tipo1 = tipo1;
        this.tipo2 = tipo2;
        this.vida = vida;
        this.ataques = ataques;
    }
    public Pokemon copiar() {
        return new Pokemon(
                this.nome,
                this.tipo1,
                this.tipo2,
                this.vida,
                this.ataques
        );
    }
    public boolean estaVivo(){
        return vida > 0;
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public Tipo getTipo1() {
        return tipo1;
    }

    public Tipo getTipo2() {
        return tipo2;
    }

    public void mostrarAtaques() {


        System.out.println("=========== Ataques do " + nome + " ===========");

        for (int i = 0; i < ataques.size(); i++) {

            Ataque ataque = ataques.get(i);

            System.out.println(
                    "[" + (i + 1) + "] " + ataque.getNome() + " | Dano: " + ataque.getDano()
            );
        }
    }
    public Ataque getAtaquePorIndice(int indice) {
        if (indice < 1 || indice > ataques.size()) {
            return null;
        }
        return ataques.get(indice - 1);
    }
    @Override
    public void receberDano(double danoTotal){
        this.vida -= danoTotal;

        if(this.vida < 0){
            this.vida = 0;
        }
    }

    public List<Ataque> getAtaques() {
        return ataques;
    }
}
