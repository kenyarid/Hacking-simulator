package programa;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		Jugador agente = new Jugador();
		
		//Introducción al juego: 
		System.out.println("Ingrese su nombre, agente: ");
		agente.setNombre(in.nextLine().trim());
		
		
		// misiones 
		
		
		
		do {
			
			// crear misiones 
			
			Mision [] misiones = Mision.crearMisiones();
			Puntuacion puntuacion = new Puntuacion();
			agente.setPuntos(0);// acda que comience una partida comienza en 0
			
			boolean partidaPerdida = false;			
			
			
				System.out.println("Bienvenido, agente "+agente.getNombre()+".");
				
				//lore...
				
			// recorrer misionesss-----
				
				for(int y = 0; y < misiones.length; y++)
				{
					Mision mision = misiones[y];
					
					System.out.println("\n[ MISION " + mision.getNum() + " : " + mision.getNombreMision() + " ]");
					System.out.println("\n Dificultad: " + mision.getDificultad());
					//System.out.println("\n Intentos: " + mision.getIntentos());
					
					 int intentosRestantes = mision.getIntentos();
					// recorrer preguntas---
					for(int u = 0; u < mision.getPreguntas().length; u++)
					{
					   
					    boolean correcta = false;
					    
					    // para saber si la respuesta que de esta correcta
					    while(intentosRestantes > 0 && !correcta) // si tiene intentos y si la respuesta es correcta
					    {
					    	 System.out.println("\nIntentos restantes: " + intentosRestantes);
					    	 System.out.println("Pregunta " + (u + 1) + ": " + mision.getPreguntas()[u]);
					    	  
					    	 System.out.print("Ingrese su respuesta: ");
					         String respuesta = in.nextLine().trim();
					         
					         correcta = mision.getRespuestas()[u].equalsIgnoreCase(respuesta);
					         
					         // sumar o restar puntos
					         String puntosObtenidos = puntuacion.anadirPuntos(correcta, mision.getNum());
					         
					         // actualizar los puntos
					         agente.setPuntos(puntuacion.getPuntaje());
					         
					         if(correcta)
					         {
					        	 System.out.println("Respuesta correcta!!");
					        	 
					        	 // sumar puntso
					         }
					         else
					         {
					        	 intentosRestantes--;

					             System.out.println("Respuesta incorrecta");

					            //descontar puntos
					         }
					         
					         System.out.println("Puntos obtenidos: " + puntosObtenidos);
					         System.out.println("Puntuacion total: " + agente.getPuntos());
					    }
					}
					
					
				}
				
//				System.out.println("[MISIÓN 1: ENCONTRAR A LOS DRONES DE DESAMBLAJE]");
//				//3 preguntas, 3 intentos c/u
//				
//				System.out.println("[MISIÓN 2: INFILTRARSE EN SU SISTEMA]");
//				//3 preguntas, 2 intentos c/u
//				
//				System.out.println("[MISIÓN 3: LOBOTOMÍA DIGITAL]");
//				//3 preguntas, 1 intento c/u
//				break;
			
			
					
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
