package programa;

public class Puntuacion {
	//Atributo puntaje iniciará en  0 para cada jugador.
	private int puntaje = 0;
	
	/*Constructor por default; puntuación siempre inicia en 0, por lo que 
	 * no será necesario cambiar nada.
	 * */
	public Puntuacion() {
	}
	
	/*metodo que define la pregunta que se está respondiendo -> a decidir si lo definirá la clase preguntas o esta*/
	
	/*método que recibe si la respuesta fue correcta o no (bool), y 
	 * asigna el asigna la puntuación*/
	
	public String anadirPuntos(boolean correcta) {
		if(correcta) { //se podría cambiar a que el tiempo de respuesta disminuyera los puntos
			puntaje += 20;
			return "+20";
		}
		return "+0";
	}

	//get y set puntos: 
	public int getPuntaje() {
		return puntaje;
	}

	public void setPuntaje(int puntaje) {
		this.puntaje = puntaje;
	}
	
	
	
	
}
