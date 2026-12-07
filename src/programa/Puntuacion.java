package programa;

public class Puntuacion {
	//Atributo puntaje iniciará en  0 para cada jugador.
	private int puntaje = 0;
	
	/*Constructur por default; puntuación siempre inicia en 0, por lo que 
	 * no será necesario cambiar nada.
	 * */
	public Puntuacion() {
	}

	//Define valores según el número de la misión.
	public String anadirPuntos(boolean correcta, int numMision, Jugador agente) 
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
			case 4: 
				valor = 100;
				break;
		}
		
		if(correcta)
		{
			puntaje += valor;
		    agente.sumarExperiencia(valor - 20);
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
	
	public void setPuntaje(int puntos) {
		this.puntaje = puntos;
	}
	
}