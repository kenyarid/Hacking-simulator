package programa;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		boolean juegoTerminado = false;
		do {
			Jugador agente = new Jugador(); // jugador nuevo en cada partida

			//Introducción al juego:
			System.out.println("Ingrese su nombre, agente: ");
			agente.setNombre(in.nextLine().trim());
			//llamar a función que crea nodos y se encarga de la lista

			escribir("Bienvenido, agente " + agente.getNombre() + ".");

			//lore...
			escribir("Ha sido reclutado para la Operación Código Rojo; su misión: "
					+ "Infiltrarse en el sistema operativo de los drones de desamblaje "
					+ "antes de que el virus los consuma...");

			boolean perdio = false;

			// MISIÓN 1: ENCONTRAR A LOS DRONES DE DESAMBLAJE (3 preguntas, 3 intentos c/u)
			// MISIÓN 2: INFILTRARSE EN SU SISTEMA (2 preguntas, 2 intentos c/u)
			// MISIÓN 3: LOBOTOMÍA DIGITAL (1 pregunta, 1 intento)
			for (int nivel = 1; nivel <= 3 && !perdio; nivel++) {
				boolean superada = false;

				while (!superada && !perdio) {
					DesafioMensaje desafio = new DesafioMensaje(nivel);
					superada = desafio.jugar(in, agente);

					if (!superada) {
						agente.perderVida();
						System.out.println("Vidas restantes: " + agente.getVida());
						perdio = gameover(agente);
					}
				}
			}

			if (!perdio) {
				imprimirGanar(); //si el jugador llega hasta acá es porque no perdió antes.
				escribir("Operación Código Rojo completada. Bien hecho, agente.");
			}

			agente.mostrarPerfil();
			agente.mostrarMisionesCompletadas();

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
		while(cont < 50) { // la original era 1000; bájenlo/súbanlo a gusto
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
		escribir("\u001B[33m://C̸̥͐ALL̶̰̀̋BAC̸͓̗̎K̵̮̂͜ ̸̡̭̔̓PIN̴̢͐́G");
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