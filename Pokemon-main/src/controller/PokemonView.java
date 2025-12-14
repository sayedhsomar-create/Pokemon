package controller;

import java.util.Scanner;
import model.Pokemon;

public class PokemonView {

    Scanner scan = new Scanner(System.in);

    public int scegliAttacco(Pokemon pokemon) {
        System.out.println("\nCosa deve fare il tuo " + pokemon.getNome() + "?");
        for (String s : pokemon.listaAttacchi) {
            System.out.println(s);
        }
        System.out.println((pokemon.listaAttacchi.size()+1) + ". Fuga");

        int scelta = scan.nextInt();
        scan.nextLine();
        return scelta;
    }

    public void mostraVita(Pokemon p1, Pokemon p2) {
        System.out.println("\n" + p1.getNome() + " HP: " + p1.getPuntiVita());
        System.out.println(p2.getNome() + " HP: " + p2.getPuntiVita());
    }
}
