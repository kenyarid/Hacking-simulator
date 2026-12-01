package programa;

import java.util.Scanner;

public class DesafioMensaje {

	// Letras que el "virus" mete como interferencia en los mensajes
	private static final String RUIDO = "VRS";

	private int nivel;                // 1, 2 o 3
	private String titulo;
	private String dificultad;
	private String historia;
	private int intentosPorPregunta;
	private int desplazamiento;       // cuantas letras se mueve el Cesar

	private String[] originales;      // las respuestas correctas
	private String[] cifrados;        // lo que ve el jugador
	private String[] pistas;

	// Nivel 1 = 3 preguntas / 3 intentos
	// Nivel 2 = 2 preguntas / 2 intentos
	// Nivel 3 = 1 pregunta  / 1 intento
	public DesafioMensaje(int nivel) {
		if (nivel < 1) {
			nivel = 1;
		}
		if (nivel > 3) {
			nivel = 3;
		}
		this.nivel = nivel;

		String[] mensajes;
		int cantidad;

		switch (nivel) {
		case 1:
			titulo = "Encontrar a los drones de desamblaje";
			dificultad = "BAJA";
			historia = "Los drones de desamblaje estan escondidos dentro de la red.\n"
					+ "Escaneamos la red y recibimos mensajes sencillos. Descifralos para\n"
					+ "ubicar a los drones antes de que el virus los consuma.";
			intentosPorPregunta = 3;
			desplazamiento = 1;
			cantidad = 3;
			mensajes = new String[] { "ESCANEO DE RED COMPLETADO", "DRON DETECTADO EN LA RED",
					"PUERTO ABIERTO ENCONTRADO", "DIRECCION IP LOCALIZADA", "FIREWALL DESACTIVADO",
					"SERVIDOR DE DRONES ENCONTRADO" };
			break;

		case 2:
			titulo = "Infiltrarse en su sistema";
			dificultad = "MEDIA";
			historia = "Ya sabemos donde estan los drones. Ahora hay que infiltrarse en su sistema.\n"
					+ "La informacion viene cifrada y con interferencia del virus.";
			intentosPorPregunta = 2;
			desplazamiento = 2;
			cantidad = 2;
			mensajes = new String[] { "CONTRASENA DEL ADMIN ROBADA", "ACCESO REMOTO ESTABLECIDO",
					"CREDENCIALES COPIADAS", "CLAVE DE CIFRADO OBTENIDA", "USUARIO ADMIN VULNERADO",
					"SSH ABIERTO EN PUERTO 22" };
			break;

		default:
			titulo = "Lobotomia digital";
			dificultad = "CRITICA";
			historia = "Ultima barrera: el nucleo de los drones. Los datos estan cifrados DOS veces\n"
					+ "y llenos de ruido. Si lo logramos, la Operacion Codigo Amarillo esta completa.";
			intentosPorPregunta = 1;
			desplazamiento = 2;
			cantidad = 1;
			mensajes = new String[] { "VIRUS ELIMINADO DEL NUCLEO DEL DRON", "BACKDOOR CERRADA Y SISTEMA RESTAURADO",
					"MALWARE AISLADO EN CUARENTENA" };
			break;
		}

		originales = elegirMensajes(mensajes, cantidad);
		prepararCifrados();
	}

	// Escoge "cantidad" mensajes al azar, sin repetir
	private String[] elegirMensajes(String[] mensajes, int cantidad) {
		String[] elegidos = new String[cantidad];

		for (int i = 0; i < cantidad; i++) {
			String mensaje;
			boolean repetido;

			do {
				int posicion = (int) (Math.random() * mensajes.length);
				mensaje = mensajes[posicion];

				// revisamos si ya lo habiamos elegido
				repetido = false;
				for (int j = 0; j < i; j++) {
					if (elegidos[j].equals(mensaje)) {
						repetido = true;
					}
				}
			} while (repetido);

			elegidos[i] = mensaje;
		}
		return elegidos;
	}

	// Crea el mensaje cifrado y la pista de cada pregunta
	private void prepararCifrados() {
		cifrados = new String[originales.length];
		pistas = new String[originales.length];

		for (int i = 0; i < originales.length; i++) {
			String m = originales[i];

			switch (nivel) {
			case 1:
				if (i < 2) {
					cifrados[i] = invertir(m);
					pistas[i] = "El mensaje esta al reves. Leelo de atras hacia adelante.";
				} else {
					cifrados[i] = cifrarCesar(m, desplazamiento);
					pistas[i] = pistaCesar();
				}
				break;

			case 2:
				if (i == 0) {
					cifrados[i] = cifrarCesar(m, desplazamiento);
					pistas[i] = pistaCesar() + "\nLos numeros no cambian.";
				} else {
					cifrados[i] = meterRuido(m);
					pistas[i] = "El virus mete interferencia: quita todas las " + RUIDO
							+ " y lee lo que queda.";
				}
				break;

			default:
				cifrados[i] = meterRuido(cifrarCesar(m, desplazamiento));
				pistas[i] = "Paso 1: quita todas las " + RUIDO + ".\n" + pistaCesar();
				break;
			}
		}
	}

