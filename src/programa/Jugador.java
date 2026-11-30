package programa;

import java.util.Scanner;

public class Jugador {

	private String nombre;
	private int nivel;
	private int experiencia;
	private Puntuacion puntos = new Puntuacion();
	private int vida;

	public Jugador(String nombre) {
		this.nombre = nombre;
		this.nivel = 1;
		this.experiencia = 0;
		this.puntos = null;
		this.vida = 3;
	}
	
	public Jugador() {
		this.nombre = null;
		this.nivel = 1;
		this.experiencia = 0;
		this.puntos = null;
		this.vida = 3;
	}


	// Cada 100 de experiencia se sube de nivel
	public void ganarExperiencia(int xp) {
		experiencia += xp;
		while (experiencia >= 50) {
			experiencia -= 50;
			nivel++;
			System.out.println("SUBISTE AL NIVEL " + nivel + "!");
		}
	}

	public void perderIntento() {
		if (vida > 0) {
			vida--;
		}
	}

	public void mostrarPerfil() {
		System.out.println("--------- PERFIL ---------");
		System.out.println("Nombre: " + nombre);
		System.out.println("Nivel: " + nivel);
		System.out.println("Experiencia: " + experiencia + "/100");
		System.out.println("Puntos: " + puntos);
		System.out.println("Intentos: " + vida);
		System.out.println("--------------------------");
	}

	public String getNombre() { return nombre; }
	public int getNivel() { return nivel; }
	public int getExperiencia() { return experiencia; }
	public Puntuacion getPuntos() { return puntos; }
	public int getIntentos() { return vida; }

	//setters: 
	public int getVida() {
		return vida;
	}

	public void setVida(int vida) {
		this.vida = vida;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}

	public void setExperiencia(int experiencia) {
		this.experiencia = experiencia;
	}

	public void setPuntos(int puntos) {
		Puntuacion puntaje = new Puntuacion();
		puntaje.setPuntaje(puntos);
		this.puntos = puntaje;
	}
	
	
}