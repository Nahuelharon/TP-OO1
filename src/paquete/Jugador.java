package paquete;

import java.time.LocalDate;
import java.util.List;

public class Jugador extends Persona {

	private float altura;
	private float peso;
	private int numCamiseta;
	private String posicion;
	private int id;

	public Jugador(int id, String apellido, String nombre, long dni, LocalDate fechaNac, float altura, float peso,
			int numCamiseta, String posicion) {
		super(apellido, nombre, dni, fechaNac);
		this.altura = altura;
		this.peso = peso;
		this.numCamiseta = numCamiseta;
		this.posicion = posicion;
		this.id = id;
	}

	public float getAltura() {
		return altura;
	}

	public void setAltura(float altura) {
		this.altura = altura;
	}

	public float getPeso() {
		return peso;
	}

	public void setPeso(float peso) {
		this.peso = peso;
	}

	public int getNumCamiseta() {
		return numCamiseta;
	}

	public void setNumCamiseta(int numCamiseta) {
		this.numCamiseta = numCamiseta;
	}

	public String getPosicion() {
		return posicion;
	}

	public void setPosicion(String posicion) {
		this.posicion = posicion;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public boolean equals(Jugador ju) {

		return this.getId() == ju.getId() && this.getDni() == ju.getDni();
	}

	@Override
	public String toString() {
		return "Jugador [altura=" + altura + ", peso=" + peso + ", numCamiseta=" + numCamiseta + ", posicion="
				+ posicion + ", id=" + id + " datos " + super.toString() + "]";
	}

	public boolean equals(Torneo tor) {
		if (tor == null) {
			return false;
		}
		return this.getNombre().equalsIgnoreCase(tor.getNombTorneo())
				&& this.getTemporada().equalsIgnoreCase(tor.getTemporada());
	}

	private String getTemporada() {
		// TODO Auto-generated method stub
		return null;
	}



}
