package programa;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        boolean juegoTerminado = false;

        do {

            Jugador agente = new Jugador();

            //Introducción al juego:

            System.out.println("Ingrese su nombre, agente: ");

            agente.setNombre(in.nextLine().trim());

            // crear misiones

            Mision[] misiones = Mision.crearMisiones();

            Puntuacion puntuacion = new Puntuacion();

            agente.setPuntos(0);// acda que comience una partida comienza en 0

            escribir("Bienvenido, agente " + agente.getNombre() + ".");

            //lore...

            escribir("Ha sido reclutado para la Operación Código Rojo; su misión: "
                    + "Infiltrarse en el sistema operativo de los drones de desamblaje "
                    + "antes de que el virus los consuma...");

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

                    // para saber si la respuesta que de esta correcta

                    while(intentosRestantes > 0 && !correcta)
                    {
                        System.out.println("\nIntentos restantes: "
                                + intentosRestantes);

                        System.out.println("\nMensaje " + (u + 1) + ": "
                                + mision.getPreguntas()[u]);

                        System.out.println("Pista: "
                                + mision.getPistas()[u]);

                        System.out.print("Descifra el mensaje: ");

                        String respuesta = in.nextLine().trim();

                        // Comparar sin importar espacios ni mayusculas

                        correcta = mision.getRespuestas()[u].replace(" ", "")
                                .equalsIgnoreCase(respuesta.replace(" ", ""));

                        // sumar o restar puntos

                     // sumar o restar puntos

                        String puntosObtenidos = puntuacion.anadirPuntos(correcta, mision.getNum());

                        // actualizar los puntos

                        agente.setPuntos(puntuacion.getPuntaje());

                        if(correcta)
                        {
                            System.out.println("Respuesta correcta!!");

                            System.out.println("Mensaje descifrado: "
                                    + mision.getRespuestas()[u]);

                            // sumar puntso
                        }
                        else
                        {
                            intentosRestantes--;

                            System.out.println("Respuesta incorrecta");

                            //descontar puntos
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

                    agente.registrarMision(mision.getNombreMision());

                    System.out.println("\nMISION COMPLETADA!!");
                }
            }

            //si el jugador llega hasta acá es porque no perdió antes.

            if(!partidaPerdida)
            {
                imprimirGanar();

                escribir("Operación Código Rojo completada. "
                        + "Bien hecho, agente.");
            }

            agente.mostrarPerfil();

            agente.mostrarMisionesCompletadas();

            //imprimir tabla de puntuación otros jugadores.


            System.out.println("\n¿Desea intentar nuevamente?"
                    + "\n1- Sí"
                    + "\n2- No");

            int continuar = in.nextInt();

            in.nextLine();

            if(continuar == 2)
            {
                juegoTerminado = true;
            }

        }while(!juegoTerminado);

        in.close();

    }


    //Si decidimos hacerlo competitivo; añadir clase para comparar quién tiene mayor puntaje.

    public static void imprimirGanar()
    {
        int cont = 0;

        while(cont < 50)
        {
            //Si los colores no se muestran, checken en window > preferences > run/debug > console > ANSI SUPPORT y activen enable ANSI support

            System.out.println("\u001B[32m110001110010101000011");//Aquí faltaría hacer la impresión más dinámica

            cont++;
        }

        System.out.println("\u001B[0m");

    }


    /*Imprime CALLBACK PING indicando que el solver agarró poder sobre los drones que teníamos que hackear*/

    public static void imprimirGameover()
    {
        escribir("\u001B[33m://CALLBACK PING");

        escribir("\u001B[33m://CALLBACK PING");

        escribir("\u001B[33m://C̸̥͐ALL̶̰̀̋BAC̸͓̗̎K̵̮̂͜ ̸̡̭̔̓PIN̴̢͐́G");

        System.out.println("\n[FATAL ERROR]");

        System.out.println("El agente ha muerto.");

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