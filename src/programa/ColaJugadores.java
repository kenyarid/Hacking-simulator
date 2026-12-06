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
	
	//Vaciar:
	public String clear() {
		if(isEmpty()) {
			return "La cola ya está vacía.";
		}
		
		frente = null;
		ultimo = null;
		return "Cola eliminada.";
	}
	
	//Ver elemento del frente
	public Jugador frente() {
		if(isEmpty()) {
			return null;
		}
		System.out.println("Mostrando Frente: ");
		Jugador elJugador = frente.getUsuario();
		return	elJugador;
		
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
	
	//Eliminar elemento del frente después de mostrarlo:
	public void dequeue() {
		Jugador elemento = frente();
		if(elemento == null) {
			return;
		}
		elemento.toString();
		frente = frente.getApuntador();
		if(frente == null) {
			ultimo = null;
		}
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

	            if(jugadores[j].getPuntos() <jugadores[j + 1].getPuntos()) 
	            {

	                Jugador temporal = jugadores[j];

	                jugadores[j] = jugadores[j + 1];

	                jugadores[j + 1] = temporal;
	            }
	        }
	    }
		return jugadores;
		
	}
	
	public void mostrarClasificacion() {

	    if(isEmpty())
	    {

	        System.out.println("No hay jugadores registrados.");

	        return;
	    }

	    Jugador[] jugadores = ordenarJugadores();

	    System.out.println("--- CLASIFICACION DE JUGADORES ---");

	    for(int i = 0; i < jugadores.length; i++) 
	    {

	        System.out.println((i + 1) + ". " + jugadores[i].getNombre()+ " - "+ jugadores[i].getPuntos() + " puntos");
	    }

	    System.out.println("-------------------------------------------");
	}

}
