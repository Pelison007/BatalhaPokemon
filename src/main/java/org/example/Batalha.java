package org.example;
import java.util.Scanner;

public abstract class Batalha implements Confronto{
    protected Scanner sc;

    private void debug(String msg) {
        System.out.println(msg);
    }
    public Batalha(Scanner sc) {
        this.sc = sc;
    }

    public abstract void tipoDeBatalha();

    public void Lutar(Jogador p1, Jogador p2){
        Utilites.limparTela();

        tipoDeBatalha();
        System.out.println("====== " + p1.getNome() + " vs " + p2.getNome() + " ======");
        System.out.println();


        while (p1.getPokemon().estaVivo() && p2.getPokemon().estaVivo()) {

            debug(" ====== NOVO TURNO ======");
            debug("| " + p1.getPokemon().getNome() + " HP: " + p1.getPokemon().getVida());
            debug("| " + p2.getPokemon().getNome() + " HP: " + p2.getPokemon().getVida());
            debug(" =======================");

            Ataque a1 = p1.selecionarAtaque(sc);
            Ataque a2 = p2.selecionarAtaque(sc);

            executarTurno(p1, p2, a1, a2);
        }
        Utilites.pause();
        Utilites.limparTela();
        debug("\n======================");
        debug("🏁 FIM DA BATALHA");
        debug("======================");
        debug(p1.getNome() + " - " + p1.getPokemon().getNome() + " HP final: " + p1.getPokemon().getVida());
        debug(p2.getNome() + " - " + p2.getPokemon().getNome() + " HP final: " + p2.getPokemon().getVida());
        System.out.println();

        mostrarVencedor(p1, p2);
    }

    protected void executarTurno(Jogador p1, Jogador p2, Ataque a1, Ataque a2) {

        Pokemon poke1 = p1.getPokemon();
        Pokemon poke2 = p2.getPokemon();

        debug("\n⚔️ ATAQUE 1");
        double dano1 = calcularDano(poke1, poke2, a1); // atacante, defensor, ataque do atacante

        debug(poke1.getNome() + " usou " + a1.getNome());
        debug("Dano causado: " + dano1);
        debug("HP do defensor antes: " + poke2.getVida());
        poke2.receberDano(dano1);
        debug("HP do defensor depois: " + poke2.getVida());

        if (!poke2.estaVivo()) return;

        //  PLAYER 2 ATACA
        Utilites.pause();
        Utilites.limparTela();
        debug("\n⚔️ ATAQUE 2");
        double dano2 = calcularDano(poke2, poke1, a2);

        debug(poke2.getNome() + " usou " + a2.getNome());
        debug("Dano causado: " + dano2);
        debug("HP do defensor antes: " + poke1.getVida());
        poke1.receberDano(dano2);
        debug("HP do defensor depois: " + poke1.getVida());
        Utilites.pause();
        Utilites.limparTela();
    }

    protected double calcularDano(Pokemon atacante, Pokemon defensor, Ataque ataque) {

        double base = ataque.getDano();

        double mult1 = ataque.getTipo().Multiplicador(defensor.getTipo1());

        double mult2 = 1;

        if (defensor.getTipo2() != null) {
            mult2 = ataque.getTipo().Multiplicador(defensor.getTipo2());
        }

        return base * mult1 * mult2;
    }

    protected void mostrarVencedor(Jogador p1, Jogador p2) {

        if (p1.getPokemon().estaVivo()) {
            debug("🏆 VENCEDOR: " + p1.getNome());
            debug("🐾 Pokémon vencedor: " + p1.getPokemon().getNome());
        } else {
            debug("🏆 VENCEDOR: " + p2.getNome());
            debug("🐾 Pokémon vencedor: " + p2.getPokemon().getNome());
        }
        Player.setContador(1);
        Utilites.pauseComTecla();
    }
}
