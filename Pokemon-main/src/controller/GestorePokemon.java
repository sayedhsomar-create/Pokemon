package controller;

import model.Pokemon;
import utils.utility;

public class GestorePokemon {

    
    public void attaccoGiocatore(Pokemon attaccante, Pokemon avversario, int scelta) {
        int damage = attaccante.attacco(avversario, scelta);
        avversario.setPuntiVita(avversario.getPuntiVita() - damage);
        System.out.println(avversario.getNome() + " HP: " + avversario.getPuntiVita());
    }

    
    public void attaccoIA(Pokemon ia, Pokemon player) {
        int scelta = utility.generateDamage(1, ia.listaAttacchi.size());
        int damage = ia.attacco(player, scelta);
        player.setPuntiVita(player.getPuntiVita() - damage);
        System.out.println(player.getNome() + " HP: " + player.getPuntiVita());
    }
}
