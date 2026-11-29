package programa;

public class Main {

	public static void main(String[] args) {
		
		do {
			System.out.println("Iniciar partida");
			break;
		}while(true);
		victoria();
		

	}
	
	//Si decidimos hacerlo competitivo; añadir clase para comparar quién tiene mayor puntaje.
	public static void victoria() {
		int cont = 0;
		while(cont < 1000) {
			//Si los colores no se muestran, checken en window > preferences > run/debug > console > ANSI SUPPORT y activen enable ANSI support
			System.out.println("\u001B[32m110001110010101000011");//Aquí faltaría hacer la impresión más dinámica	
			cont ++;
		}
		System.out.println("\u001B[37m");
		System.out.println("Lucas");
	}

}
