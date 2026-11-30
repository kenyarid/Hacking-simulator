package programa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class DesafioMensaje {

	private static final String RUIDO = "UABCS";

	// Desplazamientos del Cesar por nivel (mas bajo = mas facil) 
	private static final int DESP_NIVEL_1 = 1;
	private static final int DESP_NIVEL_2 = 2;
	private static final int DESP_NIVEL_3 = 2;

	private int nivel;
	private String titulo;
	private String dificultad;
	private String historia;
	private int puntosPorPregunta;
	private int intentosPorPregunta;
	private String[] originales; // los mensajes reales (las respuestas)
	private String[] cifrados; // lo que ve el jugador
	private String[] pistas;

	// nivel: 1, 2 o 3
	// Nivel 1 = 3 preguntas / 3 intentos, nivel 2 = 2 preguntas / 2 intentos, nivel 3 = 1 pregunta / 1 intento
	public DesafioMensaje(int nivel) {
		if (nivel < 1) {
			nivel = 1;
		}
		if (nivel > 3) {
			nivel = 3;
		}
		this.nivel = nivel;

		String[] pool;
		int cantidad;

		switch (this.nivel) {
		case 1:
			titulo = "Infiltracion";
			dificultad = "BAJA";
			historia = "Estamos dentro de la red de la UABCS (todo es una simulacion educativa).\n"
					+ "El servidor nos manda datos, pero estan escritos de forma muy simple.";
			puntosPorPregunta = 100;
			intentosPorPregunta = 3;
			cantidad = 3;
			pool = new String[] { "SERVIDOR DE LA UABCS ENCONTRADO", "FIREWALL DESACTIVADO",
					"USUARIO ADMIN DETECTADO", "PUERTO ABIERTO EN LA RED", "BASE DE DATOS LOCALIZADA",
					"ARCHIVO DE CALIFICACIONES ENCONTRADO" };
			break;

		case 2:
			titulo = "Robo de credenciales";
			dificultad = "MEDIA";
			historia = "Pasamos el primer filtro. Ahora vamos por las credenciales y los datos\n"
					+ "de las personas de la UABCS. La informacion viene cifrada y con interferencia.";
			puntosPorPregunta = 100;
			intentosPorPregunta = 2;
			cantidad = 2;
			pool = new String[] { "CLAVE DEL ADMIN ES LAPAZ2026", "CORREO DEL RECTOR COPIADO",
					"LISTA DE ALUMNOS DESCARGADA", "CONTRASENA DE DOCENTE ROBADA",
					"HISTORIAL ACADEMICO EXPUESTO" };
			break;

		default:
			titulo = "Codigo Rojo";
			dificultad = "CRITICA";
			historia = "Ultima barrera: el servidor central. Los datos estan cifrados DOS veces\n"
					+ "y llenos de ruido. Si lo logramos, la operacion Codigo Rojo esta completa.";
			puntosPorPregunta = 100;
			intentosPorPregunta = 1;
			cantidad = 1;
			pool = new String[] { "EXPEDIENTES COPIADOS EL 1/11/26", "SERVIDOR CENTRAL HACKEADO EL 1/11/26",
					"OPERACION CODIGO ROJO COMPLETADA EL 1/11/26" };
			break;
		}

		originales = elegirVarios(pool, cantidad);
		cifrados = new String[cantidad];
		pistas = new String[cantidad];

		for (int i = 0; i < cantidad; i++) {
			String m = originales[i];

			if (this.nivel == 1) {
				if (i < 2) {
					cifrados[i] = invertir(m);
					pistas[i] = "El mensaje esta al reves. Leelo de atras hacia adelante.";
				} else {
					cifrados[i] = cifrarCesar(m, DESP_NIVEL_1);
					pistas[i] = pistaCesar(DESP_NIVEL_1);
				}
			} else if (this.nivel == 2) {
				if (i == 0) {
					cifrados[i] = cifrarCesar(m, DESP_NIVEL_2);
					pistas[i] = pistaCesar(DESP_NIVEL_2) + "\nLos numeros no cambian.";
				} else {
					cifrados[i] = meterRuido(m);
					pistas[i] = "Hay interferencia: quita todas las UABCS y lee lo que queda.";
				}
			} else {
				cifrados[i] = meterRuido(cifrarCesar(m, DESP_NIVEL_3));
				pistas[i] = "Paso 1: quita todas las UABCS.\n" + pistaCesar(DESP_NIVEL_3)
						+ "\nLos numeros y diagonales no cambian.";
			}
		}
	}

	// ---------- Formas de cifrar ----------

	// Escribe el mensaje al reves
	public static String invertir(String texto) {
		return new StringBuilder(texto).reverse().toString();
	}

	// Mueve cada letra "desplazamiento" lugares (numeros y simbolos no cambian)
	public static String cifrarCesar(String texto, int desplazamiento) {
		StringBuilder resultado = new StringBuilder();
		for (int i = 0; i < texto.length(); i++) {
			char c = texto.charAt(i);
			if (c >= 'A' && c <= 'Z') {
				resultado.append((char) ((c - 'A' + desplazamiento) % 26 + 'A'));
			} else {
				resultado.append(c);
			}
		}
		return resultado.toString();
	}

	// Mete las siglas UABCS cada 3 caracteres (quita los espacios)
	public static String meterRuido(String texto) {
		String limpio = texto.replace(" ", "");
		StringBuilder resultado = new StringBuilder();
		for (int i = 0; i < limpio.length(); i++) {
			resultado.append(limpio.charAt(i));
			if ((i + 1) % 3 == 0 && i < limpio.length() - 1) {
				resultado.append(RUIDO);
			}
		}
		return resultado.toString();
	}

	// Pista del Cesar con tabla de ayuda: arriba la letra que ves, abajo la letra real
	private static String pistaCesar(int desplazamiento) {
		StringBuilder ves = new StringBuilder("  Ves: ");
		StringBuilder es = new StringBuilder("  Es:  ");
		for (char letra = 'A'; letra <= 'Z'; letra++) {
			char cifrada = (char) ((letra - 'A' + desplazamiento) % 26 + 'A');
			ves.append(cifrada).append(' ');
			es.append(letra).append(' ');
		}
		return "Cada letra se movio " + desplazamiento + " lugar(es) adelante en el abecedario.\n"
				+ "Usa la tabla: busca la letra que ves y cambiala por la de abajo.\n"
				+ ves + "\n" + es;
	}

	// ---------- Jugar ----------

	// Regresa true si el jugador resolvio TODAS las preguntas de la mision
	public boolean jugar(Scanner sc, Jugador jugador) {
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

			if (!resolverPregunta(sc, jugador, i)) {
				System.out.println("Nos detectaron! Conexion perdida. MISION FALLIDA.");
				return false;
			}
		}

		System.out.println();
		System.out.println("MISION COMPLETADA! Hackeo exitoso.");
		jugador.registrarMision("Nivel " + nivel + " - " + titulo);
		return true;
	}

	private boolean resolverPregunta(Scanner sc, Jugador jugador, int i) {
		int intentos = intentosPorPregunta;

		while (intentos > 0) {
			System.out.print("Descifra el mensaje (" + intentos + " intentos): ");
			String respuesta = sc.nextLine();

			if (igual(respuesta, originales[i])) {
				System.out.println("Descifrado: " + originales[i]);
				System.out.println("+" + puntosPorPregunta + " puntos");
				jugador.sumarPuntos(puntosPorPregunta);
				jugador.ganarExperiencia(puntosPorPregunta * 2);
				return true;
			}

			intentos--;
			System.out.println("Acceso denegado.");
		}

		System.out.println("El mensaje era: " + originales[i]);
		return false;
	}

	// ---------- Ayudas ----------

	// Compara sin importar mayusculas ni espacios
	private boolean igual(String a, String b) {
		return a.replace(" ", "").equalsIgnoreCase(b.replace(" ", ""));
	}

	// Escoge mensajes al azar sin repetir
	private String[] elegirVarios(String[] pool, int cantidad) {
		ArrayList<String> lista = new ArrayList<String>(Arrays.asList(pool));
		Collections.shuffle(lista);
		String[] resultado = new String[cantidad];
		for (int i = 0; i < cantidad; i++) {
			resultado[i] = lista.get(i);
		}
		return resultado;
	}

	// Efecto de "cargando..." para que se sienta mas real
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

	public int getNivel() { return nivel; }
	public String getTitulo() { return titulo; }
	public int getTotalPreguntas() { return originales.length; }
}