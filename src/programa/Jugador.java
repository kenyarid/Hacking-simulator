package programa;

public class Jugador {

	private static final int VIDAS_INICIALES = 3;

	private String nombre;
	private int puntos;
	private int vida;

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