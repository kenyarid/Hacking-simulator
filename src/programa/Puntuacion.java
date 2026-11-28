package programa;

public class Puntuacion {
	//Atributo puntaje iniciará en  0 para cada jugador.
	private int puntaje = 0;
	
	/*Constructur por default; puntuación siempre inicia en 0, por lo que 
	 * no será necesario cambiar nada.
	 * */
	public Puntuacion() {
	}
	
	/*método que recibe si la respuesta fue correcta o no (bool), y 
	 * asigna el asigna la puntuación*/
	
	public String anadirPuntos(boolean correcta) {
		if(correcta) { //se podría cambiar a que el tiempo de respuesta disminuyera los puntos
			puntaje += 20;
			return "+20";
		}
		return "+0";
	}
	
	
}
