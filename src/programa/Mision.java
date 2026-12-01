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

	// Los mensajes, cifrados y pistas los genera la clase DesafioMensaje.
	// Cada vez que se llama a crearMisiones() salen mensajes distintos.
	// Los intentos son POR MISION (3, 2 y 1).
	// Los puntos los maneja la clase Puntuacion (30, 50 y 70 por pregunta, -10 si falla).

	public static Mision[] crearMisiones()
	{
		DesafioMensaje desafio1 = new DesafioMensaje(1);
		DesafioMensaje desafio2 = new DesafioMensaje(2);
		DesafioMensaje desafio3 = new DesafioMensaje(3);

		// ------------- MISION 1-------------

		Mision mision1 = new Mision(1, "ENCONTRAR A LOS DRONES DE DESAMBLAJE", "Fácil", 3,
				desafio1.getCifrados(),
				desafio1.getOriginales(),
				desafio1.getPistas());


		// ------------- MISION 2-------------

		Mision mision2 = new Mision(2, "INFILTRARSE EN SU SISTEMA", "Medio", 2,
				desafio2.getCifrados(),
				desafio2.getOriginales(),
				desafio2.getPistas());


		// ------------- MISION 3-------------

		Mision mision3 = new Mision(3, "LOBOTOMÍA DIGITAL", "Difícil", 1,
				desafio3.getCifrados(),
				desafio3.getOriginales(),
				desafio3.getPistas());


		return new Mision[] {mision1, mision2, mision3};

	}

}