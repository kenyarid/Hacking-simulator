package programa;
import java.util.*;

public class Validaciones {
	
	public Validaciones() {
		//constructor vacío.
	}
	
	public int obtenerOpcion(Scanner in, int rangoSup, int rangoInf) {
		String opcion;
		int opcionFinal;
		do {
			opcion = in.nextLine();
			opcionFinal = validarInt(opcion);
			if(opcionFinal < rangoInf || opcionFinal > rangoSup) {
				System.out.println("Ingrese un número entero del "+rangoInf+" al "+rangoSup);
				continue;
			}
			break;
		}while(true);
		return opcionFinal;
	}
	
	public static int validarInt(String cadena) {
		try {
			int numero = Integer.parseInt(cadena.trim());
			return numero;
		} catch (NumberFormatException e) {
			return -1;
		}
	}

}
