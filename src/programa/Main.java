package programa;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Validaciones val = new Validaciones();
        ColaJugadores cola = new ColaJugadores();

        boolean juegoTerminado = false;
        
        do {
        		System.out.println("Hacking Simulator: Operación Código Amarillo");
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
        				if(cola.isEmpty()) {
        					System.out.println("Aún no hay jugadores registrados...");
        					break;
        				}
        				cola.mostrarClasificacion();
        				continue;
        			case 2:
        				System.out.println("Ingrese su nombre de usuario existente, agente: ");
        				String nombre = in.nextLine().trim();
        				NodoCola jugadorExistente = cola.buscar(nombre);
        				
        				if( jugadorExistente != null) {
        					agente = jugadorExistente.getUsuario();
        					break;
        				}
        				else {
        					System.out.println("Jugador no encontrado; creando nuevo usuario...");
        					agente = new Jugador(nombre);
        					cola.enqueue(agente);
        					break;
        				}
        				
        			case 3:
        				String nuevoNombre;
        				NodoCola nuevo;
        				System.out.println("Ingrese su nombre, agente: ");
        				do {
        					nuevoNombre = in.nextLine().trim();
        					if(nuevoNombre.length() == 0) {
        						//add message
        						break;
        					}
        					
        					if(cola.buscar(nuevoNombre) != null) {
        						System.out.println("Ese nombre de usuario ya está en uso; intente nuevamente... ");
            					continue; 
            				}
        					break;
        					
        				}while(true);
        				
        				agente = new Jugador(nuevoNombre);
        	            cola.enqueue(agente);
        				break; 

        			case 4:
        				if(cola.isEmpty()) {
        					System.out.println("Aún no hay jugadores registrados...");
        					break;
        				}
        				System.out.println("Nombre del jugador: ");
        				String nombreConsulta = in.nextLine().trim();
        				NodoCola nodoConsulta = cola.buscar(nombreConsulta);

        				if(nodoConsulta != null) {
        					nodoConsulta.getUsuario().mostrarMisionesCompletadas();
        				} else {
        					System.out.println("Jugador no encontrado.");
        				}
        				continue;
        		}

            limpiarConsola(); //---------------------------------------------------------------------------
            
            // crear misiones

            Mision[] misiones = Mision.crearMisiones();

            Puntuacion puntuacion = new Puntuacion();

            agente.setPuntos(0);// acda que comience una partida comienza en 0

            escribir("Bienvenido, agente " + agente.getNombre() + ".");

            //lore...

            escribir("Ha sido reclutado para la Operación Código Amarillo; su misión: "
                    + "\nInfiltrarse en el sistema operativo de los drones de desamblaje "
                    + "antes de que el virus los consuma.."
                    + "\nBuena suerte.");
            
            
            limpiarConsola(); //---------------------------------------------------------------------------
            
            boolean partidaPerdida = false;

            // recorrer misionesss-----

            for(int y = 0; y < misiones.length && !partidaPerdida; y++)
            {
                Mision mision = misiones[y];

                System.out.println("\n[ MISION " + mision.getNum()
                        + " : " + mision.getNombreMision() + " ]");

                System.out.println("\nDificultad: "
                        + mision.getDificultad());

                // Los intentos son POR MISION

                int intentosRestantes = mision.getIntentos();

                // recorrer preguntas---

                for(int u = 0; u < mision.getPreguntas().length; u++)
                {
                    boolean correcta = false;

                    // El mensaje y la pista se muestran UNA sola vez por pregunta

                    System.out.println("\nMensaje " + (u + 1) + ": "
                            + mision.getPreguntas()[u]);

                    System.out.println("Pista: "
                            + mision.getPistas()[u]);

                    // para saber si la respuesta que de esta correcta mientras que el jugador aún tenga intentos disponibles

                    while(intentosRestantes > 0 && !correcta)
                    {
                        // Solo se repite el mensaje de intentos restantes

                        System.out.println("\nIntentos restantes: "
                                + intentosRestantes);

                        System.out.print("Descifra el mensaje: ");

                        String respuesta = in.nextLine().trim();

                        // Compara la respuesta del usuario con la esperada sin importar espacios ni mayusculas

                        correcta = mision.getRespuestas()[u].replace(" ", "")
                                .equalsIgnoreCase(respuesta.replace(" ", ""));

                     // sumar o restar puntos

                        String puntosObtenidos = puntuacion.anadirPuntos(correcta, mision.getNum());

                        // actualizar los puntos

                        agente.setPuntos(puntuacion.getPuntaje());

                        if(correcta)
                        {
                            limpiarConsola(); //---------------------------------------------------------------------------

                            System.out.println("Respuesta correcta!!");
                        }
                        else
                        {
                            // Aquí NO se limpia la consola, para que el mensaje siga visible

                            intentosRestantes--;

                            System.out.println("Respuesta incorrecta");
                        }

                        System.out.println("Puntos obtenidos: "
                                + puntosObtenidos);

                        System.out.println("Puntuacion total: "
                                + agente.getPuntos());
                        
                        
                    } 

                    // Si pierde todos los intentos de la mision

                    if(intentosRestantes == 0)
                    {
                        System.out.println("\nMISION FALLIDA");

                        System.out.println("El mensaje era: "
                                + mision.getRespuestas()[u]);

                        // El jugador muere inmediatamente

                        agente.setVida(0);

                        partidaPerdida = gameover(agente);

                        break;
                    }
                }

                // Registrar la mision si no perdio

                if(!partidaPerdida)
                {
                    mision.setMisionCompletada(true);

                    // Se guarda la mision en el historial del jugador
                    agente.registrarMision(mision.getNombreMision());
                }
            }

            //si el jugador llega hasta acá es porque no perdió antes.

            if(!partidaPerdida)
            {
                imprimirGanar();

                escribir("Operación Código Amarillo completada. "
                        + "\nBien hecho, agente, "+agente.getNombre());
            }

            agente.mostrarPerfil();

            agente.mostrarMisionesCompletadas();

            //imprimir tabla de puntuación otros jugadores.

        }while(!juegoTerminado);

        in.close();//<- Nota para mí: checar para qué se debe cerrar el scanner xd
        
        System.out.println("¡Gracias por jugar!");

    }
    
    
    //-----------------------------------------------------------------------------------------------------------------
    //-----------------------------------------------------------------------------------------------------------------
    

    public static void imprimirGanar()
    {
    		limpiarConsola();
        int cont = 0;

        while(cont < 200)
        {
            //Si los colores no se muestran, checken en window > preferences > run/debug > console > ANSI SUPPORT y activen enable ANSI support

            escribirVictoria("\u001B[32m110001110010101000011");//No corran esto en la terminal de eclipsex'd (se ve feo)

            cont++;
        }

        System.out.println("\u001B[0m");

    }


    /*Imprime CALLBACK PING indicando que el solver agarró poder sobre los drones que teníamos que hackear*/

    public static void imprimirGameover()
    {
    		limpiarConsola();
        escribir("\u001B[33m://CALLBACK PING");

        escribir("\u001B[33m://CALLBACK PING");

        escribir("\u001B[33m://C̸̥͐ALL̶̰̀̋BAC̸͓̗̎K̵̮̂͜ ̸̡̭̔̓PIN̴̢͐́G");

        System.out.println("	\u001B[31m"
        					 + "\n[FATAL ERROR]");

        System.out.println("El agente ha muerto...");

        System.out.println("\u001B[0m");

    }


    /*Función de máquina de escribir, jeje*/

    public static void escribir(String cadena)
    {
        for(int i = 0; i < cadena.length(); i++)
        {
            System.out.print(cadena.charAt(i));

            System.out.flush();

            try
            {
                Thread.sleep(50);
            }
            catch(InterruptedException e)
            {
                Thread.currentThread().interrupt();

                break;
            }
        }

        System.out.println("");

    }
    
    public static void escribirVictoria(String cadena)
    {
        for(int i = 0; i < cadena.length(); i++)
        {
            System.out.print(cadena.charAt(i));

            System.out.flush();

            try
            {
                Thread.sleep(1);
            }
            catch(InterruptedException e)
            {
                Thread.currentThread().interrupt();

                break;
            }
        }

    }
    /*Hace un salto y oculta los mensajes previos*/
    public static void limpiarConsola() {
    		try {
    			Thread.sleep(550);
    			System.out.print("\033[H\033[2J"); //<-  solo funciona en la consola del dispositivo.
    		}
    		catch(InterruptedException e){
    			return;
    		}
    }

    //método que checa si el usuario perdió o no

    public static boolean gameover(Jugador agente)
    {
        if(agente.getVida() <= 0)
        {
            imprimirGameover();

            return true;
        }

        return false;
    }

}