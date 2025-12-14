package utils;

import java.util.Arrays;
import java.util.List;

public interface TipoElettro {
	
	Elemento elemento = Elemento.Elettro;
	 
	 List <Elemento>  resistenze = Arrays.asList(Elemento.Volante, Elemento.Elettro);
	 
	 Elemento debolezza =  Elemento.Erba;
	 
	  int elettroshock ();
	 
	 int tuono();

}
