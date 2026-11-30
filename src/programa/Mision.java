package programa;

public class Mision {

	private String NombreMision;
	private String dificultad;
	private int intentos;
	private int numMision;// saber el numero de mision
	private boolean misionCompletada;

	// -- PARA LAS MISIONES--

	private String[] preguntas;
	private String[] respuestas;
	private String[] pistas;


	// GETTERS & SETTERS ---------------------

	public String getNombreMision() {
		return NombreMision;
	}

	public void setNombreMision(String nombreMision) {
		NombreMision = nombreMision;
	}

	public String getDificultad() {
		return dificultad;
	}

	public void setDificultad(String dificultad) {
		this.dificultad = dificultad;
	}

	public int getIntentos() {
		return intentos;
	}

	public void setIntentos(int intentos) {
		this.intentos = intentos;
	}

	public int getNum() {
		return numMision;
	}

	public void setNum(int numMision) {
		this.numMision = numMision;
	}

	public boolean isMisionCompletada() {
		return misionCompletada;
	}

	public void setMisionCompletada(boolean misionCompletada) {
		this.misionCompletada = misionCompletada;
	}

	public String[] getPreguntas() {
		return preguntas;
	}

	public void setPreguntas(String[] preguntas) {
		this.preguntas = preguntas;
	}

	public String[] getRespuestas() {
		return respuestas;
	}

	public void setRespuestas(String[] respuestas) {
		this.respuestas = respuestas;
	}

	public String[] getPistas() {
		return pistas;
	}

	public void setPistas(String[] pistas) {
		this.pistas = pistas;
	}


	// constructoress----

	public Mision(int numMision, String NombreMision, String dificultad,
			int intentos, String[] preguntas, String[] respuestas,
			String[] pistas) {

		this.numMision = numMision;
		this.NombreMision = NombreMision;
		this.dificultad = dificultad;
		this.intentos = intentos;
		this.preguntas = preguntas;
		this.respuestas = respuestas;
		this.pistas = pistas;
		this.misionCompletada = false;

	}


	//------------------- MISIONES PREDETERMINADAS----------------------------------

	// 3 preguntas - tres inentos por pregunta
	// serán 30 por pregunta y si se equivoca será menos 10 pts

	// MISION 1

	public static Mision[] crearMisiones()
	{

		// ------------- MISION 1-------------

		Mision mision1 = new Mision(1, "ENCONTRAR A LOS DRONES DE DESAMBLAJE", "Fácil", 3,

				new String[] {
						DesafioMensaje.invertir("SERVIDOR DE LA UABCS ENCONTRADO"),
						DesafioMensaje.invertir("FIREWALL DESACTIVADO"),
						DesafioMensaje.cifrarCesar("USUARIO ADMIN DETECTADO", 1)
				},

				new String[] {
						"SERVIDOR DE LA UABCS ENCONTRADO",
						"FIREWALL DESACTIVADO",
						"USUARIO ADMIN DETECTADO"
				},

				new String[] {
						"El mensaje esta al reves. Leelo de atras hacia adelante.",
						"El mensaje esta al reves. Leelo de atras hacia adelante.",
						"Cada letra se movio un lugar adelante en el abecedario."
				});


		// ------------- MISION 2-------------

		Mision mision2 = new Mision(2, "INFILTRARSE EN SU SISTEMA", "Medio", 2,

				new String[] {
						DesafioMensaje.cifrarCesar("CLAVE DEL ADMIN ES LAPAZ2026", 2),
						DesafioMensaje.meterRuido("LISTA DE ALUMNOS DESCARGADA")
				},

				new String[] {
						"CLAVE DEL ADMIN ES LAPAZ2026",
						"LISTA DE ALUMNOS DESCARGADA"
				},

				new String[] {
						"Cada letra se movio dos lugares adelante. Los numeros no cambian.",
						"Hay interferencia: quita todas las UABCS y lee lo que queda."
				});


		// ------------- MISION 3-------------

		Mision mision3 = new Mision(3, "LOBOTOMÍA DIGITAL", "Difícil", 1,

				new String[] {
						DesafioMensaje.meterRuido(
								DesafioMensaje.cifrarCesar(
										"OPERACION CODIGO ROJO COMPLETADA EL 1/11/26", 2))
				},

				new String[] {
						"OPERACION CODIGO ROJO COMPLETADA EL 1/11/26"
				},

				new String[] {
						"Paso 1: quita todas las UABCS.\n"
						+ "Paso 2: retrocede cada letra dos lugares en el abecedario.\n"
						+ "Los numeros y diagonales no cambian."
				});


		return new Mision[] {mision1, mision2, mision3};

	}

}