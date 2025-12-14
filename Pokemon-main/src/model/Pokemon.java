package model;

import java.util.ArrayList;
import java.util.List;
import utils.Elemento;




public abstract class Pokemon {
	
	protected String nome;
	protected int livello;
	protected int puntiVita;
	protected int esperienza;
	protected final static int maxEsperienza = 500;
	public List <Elemento> resistenze = new ArrayList <>();
	public List <Elemento> debolezze = new ArrayList <>();
	public List <String> listaAttacchi = new ArrayList <>();
	
	
	


	public Pokemon(String nome, int livello, int puntiVita,int esperienza) {
		//super();
		this.nome = nome;
		this.livello = livello;
		this.puntiVita = puntiVita;
		this.esperienza = esperienza;
	}


	public String getNome() {
		return nome;
	}


	public int getLivello() {
		return livello;
	}

	public int getPuntiVita() {
		return puntiVita;
	}

	public void setPuntiVita(int puntiVita) {
		this.puntiVita = puntiVita;
	}
	
	public void esperienza(int esperienza) {
		this.esperienza = esperienza;
	}
	
	
	public abstract int attacco(Pokemon pokemon, int scelta);
	
	public abstract int azione();
	public abstract void fuga();
	public abstract double essereEfficace (Pokemon pokemon);

	@Override
	public String toString() {
		
        return "Pokemon: " + nome + ", Livello: " + livello + ", HP: " + puntiVita + ", XP: " + esperienza;
	}

}
