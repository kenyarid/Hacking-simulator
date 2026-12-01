package programa;

public class DesafioContrasena {
	private int nivel;
	private String[] respuestas;
	private String[] pistas;
	
	public DesafioContrasena(int nivel) {
		this.nivel = nivel;
		String[] mensajes;
		
		if(nivel == 1) {
			respuestas = new String[3];
			mensajes = new String[] {""};
		}
		else if(nivel == 2) {
			respuestas = new String[2];
			mensajes = new String[] {""};
			
		}
		else if(nivel == 3) {
			respuestas = new String[1];
			mensajes = new String[] {""};
			
		}
		else { //<-- Nivel secreto que se desbloquea al ganar el juego
			respuestas = new String[] {"MORADOPISHING"};
			mensajes = new String[] {"SUMA EL COLOR DE LA RIQUEZA Y EL NOMBRE DEL TIPO DE ATAQUE CIBERNÉTICO EN EL QUE EL ATACANTE OBTIENE DATOS PERSONALES DE LA VÍCTIMA POR MEDIO DE CORREOS FALSOS."};
		}	
	}

	//Getters y setters: 
	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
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
	
	
}