	//--------ARREGLO DE OBJETOS---------------

//	public static DesafioMensaje[] crearMisiones()
//	{
//	    DesafioMensaje mision1 = new DesafioMensaje(1);
//	    DesafioMensaje mision2 = new DesafioMensaje(2);
//	    DesafioMensaje mision3 = new DesafioMensaje(3);
//
//	    return new DesafioMensaje[] {mision1, mision2, mision3};
//	}

	// ---------- Formas de cifrar ----------

	// Escribe el mensaje al reves
	public static String invertir(String texto) {
		return new StringBuilder(texto).reverse().toString();
	}

	// Mueve cada letra "desplazamiento" lugares (numeros y simbolos no cambian)
	public static String cifrarCesar(String texto, int desplazamiento) {
		String resultado = "";
		for (int i = 0; i < texto.length(); i++) {
			char c = texto.charAt(i);
			if (c >= 'A' && c <= 'Z') {
				c = (char) ((c - 'A' + desplazamiento) % 26 + 'A');
			}
			resultado += c;
		}
		return resultado;
	}

	// Mete la interferencia (RUIDO) cada 3 caracteres y quita los espacios
	public static String meterRuido(String texto) {
		String limpio = texto.replace(" ", "");
		String resultado = "";
		for (int i = 0; i < limpio.length(); i++) {
			resultado += limpio.charAt(i);
			if ((i + 1) % 3 == 0 && i < limpio.length() - 1) {
				resultado += RUIDO;
			}
		}
		return resultado;
	}

	// Pista del Cesar con tabla: arriba la letra que ves, abajo la letra real
	private String pistaCesar() {
		String ves = "  Ves: ";
		String es = "  Es:  ";
		for (char letra = 'A'; letra <= 'Z'; letra++) {
			char cifrada = (char) ((letra - 'A' + desplazamiento) % 26 + 'A');
			ves += cifrada + " ";
			es += letra + " ";
		}
		return "Cada letra se movio " + desplazamiento + " lugar(es) adelante en el abecedario.\n"
				+ "Usa la tabla: busca la letra que ves y cambiala por la de abajo.\n"
				+ ves + "\n" + es;
	}

	// ---------- Jugar ----------

	// Regresa true si el jugador resolvio TODAS las preguntas de la mision.
	// La Puntuacion es la misma que crea el Main.
	public boolean jugar(Scanner sc, Jugador jugador, Puntuacion puntuacion) {
		System.out.println();
		System.out.println("=== MISION " + nivel + ": " + titulo.toUpperCase() + " ===");
		System.out.println("Dificultad: " + dificultad);
		simularCarga("Estableciendo conexion segura");
		System.out.println(historia);

		for (int i = 0; i < originales.length; i++) {
			System.out.println();
			System.out.println("ARCHIVO CAPTURADO " + (i + 1) + " de " + originales.length + ":");
			System.out.println(cifrados[i]);
			System.out.println("PISTA: " + pistas[i]);

			if (!resolverPregunta(sc, jugador, puntuacion, i)) {
				System.out.println("Nos detectaron! Conexion perdida. MISION FALLIDA.");
				return false;
			}
		}

		System.out.println();
		System.out.println("MISION COMPLETADA! Hackeo exitoso.");
		return true;
	}

	private boolean resolverPregunta(Scanner sc, Jugador jugador, Puntuacion puntuacion, int i) {
		int intentos = intentosPorPregunta;

		while (intentos > 0) {
			System.out.print("Descifra el mensaje (" + intentos + " intentos): ");
			String respuesta = sc.nextLine();

			boolean correcta = igual(respuesta, originales[i]);

			// Puntuacion suma o resta segun la mision
			String puntos = puntuacion.anadirPuntos(correcta, nivel);
			jugador.setPuntos(puntuacion.getPuntaje());

			if (correcta) {
				System.out.println("Descifrado: " + originales[i]);
				System.out.println(puntos + " puntos");
				return true;
			}

			System.out.println("Acceso denegado. " + puntos + " puntos");
			intentos--;
		}

		System.out.println("El mensaje era: " + originales[i]);
		return false;
	}

	// ---------- Ayudas ----------

	// Compara sin importar mayusculas ni espacios
	private boolean igual(String a, String b) {
		return a.replace(" ", "").equalsIgnoreCase(b.replace(" ", ""));
	}

	// Efecto de "cargando..."
	private void simularCarga(String texto) {
		System.out.print(texto);
		for (int i = 0; i < 3; i++) {
			try {
				Thread.sleep(400);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
			System.out.print(".");
		}
		System.out.println(" listo");
	}

	// ---------- Getters (por si Mision los necesita) ----------

	public int getNivel() { return nivel; }
	public String getTitulo() { return titulo; }
	public String getDificultad() { return dificultad; }
	public int getIntentos() { return intentosPorPregunta; }
	public String[] getCifrados() { return cifrados; }
	public String[] getPistas() { return pistas; }
	public String[] getOriginales() { return originales; }
}