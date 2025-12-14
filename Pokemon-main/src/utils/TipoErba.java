package utils;


import java.util.Arrays;
import java.util.List;

public interface TipoErba {
	
	Elemento elemento = Elemento.Erba;
	 
	 List <Elemento> resistenze = Arrays.asList(Elemento.Acqua, Elemento.Elettro);
	 
	 Elemento debolezza =  Elemento.Acqua;
	 
	 String foglialama ();
	 String frustata ();

}
