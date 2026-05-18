package org.example;
import java.util.EnumSet;
import java.util.Set;

public enum Tipo {

    NORMAL,
    FOGO,
    AGUA,
    ELETRICO,
    GRAMA,
    GELO,
    LUTADOR,
    POISON,
    GROUND,
    FLYING,
    PSYCHIC,
    BUG,
    ROCK,
    GHOST,
    DRAGON,
    DARK,
    STEEL,
    FAIRY;

    Set<Tipo> fraquezas;
    Set<Tipo> vantagens;
    Set<Tipo> imunes;

    private void definirInteracoes(Set<Tipo> fraquezas, Set<Tipo> vantagens, Set<Tipo> imunes){
        this.fraquezas = fraquezas;
        this.vantagens = vantagens;
        this.imunes = imunes;
    }

    static {
        // Normal
        NORMAL.definirInteracoes(
                EnumSet.of(Tipo.ROCK, Tipo.STEEL),
                EnumSet.noneOf(Tipo.class),
                EnumSet.of(Tipo.GHOST)
        );

        // Fogo
        FOGO.definirInteracoes(
                EnumSet.of(Tipo.FOGO, Tipo.AGUA, Tipo.ROCK, Tipo.DRAGON),
                EnumSet.of(Tipo.GRAMA, Tipo.GELO, Tipo.BUG, Tipo.STEEL),
                EnumSet.noneOf(Tipo.class)
        );

        // Água
        AGUA.definirInteracoes(
                EnumSet.of(Tipo.AGUA, Tipo.GRAMA, Tipo.DRAGON),
                EnumSet.of(Tipo.FOGO, Tipo.GROUND, Tipo.ROCK),
                EnumSet.noneOf(Tipo.class)
        );

        // Elétrico
        ELETRICO.definirInteracoes(
                EnumSet.of(Tipo.ELETRICO, Tipo.GRAMA, Tipo.DRAGON),
                EnumSet.of(Tipo.AGUA, Tipo.FLYING),
                EnumSet.of(Tipo.GROUND)
        );

        // Grama
        GRAMA.definirInteracoes(
                EnumSet.of(Tipo.FOGO, Tipo.GRAMA, Tipo.POISON, Tipo.FLYING,
                        Tipo.BUG, Tipo.DRAGON, Tipo.STEEL),
                EnumSet.of(Tipo.AGUA, Tipo.GROUND, Tipo.ROCK),
                EnumSet.noneOf(Tipo.class)
        );

        // Gelo
        GELO.definirInteracoes(
                EnumSet.of(Tipo.FOGO, Tipo.AGUA, Tipo.GELO, Tipo.STEEL),
                EnumSet.of(Tipo.GRAMA, Tipo.GROUND, Tipo.FLYING, Tipo.DRAGON),
                EnumSet.noneOf(Tipo.class)
        );

        // Lutador
        LUTADOR.definirInteracoes(
                EnumSet.of(Tipo.POISON, Tipo.FLYING, Tipo.PSYCHIC,
                        Tipo.BUG, Tipo.FAIRY),
                EnumSet.of(Tipo.NORMAL, Tipo.GELO, Tipo.ROCK,
                        Tipo.DARK, Tipo.STEEL),
                EnumSet.of(Tipo.GHOST)
        );

        // Veneno
        POISON.definirInteracoes(
                EnumSet.of(Tipo.POISON, Tipo.GROUND, Tipo.ROCK, Tipo.GHOST),
                EnumSet.of(Tipo.GRAMA, Tipo.FAIRY),
                EnumSet.of(Tipo.STEEL)
        );

        // Terra
        GROUND.definirInteracoes(
                EnumSet.of(Tipo.GRAMA, Tipo.BUG),
                EnumSet.of(Tipo.FOGO, Tipo.ELETRICO, Tipo.POISON,
                        Tipo.ROCK, Tipo.STEEL),
                EnumSet.of(Tipo.FLYING)
        );

        // Voador
        FLYING.definirInteracoes(
                EnumSet.of(Tipo.ELETRICO, Tipo.ROCK, Tipo.STEEL),
                EnumSet.of(Tipo.GRAMA, Tipo.LUTADOR, Tipo.BUG),
                EnumSet.noneOf(Tipo.class)
        );

        // Psíquico
        PSYCHIC.definirInteracoes(
                EnumSet.of(Tipo.PSYCHIC, Tipo.STEEL),
                EnumSet.of(Tipo.LUTADOR, Tipo.POISON),
                EnumSet.of(Tipo.DARK)
        );

        // Inseto
        BUG.definirInteracoes(
                EnumSet.of(Tipo.FOGO, Tipo.LUTADOR, Tipo.POISON,
                        Tipo.FLYING, Tipo.GHOST, Tipo.STEEL, Tipo.FAIRY),
                EnumSet.of(Tipo.GRAMA, Tipo.PSYCHIC, Tipo.DARK),
                EnumSet.noneOf(Tipo.class)
        );

        // Pedra
        ROCK.definirInteracoes(
                EnumSet.of(Tipo.LUTADOR, Tipo.GROUND, Tipo.STEEL),
                EnumSet.of(Tipo.FOGO, Tipo.GELO, Tipo.FLYING, Tipo.BUG),
                EnumSet.noneOf(Tipo.class)
        );

        // Fantasma
        GHOST.definirInteracoes(
                EnumSet.of(Tipo.DARK),
                EnumSet.of(Tipo.PSYCHIC, Tipo.GHOST),
                EnumSet.of(Tipo.NORMAL)
        );

        // Dragão
        DRAGON.definirInteracoes(
                EnumSet.of(Tipo.STEEL),
                EnumSet.of(Tipo.DRAGON),
                EnumSet.of(Tipo.FAIRY)
        );

        // Sombrio
        DARK.definirInteracoes(
                EnumSet.of(Tipo.LUTADOR, Tipo.DARK, Tipo.FAIRY),
                EnumSet.of(Tipo.PSYCHIC, Tipo.GHOST),
                EnumSet.noneOf(Tipo.class)
        );

        // Aço
        STEEL.definirInteracoes(
                EnumSet.of(Tipo.FOGO, Tipo.AGUA, Tipo.ELETRICO, Tipo.STEEL),
                EnumSet.of(Tipo.GELO, Tipo.ROCK, Tipo.FAIRY),
                EnumSet.noneOf(Tipo.class)
        );

        // Fada
        FAIRY.definirInteracoes(
                EnumSet.of(Tipo.FOGO, Tipo.POISON, Tipo.STEEL),
                EnumSet.of(Tipo.LUTADOR, Tipo.DRAGON, Tipo.DARK),
                EnumSet.noneOf(Tipo.class)
        );
    }

    public double Multiplicador(Tipo defensor) {

        if (imunes != null && imunes.contains(defensor)) {
            return 0.0;
        }

        if (vantagens != null && vantagens.contains(defensor)) {
            return 2.0;
        }

        if (fraquezas != null && fraquezas.contains(defensor)) {
            return 0.5;
        }

        return 1.0;
    }

}
