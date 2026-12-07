package programa;


public class ColaJugadores {
	private NodoCola frente;
	private NodoCola ultimo;
	
	public ColaJugadores() {
		frente = null;
		ultimo = null;
	}

	//Getters y Setters---------------------------------
	
	public NodoCola getFrente() {
		return frente;
	}

	public void setFrente(NodoCola frente) {
		this.frente = frente;
	}

	public NodoCola getUltimo() {
		return ultimo;
	}

	public void setUltimo(NodoCola ultimo) {
		this.ultimo = ultimo;
	}
	
	//Métodos----------------------------------------------
		
	public boolean isEmpty() {
		if(frente == null) {
			return true;
		}
		return false;
	}
	
	//Encolar: 
	public void enqueue(Jugador sujeto) {
		//No cuenta con nada que avise si no se guarda el usuario; aunque eso sería
		//imposible,, creo
		NodoCola jugador = new NodoCola(sujeto, null);
		
		if(frente == null) {
			ultimo = jugador;
			frente = ultimo;
			return;
		}
		ultimo.setApuntador(jugador); //cambia apuntador del antiguo rear al nuevo nodo persona
		ultimo = jugador; //asigna nuevo rear
	}
	
	//Buscar elemento: 
	public NodoCola buscar(String nombre) {
		if(isEmpty()) {
			return null;
		}
		NodoCola auxFront = frente;
		while(auxFront != null) {
			// checa si existe un jugador y que tenga: nombre y que sea valido y no null yy que el nombre coincida
			if(auxFront.getUsuario() != null && auxFront.getUsuario().getNombre() != null && nombre != null && auxFront.getUsuario().getNombre().equals(nombre.trim())) {
				return auxFront;
			}
			auxFront = auxFront.getApuntador();
		};
		return null;
	}
	
	// ---- clasificar jugadores--------
	public int contarJugadores()
	{
		int cantidad = 0;
		NodoCola aux = frente;
		
		while(aux != null)
		{
			cantidad++;
			aux = aux.getApuntador();
		}
		return cantidad;
	}
	
	public Jugador[] ordenarJugadores()
	{
		int cantidad = contarJugadores();
		
		Jugador[] jugadores = new Jugador[cantidad];
		
		NodoCola aux = frente;
		
		// ---guardamos en el arreglo los jugadores--
		for(int i = 0; i < cantidad; i++) {

	        jugadores[i] = aux.getUsuario();

	        aux = aux.getApuntador();
	    }
		
		// Ordenar de mayor a menor puntuacion
	    for(int i = 0; i < cantidad - 1; i++) {

	        for(int j = 0; j < cantidad - 1 - i; j++) {

	            if(jugadores[j].getPuntuacion().getPuntaje() <jugadores[j + 1].getPuntuacion().getPuntaje()) 
	            {

	                Jugador temporal = jugadores[j];

	                jugadores[j] = jugadores[j + 1];

	                jugadores[j + 1] = temporal;
	            }
	        }
	    }
		return jugadores;
		
	}
	
	public String mostrarClasificacion() {

	    if(isEmpty())
	    {

	        return "No hay jugadores registrados.";

	    }

	    Jugador[] jugadores = ordenarJugadores();

	    String clasificacion = "--- CLASIFICACION DE JUGADORES ---";

	    for(int i = 0; i < jugadores.length; i++) 
	    {

	    	 clasificacion += "\n" + (i + 1) + ". "
	 	            + jugadores[i].getNombre() + " - "
	 	            + jugadores[i].getPuntos() + " puntos"
	 	            + " | Nivel: " + jugadores[i].getNivel()
	 	            + " | XP: " + jugadores[i].getXp();
	 	    
	    }	   

	    clasificacion += "\n-------------------------------------------";
	    return clasificacion;
	}

}
