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
			if(opcionFinal == -1) {
				System.out.println("Favor de ingresar un número entero.");
				continue;
			}
			if(opcionFinal < rangoInf || opcionFinal > rangoSup) {
				System.out.println("Ingrese un número entero del "+rangoInf+" al "+rangoSup);
				continue;
			}
			break;
		}while(true);
		return opcionFinal;
	}
	
	public int validarInt(String cadena) {
		try {
			int numero = Integer.parseInt(cadena.trim());
			return numero;
		} catch (NumberFormatException e) {
			return -1;
		}
	}
	
	public String validarString(Scanner in) {
		String cadena;
		do {
			cadena = in.nextLine().trim();
			if(cadena.length() == 0) {
				System.out.println("No puede ingresar una cadena vacía");
				continue;
			}
			break;
		}while(true);
		return cadena;
	}
	
	public String validarContrasena(Scanner in) {
		String cadena;
		do {
			cadena = in.nextLine().trim();
			if(cadena.length() != 10) {
				System.out.println("Su contraseña debe ser de 10 digitos.");
				continue;
			}
			break;
		}while(true);
		return cadena;
	};

}
