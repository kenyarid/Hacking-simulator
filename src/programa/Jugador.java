package programa;
import java.util.ArrayList;

public class Jugador {

	private String nombre;
	private String contrasena;
	private int vida;
	private int xp;
	private int nivel = 1;
	private Puntuacion puntaje;
	private ArrayList<String> misionesCompletadas = new ArrayList<String>();

	public Jugador(String nombre) {
		this.nombre = nombre;
		this.puntaje = new Puntuacion();
		this.vida = 3;
		this.xp = 0;
	}

	public Jugador() {
		this(null);
	}

	// ---------- Misiones completadas ----------

	public void registrarMision(String titulo) {
		if (!misionesCompletadas.contains(titulo)) {
			misionesCompletadas.add(titulo);
		}
	}

	public String mostrarMisionesCompletadas() {
		String misionesMostradas;
		misionesMostradas = "---- MISIONES COMPLETADAS ----";
		if (misionesCompletadas.isEmpty()) {
			misionesMostradas = "Aun no has completado ninguna mision.";
		}
		for (int i = 0; i < misionesCompletadas.size(); i++) {
			misionesMostradas +="\n"+ (i + 1) + ". " + misionesCompletadas.get(i);
		}
		misionesMostradas += "\n------------------------------";
		return misionesMostradas;
	}

	// ---------- Mostrar ----------

	@Override
	public String toString() {
		return("--------- PERFIL ---------"
			  +"\nNombre: " + nombre
		      + "\nPuntos: " + puntaje.getPuntaje()
		      + "\nVidas: " + vida
			  +  "\nExperiencia: " + xp
		        + "\nNivel: " + nivel
		        +"\n--------------------------");
	}

	// ---------- Getters y setters ----------

	public String getNombre() { return nombre; }
	public int getVida() { return vida; }
	public int getIntentos() { return vida; }
	public Puntuacion getPuntuacion() {return puntaje;}

	public void setNombre(String nombre) { this.nombre = nombre; }
	public void setPuntuacion(Puntuacion puntaje) {
	    this.puntaje = puntaje;
	}
	public void setVida(int vida) { this.vida = vida; }
	
	public int getPuntos() { return puntaje.getPuntaje();}

	public int getXp() { return xp;}

	public int getNivel() {return nivel;}

	public void sumarExperiencia(int cantidad) { xp += cantidad;nivel = 1 + xp / 100;}

	public void perderIntento() {
		// Se deja para no romper otras clases
	}
	public String getContrasena() { return contrasena;	}

	public void setContrasena(String contrasena) {this.contrasena = contrasena;}

	public ArrayList<String> getMisionesCompletadas() {
		return misionesCompletadas;
	}

	public void setMisionesCompletadas(ArrayList<String> misionesCompletadas) {
		this.misionesCompletadas = misionesCompletadas;
	}
	
	
}