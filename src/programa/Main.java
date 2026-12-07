package programa;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Validaciones val = new Validaciones();
        ColaJugadores cola = new ColaJugadores();

        boolean juegoTerminado = false;
        System.out.println("HACKING SIMULATOR: OPERACIÓN CÓDIGO AMARILLO");
        do {
        		System.out.println("-----------------------------------------------");
        		System.out.println("1- Ver Clasificación."
        						  + "\n2- Jugar con un usuario ya existente."
        						  + "\n3- Jugar como nuevo usuario."
        						  + "\n4- Ver las misiones completadas del jugador."
        						  + "\n5- Salir.");
        		int opcion = val.obtenerOpcion(in, 5, 1);
        		
        		if(opcion == 5) {
        			limpiarConsola();
        			System.out.println("Juego acabado...");
        			break;
        		}
        		Jugador agente = null;
        		switch(opcion) {
        			case 1:
        				System.out.println("-----------------------------------------------");
        				if(cola.isEmpty()) {
        					System.out.println("Aún no hay jugadores registrados...");
        					continue;
        				}
        				System.out.println(cola.mostrarClasificacion());
        				continue;
        			case 2:
        				System.out.println("-----------------------------------------------");
        				System.out.println("Ingrese su nombre de usuario existente, agente: ");
        				String nombre = val.validarString(in);
        				
        				NodoCola jugadorExistente = cola.buscar(nombre);
        				
        				if( jugadorExistente != null) {
        					agente = jugadorExistente.getUsuario();
        					
        					String clave;

        					do {
        					    System.out.println("Ingrese su contraseña (0 para volver al menú): ");
        					    clave = val.validarContrasena(in);

        					    if(clave.equals("0")) {// se regresa al menu prinmcipal
        					        break;
        					    }

        					    if(!clave.equals(agente.getContrasena())) {
        					        System.out.println("Contraseña incorrecta. Intente nuevamente.");
        					    }

        					} while(!clave.equals(agente.getContrasena()));

        					if(clave.equals("0")) { // se regresa al menu prinmcipal
        					    continue;
        					}
        					
        					break;
        				}
        				else {
        					System.out.println("Jugador no encontrado...");
        				//	agente = new Jugador(nombre);
        				//	cola.enqueue(agente);
        					continue;
        				}
        				
        			case 3:
        				System.out.println("-----------------------------------------------");
        				String nuevoNombre;
        				System.out.println("Ingrese su nombre, agente: ");
        				do {
        					nuevoNombre = val.validarContrasena(in);
        					
        					if(cola.buscar(nuevoNombre) != null) {
        						System.out.println("Ese nombre de usuario ya está en uso; intente nuevamente... ");
            					continue; 
            				}
        					break;
        					
        				}while(true);
        				
        				// creamos el jugador y su contraseña
        				agente = new Jugador(nuevoNombre);
        				
        				System.out.println("Cree su contraseña: ");
        				agente.setContrasena(val.validarString(in));
        				
        	            cola.enqueue(agente);
        				break; 

        			case 4:
        				System.out.println("-----------------------------------------------");
        				if(cola.isEmpty()) {
        					System.out.println("Aún no hay jugadores registrados...");
        					continue;
        				}
        				System.out.println("Nombre del jugador: ");
        				String nombreConsulta = val.validarString(in);
        				NodoCola nodoConsulta = cola.buscar(nombreConsulta);

        				if(nodoConsulta != null) {
        					System.out.println(nodoConsulta.getUsuario().mostrarMisionesCompletadas());
        				} else {
        					System.out.println("Jugador no encontrado.");
        				}
        				continue;
        		}

            limpiarConsola(); //---------------------------------------------------------------------------
            
            // crear misiones

            Mision[] misiones = Mision.crearMisiones();

            agente.setVida(3);//ppara que se reinicie con sus 3 vidas tmb
            escribir("Bienvenido, agente " + agente.getNombre() + ".");

            //lore...

            escribir("Ha sido reclutado para la Operación Código Amarillo; su misión: "
                    + "\nInfiltrarse en el sistema operativo de los drones de desamblaje "
                    + "antes de que el virus los consuma.."
                    + "\nBuena suerte.");
            
            
            limpiarConsola(); //---------------------------------------------------------------------------
            
            boolean partidaPerdida = false;

            // recorrer misionesss-----
            
            

            for(int y = 0; y < misiones.length - 1 && !partidaPerdida; y++)
            {
            	 	Mision mision = misiones[y];
            	 	
            		if(agente.getPuntuacion().getPuntaje() >= 230 && agente.getXp() >= 100 && agente.getMisionesCompletadas().size() >= 3) { //add xp condition
            			mision = misiones[3];
                }
               

                escribir(mision.getLore());
                
                System.out.println("\n[ MISION " + mision.getNum()
                        + " : " + mision.getNombreMision() + " ]");
                
                
                System.out.println("\nDificultad: "
                        + mision.getDificultad());

                // Los intentos son POR MISION

                int intentosRestantes = mision.getIntentos();

				// recorrer preguntas---

				for (int u = 0; u < mision.getPreguntas().length; u++) {
					boolean correcta = false;

					// El mensaje y la pista se muestran UNA sola vez por pregunta

					System.out.println("\nMensaje " + (u + 1) + ": " + mision.getPreguntas()[u]);

					
					System.out.println("Pista: " + mision.getPistas()[u]);

					// para saber si la respuesta que de esta correcta mientras que el jugador aún
					// tenga intentos disponibles

					while (intentosRestantes > 0 && !correcta) {
						// Solo se repite el mensaje de intentos restantes

						System.out.println("\nIntentos restantes: " + intentosRestantes);

						System.out.print("Descifra el mensaje: ");

						String respuesta = in.nextLine().trim();

						// Compara la respuesta del usuario con la esperada sin importar espacios ni
						// mayusculas

						correcta = mision.getRespuestas()[u].replace(" ", "")
								.equalsIgnoreCase(respuesta.replace(" ", ""));

						// sumar o restar puntos

						String puntosObtenidos = agente.getPuntuacion().anadirPuntos(correcta, mision.getNum(), agente);

						//agente.setPuntos(a.getPuntuacion.getPuntaje());
						if (correcta) {
							limpiarConsola(); // ---------------------------------------------------------------------------

							System.out.println("Respuesta correcta!!");
						} else {
							// Aquí NO se limpia la consola, para que el mensaje siga visible

							intentosRestantes--;

							System.out.println("Respuesta incorrecta");
						}

						System.out.println("Puntos obtenidos: " + puntosObtenidos);

						System.out.println("Puntuacion total: " + agente.getPuntos());

						System.out.println("Experiencia: " + agente.getXp());

						System.out.println("Nivel: " + agente.getNivel());

					}

					// Si pierde todos los intentos de la mision

					if (intentosRestantes == 0) {
						System.out.println("\nMISION FALLIDA");

						System.out.println("El mensaje era: " + mision.getRespuestas()[u]);

						agente.setVida(0);

						partidaPerdida = gameover(agente);

						break;
					}
				}

				// Registrar la mision si no perdio

				if (!partidaPerdida) {
					mision.setMisionCompletada(true);

					// Se guarda la mision en el historial del jugador
					agente.registrarMision(mision.getNombreMision());
				}
				
				if(mision == misiones[3]) {
					break; //si el jugador ya completó las otras misiones, se acaba el ciclo. 
				}
			}

			// si el jugador llega hasta acá es porque no perdió antes.

			if (!partidaPerdida) {
				imprimirGanar();

				escribir("Operación Código Amarillo completada. " + "\nBien hecho, agente, " + agente.getNombre());
			}

			agente.toString();

			agente.mostrarMisionesCompletadas();

			// imprimir tabla de puntuación otros jugadores.

		} while (!juegoTerminado);

		in.close();// <- Nota para mí: checar para qué se debe cerrar el scanner xd

		System.out.println("¡Gracias por jugar!");

	}

	// -----------------------------------------------------------------------------------------------------------------
	// -----------------------------------------------------------------------------------------------------------------

	public static void imprimirGanar() {
		limpiarConsola();
		int cont = 0;

		while (cont < 200) {
			// Si los colores no se muestran, checken en window > preferences > run/debug >
			// console > ANSI SUPPORT y activen enable ANSI support

			escribirVictoria("\u001B[32m110001110010101000011");// No corran esto en la terminal de eclipsex'd (se ve
																// feo)

			cont++;
		}

		System.out.println("\u001B[0m");

	}

	/*
	 * Imprime CALLBACK PING indicando que el solver agarró poder sobre los drones
	 * que teníamos que hackear
	 */

	public static void imprimirGameover() {
		limpiarConsola();
		escribir("\u001B[33m://CALLBACK PING");

		escribir("\u001B[33m://CALLBACK PING");

		escribir("\u001B[33m://C̸̥͐ALL̶̰̀̋BAC̸͓̗̎K̵̮̂͜ ̸̡̭̔̓PIN̴̢͐́G");

		System.out.println("	\u001B[31m" + "\n[FATAL ERROR]");

		System.out.println("El agente ha muerto...");

		System.out.println("\u001B[0m");

	}

	/* Función de máquina de escribir, jeje */

	public static void escribir(String cadena) {
		for (int i = 0; i < cadena.length(); i++) {
			System.out.print(cadena.charAt(i));

			System.out.flush();

			try {
				Thread.sleep(50);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();

				break;
			}
		}

		System.out.println("");

	}

	public static void escribirVictoria(String cadena) {
		for (int i = 0; i < cadena.length(); i++) {
			System.out.print(cadena.charAt(i));

			System.out.flush();

			try {
				Thread.sleep(1);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();

				break;
			}
		}

	}

	/* Hace un salto y oculta los mensajes previos */
	public static void limpiarConsola() {
		try {
			Thread.sleep(550);
			System.out.print("\033[H\033[2J"); // <- solo funciona en la consola del dispositivo.
		} catch (InterruptedException e) {
			return;
		}
	}

	// método que checa si el usuario perdió o no

	public static boolean gameover(Jugador agente) {
		if (agente.getVida() <= 0) {
			imprimirGameover();

			return true;
		}

		return false;
	}

}