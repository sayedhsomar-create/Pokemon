package utils;

public interface TipoAcqua {
	
 Elemento elemento = Elemento.Acqua;
	 
	 Elemento resistenza = Elemento.Fuoco;
	 
	 Elemento [] debolezze =  {Elemento.Elettro, Elemento.Erba};
	 
	 String pistolacqua ();
	 
	 String surf();

}
