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
	private String lore;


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
	
	public String getLore() {
		return lore;
	}

	public void setLore(String lore, int pos) {
		if(pos > lore.length() || pos < 0) {
			return;
		}
		this.lore = lore;
	}
	

	// constructoress----


	public Mision(int numMision, String NombreMision, String dificultad,
			int intentos, String[] preguntas, String[] respuestas,
			String[] pistas, String lore) {

		this.numMision = numMision;
		this.NombreMision = NombreMision;
		this.dificultad = dificultad;
		this.intentos = intentos;
		this.preguntas = preguntas;
		this.respuestas = respuestas;
		this.pistas = pistas;
		this.misionCompletada = false;
		this.lore = lore;

	}
	

	//------------------- MISIONES PREDETERMINADAS----------------------------------

	// Los mensajes, cifrados y pistas los genera las clases DesafioMensaje y DesafioContrasena.
	// Cada vez que se llama a crearMisiones() salen mensajes distintos.
	// Los intentos son POR MISION (3, 2 y 1).
	// Los puntos los maneja la clase Puntuacion (30, 50 y 70 por pregunta, -10 si falla).

	public static Mision[] crearMisiones() 
	{
		String[] arregloLore = {"El sol ha salido... tal vez es eso, o la escarcha que comienza a caer sobre tu cabeza que te levanta. "
				+ "Tras una noche larga, te encuentras preparado para infiltrarte en las instalaciones de JC Jensen, un edificio abandonado pero patrullado por los soldados zombies que no dudarán"
				+ "a tomar un bocado de ti. Esperas que la luz los ahuyente, de todos modos, se rumorea que son alergicos al sol... como si los vampiros humanos no fueran suficientemente descabellados...", 
				"Después de vagar por un par de horas dentro del edificio, encuentras lo que parece ser un computador de los años 90, está intacto, salvo por el polvo que no ha dudado en dejar su marca, claro."
				+ "Lo abres, pero antes de que puedas infiltrarte en el sistema operativo de la mente colmena, se activa una señal 'SISTEMA DE SEGURIDAD ACTIVADO'.",
				"...\nHas logrado entrar, pero... ¿a qué costo? \n Escuchas pasos que se acercan lentamente,... Es momento de acabar con ellos- \n¡YA! ",
				"\nParece que ha sido engañado... Necesitamos el nombre de usuario del administrador y su contraseña para realmente acabar con la amenaza."};
		
		DesafioMensaje desafio1 = new DesafioMensaje(1);
		DesafioContrasena desafio2 = new DesafioContrasena(2);
		DesafioMensaje desafio3 = new DesafioMensaje(3);
		
		//------------------------------------
		
		DesafioContrasena nivelSecreto = new DesafioContrasena(4);
		DesafioMensaje nivelSecreto2 = new DesafioMensaje(4);
		
		// ------------- MISION 1-------------

		Mision mision1 = new Mision(1, "ENTRAR A LAS INSTALACIONES DE LA EMPRESA", "Fácil", 3,
				desafio1.getCifrados(),
				desafio1.getOriginales(),
				desafio1.getPistas(),
				arregloLore[0]);


		// ------------- MISION 2-------------

		Mision mision2 = new Mision(2, "OBTENER CONTRASEÑAS PARA DESACTIVAR SISTEMA DE SEGURIDAD", "Medio", 2,
				desafio2.getElMensaje(),
				desafio2.getLaRespuesta(),
				desafio2.getPistas(), 
				arregloLore[1]);


		// ------------- MISION 3-------------

		Mision mision3 = new Mision(3, "LOBOTOMÍA DIGITAL", "Difícil", 1,
				desafio3.getCifrados(),
				desafio3.getOriginales(),
				desafio3.getPistas(), 
				arregloLore[2]);
		
		// ------------- MISION SECRETA -------------
		
		String[] arregloMensajes = mezclarArreglo( nivelSecreto2.getCifrados(), nivelSecreto.getElMensaje());
		String[] arregloRespuestas = mezclarArreglo( nivelSecreto2.getOriginales(), nivelSecreto.getLaRespuesta());
		String[] arregloPistas = mezclarArreglo(nivelSecreto2.getPistas(), nivelSecreto.getPistas()); // creo que en mensaje no tiene nada
		
		Mision mision4 = new Mision(4, "CAMBIO DE ADMIN", "Muy Difícil", 1,
				arregloMensajes,
				arregloRespuestas,
				arregloPistas, 
				arregloLore[3]);


		return new Mision[] {mision1, mision2, mision3, mision4};

	}
	
	//Método para llenar un arreglo con datos de dos arreglos distintos:
	public static String[] mezclarArreglo(String[] arreglo1, String[] arreglo2) {
		int arregloLength = arreglo2.length + arreglo1.length;
		
		String[] arreglo = new String[arregloLength];
		int auxiliar = 0; 
		/*Si i es menor que la longitud del primer arreglo,agrega valores de ese, si no, 
		 * con auxiliar recorre el otro para obtener sus valores*/
		for(int i = 0; i < arreglo.length; i++) {
			if(i < arreglo1.length) {
				arreglo[i] = arreglo1[i];
				continue;
			}
			arreglo[i] = arreglo2[auxiliar];
			auxiliar++;
		}
		
		return arreglo;
	}
	
	

}