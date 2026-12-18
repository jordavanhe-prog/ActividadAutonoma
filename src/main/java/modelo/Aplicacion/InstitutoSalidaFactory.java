package modelo.Aplicacion;

import modelo.Presentacion.InstitutoConsola;
import modelo.Presentacion.InstitutoHTML;
import modelo.Presentacion.InstitutoSalida;
import modelo.Presentacion.InstitutoVentana;

public class InstitutoSalidaFactory{

	//Métodos
	public static InstitutoSalida get(String tipo) {
		switch(tipo.toUpperCase()) {
		case "CONSOLA"	-> {return new InstitutoConsola();}
		case "HTML" 	-> {return new InstitutoHTML();}
		case "VENTANA"	-> {return new InstitutoVentana(
				"Sistema Institucional",
				900,
				600
				);}
		default		-> {throw new RuntimeException("El tipo de salida no esta disponible: [" + tipo + "]");}

		}
	}
}