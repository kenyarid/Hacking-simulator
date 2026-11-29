package programa;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		Jugador agente = new Jugador();
		
		//Introducción al juego: 
		System.out.println("Ingrese su nombre, agente: ");
		agente.setNombre(in.nextLine().trim());
		do {
			while(true) {
				System.out.println("Bienvenido, agente "+agente.getNombre()+".");
				
				//lore...
				
				System.out.println("[MISIÓN 1: ENCONTRAR A LOS DRONES DE DESAMBLAJE]");
				//3 preguntas, 3 intentos c/u
				
				System.out.println("[MISIÓN 2: INFILTRARSE EN SU SISTEMA]");
				//3 preguntas, 2 intentos c/u
				
				System.out.println("[MISIÓN 3: LOBOTOMÍA DIGITAL]");
				//3 preguntas, 1 intento c/u
				break;
			}
			
			//ganar();//si el jugador llega hasta acá es porque no perdió antes.
			
			System.out.println("¿Desea intentar nuevamente?"
							  + "\n1- Sí"
							  + "\n2- No");
			int continuar = in.nextInt();
			in.nextLine();
			
			if(continuar == 2) {
				return;
			}
			
		}while(true);
		
	}
	
	//Si decidimos hacerlo competitivo; añadir clase para comparar quién tiene mayor puntaje.
	public static void ganar() {
		int cont = 0;
		while(cont < 1000) {
			//Si los colores no se muestran, checken en window > preferences > run/debug > console > ANSI SUPPORT y activen enable ANSI support
			System.out.println("\u001B[32m110001110010101000011");//Aquí faltaría hacer la impresión más dinámica	
			cont ++;
		}
		System.out.println("\u001B[37m");
	}
	
	//Clase gameover()
	public static void perder() {
		
	}
	
	public static void escribir(String cadena) {
		for (int i = 0; i < cadena.length(); i++) {
			System.out.print(cadena.charAt(i));
			System.out.flush();
			/*try {
				Thread.sleep(30ms);
			}
			catch{
				
			}*/
		}
	}

}
