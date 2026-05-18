package org.example;

import java.util.ArrayList;
import java.util.List;


public class Pokedex {

    protected static List<Pokemon> pokemons = new ArrayList<>();

    static {
        // =======================
        // Pikachu
        // =======================
        List<Ataque> ataquesPikachu = new ArrayList<>();
        ataquesPikachu.add(new Ataque("Choque do Trovão", 15, Tipo.ELETRICO));
        ataquesPikachu.add(new Ataque("Investida", 10, Tipo.NORMAL));
        ataquesPikachu.add(new Ataque("Cauda de Ferro", 18, Tipo.STEEL));

        Pokemon pikachu = new Pokemon(
                "Pikachu",
                Tipo.ELETRICO,
                null,
                100,
                ataquesPikachu
        );

        pokemons.add(pikachu);

        // =======================
        // Charmander
        // =======================
        List<Ataque> ataquesCharmander = new ArrayList<>();
        ataquesCharmander.add(new Ataque("Brasa", 20, Tipo.FOGO));
        ataquesCharmander.add(new Ataque("Arranhão", 8, Tipo.NORMAL));
        ataquesCharmander.add(new Ataque("Lança-Chamas", 30, Tipo.FOGO));

        Pokemon charmander = new Pokemon(
                "Charmander",
                Tipo.FOGO,
                null,
                100,
                ataquesCharmander
        );

        pokemons.add(charmander);

        // =======================
        // Squirtle
        // =======================
        List<Ataque> ataquesSquirtle = new ArrayList<>();
        ataquesSquirtle.add(new Ataque("Jato de Água", 18, Tipo.AGUA));
        ataquesSquirtle.add(new Ataque("Cabeçada", 10, Tipo.NORMAL));
        ataquesSquirtle.add(new Ataque("Bolhas", 14, Tipo.AGUA));

        Pokemon squirtle = new Pokemon(
                "Squirtle",
                Tipo.AGUA,
                null,
                100,
                ataquesSquirtle
        );

        pokemons.add(squirtle);

        // =======================
        // Bulbasaur
        // =======================
        List<Ataque> ataquesBulbasaur = new ArrayList<>();
        ataquesBulbasaur.add(new Ataque("Chicote de Vinha", 18, Tipo.GRAMA));
        ataquesBulbasaur.add(new Ataque("Folha Navalha", 24, Tipo.GRAMA));
        ataquesBulbasaur.add(new Ataque("Pó Venenoso", 12, Tipo.POISON));

        Pokemon bulbasaur = new Pokemon(
                "Bulbasaur",
                Tipo.GRAMA,
                Tipo.POISON,
                100,
                ataquesBulbasaur
        );

        pokemons.add(bulbasaur);

        // =======================
        // Pidgey
        // =======================
        List<Ataque> ataquesPidgey = new ArrayList<>();
        ataquesPidgey.add(new Ataque("Rajada de Vento", 16, Tipo.FLYING));
        ataquesPidgey.add(new Ataque("Ataque Rápido", 12, Tipo.NORMAL));
        ataquesPidgey.add(new Ataque("Bicada", 10, Tipo.FLYING));

        Pokemon pidgey = new Pokemon(
                "Pidgey",
                Tipo.NORMAL,
                Tipo.FLYING,
                100,
                ataquesPidgey
        );

        pokemons.add(pidgey);

        // =======================
        // Geodude
        // =======================
        List<Ataque> ataquesGeodude = new ArrayList<>();
        ataquesGeodude.add(new Ataque("Arremesso de Pedra", 20, Tipo.ROCK));
        ataquesGeodude.add(new Ataque("Tapa de Lama", 15, Tipo.GROUND));
        ataquesGeodude.add(new Ataque("Explosão", 35, Tipo.NORMAL));

        Pokemon geodude = new Pokemon(
                "Geodude",
                Tipo.ROCK,
                Tipo.GROUND,
                100,
                ataquesGeodude
        );

        pokemons.add(geodude);

        // =======================
        // Gastly
        // =======================
        List<Ataque> ataquesGastly = new ArrayList<>();
        ataquesGastly.add(new Ataque("Lambida", 14, Tipo.GHOST));
        ataquesGastly.add(new Ataque("Bola Sombria", 28, Tipo.GHOST));
        ataquesGastly.add(new Ataque("Veneno Gasoso", 12, Tipo.POISON));

        Pokemon gastly = new Pokemon(
                "Gastly",
                Tipo.GHOST,
                Tipo.POISON,
                100,
                ataquesGastly
        );

        pokemons.add(gastly);

        // =======================
        // Machop
        // =======================
        List<Ataque> ataquesMachop = new ArrayList<>();
        ataquesMachop.add(new Ataque("Karatê Chop", 20, Tipo.LUTADOR));
        ataquesMachop.add(new Ataque("Soco Dinâmico", 30, Tipo.LUTADOR));
        ataquesMachop.add(new Ataque("Investida", 10, Tipo.NORMAL));

        Pokemon machop = new Pokemon(
                "Machop",
                Tipo.LUTADOR,
                null,
                100,
                ataquesMachop
        );

        pokemons.add(machop);

        // =======================
        // Abra
        // =======================
        List<Ataque> ataquesAbra = new ArrayList<>();
        ataquesAbra.add(new Ataque("Confusão", 18, Tipo.PSYCHIC));
        ataquesAbra.add(new Ataque("Psíquico", 32, Tipo.PSYCHIC));
        ataquesAbra.add(new Ataque("Cabeçada", 10, Tipo.NORMAL));

        Pokemon abra = new Pokemon(
                "Abra",
                Tipo.PSYCHIC,
                null,
                100,
                ataquesAbra
        );

        pokemons.add(abra);

        // =======================
        // Dratini
        // =======================
        List<Ataque> ataquesDratini = new ArrayList<>();
        ataquesDratini.add(new Ataque("Sopro do Dragão", 22, Tipo.DRAGON));
        ataquesDratini.add(new Ataque("Enrolar", 8, Tipo.NORMAL));
        ataquesDratini.add(new Ataque("Cauda de Ferro", 18, Tipo.STEEL));

        Pokemon dratini = new Pokemon(
                "Dratini",
                Tipo.DRAGON,
                null,
                100,
                ataquesDratini
        );

        pokemons.add(dratini);
    }

    public void exibirPokedex() {
        Integer i = 1;
        System.out.println("===================== POKEDEX ====================");
        for (Pokemon p : pokemons) {
            System.out.println("[" + i++ + "]" + p.nome + " | Tipo: " + p.tipo1 + " | " + p.tipo2);
        }
    }

    // ------- só passa tamhno da lista
    public static int tamanho() {
        return pokemons.size();
    }

    public static Pokemon getPokemonPorIndice(int indice) {
        if (indice < 1 || indice > pokemons.size()) {
            return null;
        }
        return pokemons.get(indice - 1).copiar();
    }
}
