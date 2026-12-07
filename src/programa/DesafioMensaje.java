package programa;

public class DesafioMensaje {

	private int nivel;
	private int desplazamiento; // cuantos lugares se mueve cada letra en el Cesar
	private String ruido = "SLVR"; // letras que el virus/solver mete como interferencia

	private String[] originales; // las respuestas correctas
	private String[] cifrados;   // lo que ve el jugador
	private String[] pistas;

	// Nivel 1 = 3 preguntas, nivel 3 = 1 pregunta
	public DesafioMensaje(int nivel) {
		this.nivel = nivel;
		String[] mensajes;

		if (nivel == 1) {
			desplazamiento = 1;
			originales = new String[3];
			mensajes = new String[] { "COMPUERTA LOCALIZADA", "DRON ESQUIVADO",
					"ANALISIS DE PERIMETRO", "PROTECCION CONTRA EL ACIDO ADQUIRIDA", "FIREWALL DESACTIVADO",
					"SERVIDOR DE DRONES ENCONTRADO" };
		
		} else if(nivel == 3){
			desplazamiento = 2;
			originales = new String[1];
			mensajes = new String[] { "ACTIVANDO EL PATCH",
					"VERIFICACION DE DOS PASOS ACTIVADA", "MALWARE AISLADO EN CUARENTENA" };
		}
		else {//Nivel secreto
				//Hay que cambiar que actualmente se reinician los puntos en un archivo.
			desplazamiento = 2;
			originales = new String[1];
			mensajes = new String[] { "USUARIO DARKXWOLF17"}; //Solo le puse un mensaje por el lore, xd
			
		}

		// Elejimos un punto de inicio al azar y tomamos los mensajes seguidos.
		// Así nunca se repite ninguno y cada partida cambia.
		int inicio = (int) (Math.random() * mensajes.length);
		for (int i = 0; i < originales.length; i++) {
			originales[i] = mensajes[(inicio + i) % mensajes.length];
		}

		// Escondemos cada mensaje según el nivel
		cifrados = new String[originales.length];
		pistas = new String[originales.length];

		for (int i = 0; i < originales.length; i++) {
			String m = originales[i];

			if (nivel == 1) {
				if (i < 2) {
					cifrados[i] = invertir(m);
					pistas[i] = "El mensaje esta al revés. Leelo de atrás hacia adelante.";
				} else {
					cifrados[i] = cifrarCesar(m);
					pistas[i] = pistaCesar();
				}
			} else if (nivel == 2) {
				if (i == 0) {
					cifrados[i] = cifrarCesar(m);
					pistas[i] = pistaCesar();
				} else {
					cifrados[i] = meterRuido(m);
					pistas[i] = "El virus mete interferencia: quita todas las " + ruido + " y lee lo que queda.";
				}
			} else {
				cifrados[i] = meterRuido(cifrarCesar(m));
				pistas[i] = "Paso 1: quita todas las " + ruido + ". Paso 2: " + pistaCesar();
			}
		}
	}

	// Escribe el mensaje al reves (recorre las letras de atras hacia adelante)
	private String invertir(String texto) {
		String resultado = "";
		for (int i = texto.length() - 1; i >= 0; i--) {
			resultado += texto.charAt(i);
		}
		return resultado;
	}

	// Mueve cada letra "desplazamiento" lugares en el abecedario
	private String cifrarCesar(String texto) {
		String abecedario = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String resultado = "";

		for (int i = 0; i < texto.length(); i++) {
			char letra = texto.charAt(i);
			int posicion = abecedario.indexOf(letra); // -1 si no es letra (numero o espacio)

			if (posicion != -1) {
				// % 26 hace que despues de la Z regrese a la A
				letra = abecedario.charAt((posicion + desplazamiento) % 26);
			}
			resultado += letra;
		}
		return resultado;
	}

	// Quita los espacios y mete el ruido cada 3 letras
	private String meterRuido(String texto) {
		String limpio = texto.replace(" ", "");
		String resultado = "";

		for (int i = 0; i < limpio.length(); i++) {
			resultado += limpio.charAt(i);
			if ((i + 1) % 3 == 0 && i < limpio.length() - 1) {
				resultado += ruido;
			}
		}
		return resultado;
	}

	private String pistaCesar() {
		String abecedario = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String ves = "Ves: ";
		String es = "Es:  ";

		for (int i = 0; i < 26; i++) {
			ves += abecedario.charAt((i + desplazamiento) % 26) + " ";
			es += abecedario.charAt(i) + " ";
		}

		return "Cada letra se movio " + desplazamiento + " lugar(es) adelante en el abecedario.\n"
				+ "Usa la tabla: busca la letra que ves y cambiala por la de abajo.\n"
				+ ves + "\n" + es;
	}

	// Getters: Mision los usa para leer los datos
	public String[] getOriginales() { return originales; }
	public String[] getCifrados() { return cifrados; }
	public String[] getPistas() { return pistas; }
}