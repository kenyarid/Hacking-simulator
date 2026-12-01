package programa;

public class NodoCola {
	private Jugador usuario;
	private NodoCola apuntador; 
	
	//Constructor
	public NodoCola(Jugador sujeto, NodoCola topeAnterior) {
		this.usuario = sujeto;
		this.apuntador = topeAnterior;
	}
	/////////////////////////////////////

	//getters y setters
	public Jugador getUsuario() {
		return usuario;
	}


	public void setUsuario(Jugador usuario) {
		this.usuario = usuario;
	}


	public NodoCola getApuntador() {
		return apuntador;
	}


	public void setApuntador(NodoCola apuntador) {
		this.apuntador = apuntador;
	}
	
	
}
