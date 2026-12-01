package programa;
import java.util.ArrayList;

public class Jugador {

	private static final int VIDAS_INICIALES = 3;

	private String nombre;
	private int puntos;
	private int vida;
	private ArrayList<String> misionesCompletadas = new ArrayList<String>();

	public Jugador(String nombre) {
		this.nombre = nombre;
		this.puntos = 0;
		this.vida = VIDAS_INICIALES;
	}

	public Jugador() {
		this(null);
	}

	// ---------- Progreso ----------

	public void sumarPuntos(int p) {
		puntos += p;
	}

	public void perderVida() {
		if (vida > 0) {
			vida--;
		}
	}
	
	// ---------- Misiones completadas ----------

	public void registrarMision(String titulo) {
		if (!misionesCompletadas.contains(titulo)) {
			misionesCompletadas.add(titulo);
		}
	}

	public void mostrarMisionesCompletadas() {
		System.out.println("---- MISIONES COMPLETADAS ----");
		if (misionesCompletadas.isEmpty()) {
			System.out.println("Aun no has completado ninguna mision.");
		}
		for (int i = 0; i < misionesCompletadas.size(); i++) {
			System.out.println((i + 1) + ". " + misionesCompletadas.get(i));
		}
		System.out.println("------------------------------");
	}

	// ---------- Mostrar ----------

	public void mostrarPerfil() {
		System.out.println("--------- PERFIL ---------");
		System.out.println("Nombre: " + nombre);
		System.out.println("Puntos: " + puntos);
		System.out.println("Vidas: " + vida);
		System.out.println("--------------------------");
	}

	// ---------- Getters y setters ----------

	public String getNombre() { return nombre; }
	public int getPuntos() { return puntos; }
	public int getVida() { return vida; }
	public int getIntentos() { return vida; }

	public void setNombre(String nombre) { this.nombre = nombre; }
	public void setPuntos(int puntos) { this.puntos = puntos; }
	public void setVida(int vida) { this.vida = vida; }

	public void perderIntento() {
		// Se deja para no romper otras clases
	}
}