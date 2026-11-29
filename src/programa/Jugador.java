package programa;

import java.util.Scanner;

public class Jugador {

	private String nombre;
	private int nivel;
	private int experiencia;
	private int puntos;
	private int intentos;

	public Jugador(String nombre) {
		this.nombre = nombre;
		this.nivel = 1;
		this.experiencia = 0;
		this.puntos = 0;
		this.intentos = 3;
	}

	// Pide el nombre por consola y regresa el jugador ya creado
	public static Jugador crearPerfil(Scanner sc) {
		System.out.println("=== CREAR PERFIL DE AGENTE ===");

		String nombre = "";
		while (nombre.isEmpty()) {
			System.out.print("Escribe tu nombre: ");
			nombre = sc.nextLine().trim();
		}

		Jugador j = new Jugador(nombre);
		System.out.println("Bienvenido, agente " + nombre + ". Tu mision comienza ahora.");
		return j;
	}

	public void sumarPuntos(int p) {
		puntos += p;
	}

	// Cada 100 de experiencia se sube de nivel
	public void ganarExperiencia(int xp) {
		experiencia += xp;
		while (experiencia >= 100) {
			experiencia -= 100;
			nivel++;
			System.out.println("SUBISTE AL NIVEL " + nivel + "!");
		}
	}

	public void perderIntento() {
		if (intentos > 0) {
			intentos--;
		}
	}

	public void mostrarPerfil() {
		System.out.println("--------- PERFIL ---------");
		System.out.println("Nombre: " + nombre);
		System.out.println("Nivel: " + nivel);
		System.out.println("Experiencia: " + experiencia + "/100");
		System.out.println("Puntos: " + puntos);
		System.out.println("Intentos: " + intentos);
		System.out.println("--------------------------");
	}

	public String getNombre() { return nombre; }
	public int getNivel() { return nivel; }
	public int getExperiencia() { return experiencia; }
	public int getPuntos() { return puntos; }
	public int getIntentos() { return intentos; }
}