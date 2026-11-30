package programa;

public class Puntuacion {
	//Atributo puntaje iniciará en  0 para cada jugador.
	private int puntaje = 0;
	
	/*Constructur por default; puntuación siempre inicia en 0, por lo que 
	 * no será necesario cambiar nada.
	 * */
	public Puntuacion() {
	}
	
	/*metodo que define la pregunta que se está respondiendo -> a decidir si lo definirá la clase preguntas o esta*/
	
	/*método que recibe si la respuesta fue correcta o no (bool), y 
	 * asigna el asigna la puntuación*/
	
	public String anadirPuntos(boolean correcta, int numMision) 
	{
		int valor = 0;
		
		switch(numMision)
		{
			case 1:// para la mision 1 30 pts
				valor = 30;
				break;
			case 2:// para la mision 2 50pts
				valor = 50;
				break;
			case 3: // para la mision tres 70pts
				valor = 70;
				break;
		}
		
		if(correcta)
		{
		    puntaje += valor;
		    return "+" + valor;
		}
		else
		{
		    puntaje -= 10;
		    return "-10";
		}
	}
		
	public int getPuntaje()
	{
	    return puntaje;
	}
	
	/*if(correcta) { //se podría cambiar a que el tiempo de respuesta disminuyera los puntos
			puntaje += 20;
			return "+20";
		}
		return "+0";*/
}
