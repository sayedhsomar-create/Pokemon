package model;

import utils.Evolvibile;
import utils.TipoElettro;
import utils.utility;

public class Pikachu extends Pokemon implements TipoElettro, Evolvibile {

    public Pikachu(int livello, int puntiVita, int esperienza) {
        super("Pikachu", livello, puntiVita, esperienza);
        super.resistenze.addAll(TipoElettro.resistenze);
        super.debolezze.add(TipoElettro.debolezza);
        super.listaAttacchi.add("1. Azione");
        super.listaAttacchi.add("2. Tuono");
        super.listaAttacchi.add("3. Elettroshock");
    }

    @Override
    public int attacco(Pokemon pokemon, int scelta) {
        int damage = 0;
        switch(scelta) {
            case 1:
                damage = azione();
                break;
            case 2:
                damage = tuono();
                damage = (int)(damage * essereEfficace(pokemon));
                break;
            case 3:
                damage = elettroshock();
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
        return utility.generateDamage(25, 35);
    }

    @Override
    public void fuga() {
        System.out.println(nome + " fugge!");
    }

    @Override
    public double essereEfficace(Pokemon pokemon) {
        if(pokemon.resistenze.contains(TipoElettro.elemento)) {
            System.out.println("Non è molto efficace...");
            return 0.7;
        } 
        if(pokemon.debolezze.contains(TipoElettro.elemento)) {
            System.out.println("E' superefficace!!!");
            return 1.3;
        }
        return 1;
    }

    @Override
    public void evolveIn() { System.out.println(nome + " evolve in Raichu!"); }
    @Override
    public void evolveDa() { System.out.println(nome + " evolve da Tichu!"); }
    @Override
    public void evolveTra() { System.out.println(nome + " evolverà tra " + (Pokemon.maxEsperienza - esperienza) + " xp."); }

    @Override
    public int elettroshock() {
        System.out.println(nome + " usa elettroshock!");
        return utility.generateDamage(10,50);
    }

    @Override
    public int tuono() {
        System.out.println(nome + " usa tuono!");
        return utility.generateDamage(20,40);
    }
}
