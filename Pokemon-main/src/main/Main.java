package main;

import model.*;
import controller.*;

public class Main {

    public static void main(String[] args) {

        
        Pokemon player = new Pikachu(5, 100, 0);
        Pokemon enemy = new Charmender("Charmender", 5, 100, 0);

        GestorePokemon gest = new GestorePokemon();
        PokemonView view = new PokemonView();

        System.out.println("Benvenuto alla battaglia Pokémon!");
        System.out.println(player.getNome() + " vs " + enemy.getNome() + "\n");

       
        while (player.getPuntiVita() > 0 && enemy.getPuntiVita() > 0) {

            
            int scelta = view.scegliAttacco(player);
            if (scelta == player.listaAttacchi.size() + 1) {
                player.fuga();
                break;
            }
            gest.attaccoGiocatore(player, enemy, scelta);

            if (enemy.getPuntiVita() <= 0) {
                System.out.println(enemy.getNome() + " è sconfitto!");
                break;
            }

            
            System.out.println("\nTurno dell'avversario...");
            gest.attaccoIA(enemy, player);

            if (player.getPuntiVita() <= 0) {
                System.out.println(player.getNome() + " è sconfitto!");
                break;
            }

           
            view.mostraVita(player, enemy);
        }

        System.out.println("\nBattaglia terminata!");
    }
}
