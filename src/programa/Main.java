package programa;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		Jugador agente = new Jugador();
		
		boolean juegoTerminado = false;
		do {
			//Introducción al juego: 
			System.out.println("Ingrese su nombre, agente: ");
			agente.setNombre(in.nextLine().trim());
			//llamar a función que crea nodos y se encarga de la lista
			
			while(true) {
				escribir("Bienvenido, agente "+agente.getNombre()+".");
				
				//lore...
				
				escribir("Ha sido reclutado para la Operación Código Amarillo; su misión: "
						+ "Infiltrarse en el sistema operativo de los drones de desamblaje "
						+ "antes de que el virus los consuma...");
				
				System.out.println("[MISIÓN 1: ENCONTRAR A LOS DRONES DE DESAMBLAJE]");
				//3 preguntas, 3 intentos c/u
				
				System.out.println("[MISIÓN 2: INFILTRARSE EN SU SISTEMA]");
				//3 preguntas, 2 intentos c/u
				
				System.out.println("[MISIÓN 3: LOBOTOMÍA DIGITAL]");
				//3 preguntas, 1 intento c/u
				break;
			}
			
			//ganar();//si el jugador llega hasta acá es porque no perdió antes.
			
			System.out.println("¿Desea intentar nuevamente?");
			//imprimir tabla de puntuación otros jugadores.
			System.out.println("\n1- Sí"
							  + "\n2- No");
			int continuar = in.nextInt();
			in.nextLine();
			
			if(continuar == 2) {
				juegoTerminado = true;
			}
			
		}while(!juegoTerminado);
		System.out.println();
		
	}
	
	//Si decidimos hacerlo competitivo; añadir clase para comparar quién tiene mayor puntaje.
	public static void imprimirGanar() {
		int cont = 0;
		while(cont < 1000) {
			//Si los colores no se muestran, checken en window > preferences > run/debug > console > ANSI SUPPORT y activen enable ANSI support
			System.out.println("\u001B[32m110001110010101000011");//Aquí faltaría hacer la impresión más dinámica	
			cont ++;
		}
		System.out.println("\u001B[37m");
	}
	
	/*Imprime CALLBACK PING indicando que el solver agarró poder sobre los drones que teníamos que hackear*/
	public static void imprimirGameover() {
		escribir("\u001B[33m://CALLBACK PING");
		escribir("\u001B[33m://CALLBACK PING");
		escribir("\u001B[33m://C̸̥͐ALL̶̰̀̋BAC̸͓̗̎K̵̮̂͜ ̸̡̭̔̓PIN̴̢͐́G");
		System.out.println("\u001B[37m");
	}
	
	/*Función de máquina de escribir, jeje*/
	public static void escribir(String cadena) {
		for (int i = 0; i < cadena.length(); i++) {
			System.out.print(cadena.charAt(i));
			System.out.flush();
			try {
				Thread.sleep(50);
			}
			catch(Exception e){
				Thread.currentThread().interrupt();
			}
		}
		System.out.println("");
	}
	
	//método que checa si el usuario perdió o no:
	public static boolean gameover(Jugador agente){
		if(agente.getVida() == 0) {
			imprimirGameover();
			return true;
		}
		return false;
	}

}
