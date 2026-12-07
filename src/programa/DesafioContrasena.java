package programa;

public class DesafioContrasena {
	private int nivel;
	private String[] respuestas;
	private String[] mensajes;
	private String[] pistas;
	
	//Guarda mensaje y su respuesta en un arreglo para que coincida con lo que espera desafioMensaje
	private String[] elMensaje;
	private String[] laRespuesta;
	
	public DesafioContrasena(int nivel) {
		this.nivel = nivel;
		
		//La dificultad de las contraseñas dependrá del nivel, solo es una por nivel.
		if(nivel == 2) {
			elMensaje = new String[2];
			laRespuesta = new String[2];
			pistas = new String[] {"Resuelva los acertijos", "¿Lo está escribiendo correctamente?"};
			respuestas = new String[] {"T4M4L", "CYN", "D00R"};
			mensajes = new String[] {"EST4 BIEN, EST4 M4L, ¿QUÉ ES?", "EL cynTHWAVE ES UN GENERO DE MUSICA ELECTRONICA", "¿QUÉ SE ABRE Y TIENE UNA MANIJA Y DOS '0'? (en inglés)"};
			
		}
		else { //<-- Nivel secreto que se desbloquea al ganar el juego
			elMensaje = new String[1];
			laRespuesta = new String[1];
			pistas = new String[] {"Algo parece estár fuera de lugar..."};
			respuestas = new String[] {"ABSOLUTE SOLVER"};
			mensajes = new String[] {"TADOS LOS DBONES DO DESAMBLUJE STN CONTRSLADOS POO CYL, EXVEPTO DOS, SU ADMENISTRDOR LLEVA OTRR NOMBRE... "};
		}	
		
		int pregunta = (int) (Math.random() * mensajes.length);
		for (int i = 0; i < elMensaje.length; i++) {
			elMensaje[i] = mensajes[(pregunta + i) % mensajes.length];
			laRespuesta[i] = respuestas[(pregunta + i)%respuestas.length];
		}
		
	}

	//Getters y setters: 
	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}

	public String getRespuestas(int pos) {
		return respuestas[pos];
	}

	public void setRespuestas(String[] respuestas) {
		this.respuestas = respuestas;
	}

	public String[] getMensajes() {
		return mensajes;
	}

	public void setMensajes(String[] mensajes) {
		this.mensajes = mensajes;
	}

	public String[] getRespuestas() {
		return respuestas;
	}

	public String[] getElMensaje() {
		return elMensaje;
	}

	public void setElMensaje(String[] elMensaje) {
		this.elMensaje = elMensaje;
	}

	public String[] getLaRespuesta() {
		return laRespuesta;
	}

	public void setLaRespuesta(String[] laRespuesta) {
		this.laRespuesta = laRespuesta;
	}

	public String[] getPistas() {
		return pistas;
	}

	public void setPistas(String[] pistas) {
		this.pistas = pistas;
	}
	
	
	
	
	
	
	
	
}
