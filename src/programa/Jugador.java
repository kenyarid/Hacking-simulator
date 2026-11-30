package programa;

import java.util.ArrayList;

public class Jugador {

	private static final int XP_POR_NIVEL = 100;
	private static final int VIDAS_INICIALES = 3;

	private String nombre;
	private int nivel;
	private int experiencia;
	private int puntos;
	private int vida;
	private ArrayList<String> misionesCompletadas = new ArrayList<String>();

	public Jugador(String nombre) {
		this.nombre = nombre;
		this.nivel = 1;
		this.experiencia = 0;
		this.puntos = 0;
		this.vida = VIDAS_INICIALES;
	}

	public Jugador() {
		this(null);
	}

	// ---------- Progreso ----------

	public void ganarExperiencia(int xp) {
		experiencia += xp;
		while (experiencia >= XP_POR_NIVEL) {
			experiencia -= XP_POR_NIVEL;
			nivel++;
			System.out.println(">>> SUBISTE AL NIVEL " + nivel + "!");
		}
	}

	public void sumarPuntos(int p) {
		puntos += p;
	}

	// Pierdes una vida cuando fallas una mision completa
	public void perderVida() {
		if (vida > 0) {
			vida--;
		}
	}

	public void registrarMision(String mision) {
		if (!misionesCompletadas.contains(mision)) {
			misionesCompletadas.add(mision);
		}
	}

	// Las misiones se registran como "Nivel N - titulo"
	public boolean misionCompletada(int nivelMision) {
		for (String m : misionesCompletadas) {
			if (m.startsWith("Nivel " + nivelMision + " ")) {
				return true;
			}
		}
		return false;
	}

	// ---------- Mostrar ----------

	public void mostrarPerfil() {
		System.out.println("--------- PERFIL ---------");
		System.out.println("Agente: " + nombre);
		System.out.println("Nivel: " + nivel);
		System.out.println("Experiencia: " + experiencia + "/" + XP_POR_NIVEL);
		System.out.println("Puntos: " + puntos);
		System.out.println("Vidas: " + vida);
		System.out.println("Misiones completadas: " + misionesCompletadas.size() + "/3");
		System.out.println("--------------------------");
	}

	public void mostrarMisionesCompletadas() {
		System.out.println("---- MISIONES COMPLETADAS ----");
		if (misionesCompletadas.isEmpty()) {
			System.out.println("Aun no has completado ninguna mision.");
		} else {
			for (String m : misionesCompletadas) {
				System.out.println("- " + m);
			}
		}
		System.out.println("------------------------------");
	}

	// ---------- Getters y setters ----------

	public String getNombre() { return nombre; }
	public int getNivel() { return nivel; }
	public int getExperiencia() { return experiencia; }
	public int getPuntos() { return puntos; }
	public int getVida() { return vida; }
	public int getTotalMisiones() { return misionesCompletadas.size(); }

	public void setNombre(String nombre) { this.nombre = nombre; }
	public void setNivel(int nivel) { this.nivel = nivel; }
	public void setExperiencia(int experiencia) { this.experiencia = experiencia; }
	public void setPuntos(int puntos) { this.puntos = puntos; }
	public void setVida(int vida) { this.vida = vida; }

	public void perderIntento() { 
		// TODO Auto-generated method stub
		
	}
}