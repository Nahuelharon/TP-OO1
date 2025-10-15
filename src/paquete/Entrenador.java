package paquete;

import java.time.LocalDate;

public class Entrenador extends Persona {

	private String estrategia;
	private int id;

	public Entrenador(int id, String apellido, String nombre, long dni, LocalDate fechaNac, String estrategia) {
		super(apellido, nombre, dni, fechaNac);
		this.estrategia = estrategia;
		this.id = id;
	}

	public String getEstrategia() {
		return estrategia;
	}

	public void setEstrategia(String estrategia) {
		this.estrategia = estrategia;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Entrenador [estrategia=" + estrategia + ", id=" + id + "]";
	}

	/*
	 * public boolean equals(Entrenador en) {
	 * 
	 * return this.getDni()==en.getDni();
	 * 
	 */
}
