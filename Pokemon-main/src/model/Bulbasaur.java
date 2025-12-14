package model;

import utils.Evolvibile;
import utils.TipoErba;
import utils.utility;

public class Bulbasaur extends Pokemon implements Evolvibile, TipoErba {

    public Bulbasaur(String nome, int livello, int puntiVita, int esperienza) {
        super(nome, livello, puntiVita, esperienza);
        super.resistenze.addAll(TipoErba.resistenze);
        super.debolezze.add(TipoErba.debolezza);
        super.listaAttacchi.add("1. Azione");
        super.listaAttacchi.add("2. Frustata");
        super.listaAttacchi.add("3. Foglialama");
    }

    @Override
    public int attacco(Pokemon pokemon, int scelta) {
        int damage = 0;
        switch(scelta) {
            case 1:
                damage = azione();
                break;
            case 2:
                damage = utility.generateDamage(15,30);
                System.out.println(frustata());
                damage = (int)(damage * essereEfficace(pokemon));
                break;
            case 3:
                damage = utility.generateDamage(20,35);
                System.out.println(foglialama());
                damage = (int)(damage * essereEfficace(pokemon));
                break;
            default:
                utility.randomInactivityLine(this.nome);
        }
        return damage;
    }

    @Override
    public int azione() {
        System.out.println(nome + " usa azione!");
        return utility.generateDamage(20,30);
    }

    @Override
    public void fuga() { System.out.println(nome + " fugge!"); }

    @Override
    public double essereEfficace(Pokemon pokemon) {
        if(pokemon.resistenze.contains(TipoErba.elemento)) {
            System.out.println("Non è molto efficace...");
            return 0.7;
        }
        if(pokemon.debolezze.contains(TipoErba.elemento)) {
            System.out.println("E' superefficace!!!");
            return 1.3;
        }
        return 1;
    }

    @Override
    public void evolveIn() { System.out.println(nome + " evolve in Ivysaur!"); }
    @Override
    public void evolveDa() { System.out.println(nome + " è un pokemon base."); }
    @Override
    public void evolveTra() { System.out.println(nome + " evolverà tra " + (Pokemon.maxEsperienza - esperienza) + " xp."); }

    @Override
    public String frustata() { return nome + " usa frustata!"; }
    @Override
    public String foglialama() { return nome + " usa foglialama!"; }
}
