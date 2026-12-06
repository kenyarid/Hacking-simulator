package programa;

public class DesafioContrasena {
	private int nivel;
	private String[] respuestas;
	private String[] pistas;
	
	
	public DesafioContrasena(int nivel) {
		this.nivel = nivel;
		String[] mensajes;
		
		if(nivel == 1) {
			respuestas = new String[] {""};
			mensajes = new String[] {""};
		}
		else if(nivel == 2) {
			respuestas = new String[] {"CALLBACK", ""};
			mensajes = new String[] {"NO ABRO LA PUERTA DESDE FUERA; HAGO QUE EL DRON INFECTADO LLAME DE VUELTA A CASA. ¿CÓMO SE LLAMA ESA CONEXIÓN DE REGRESO?", ""};
			
		}
		else if(nivel == 3) {
			respuestas = new String[] {"PATCH"};
			mensajes = new String[] {"TAPO EL HUECO ANTES DE QUE EL INTRUSO LO APROVECHE, O SOBRESCRIBO UN FALLO EN EL CÓDIGO. UNA SOLA PALABRA EN INGLÉS PARA UNA ACTUALIZACIÓN CORRECTIVA."};
			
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
