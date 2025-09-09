package main;

import java.util.Date;

public class Jugador extends Persona{

	private float altura;
	private float peso;
	private int numCamiseta;
	private String posicion;
	
	

	public Jugador(String apellido, String nombre, Long dni, Date fechaNac, float altura, float peso, int numCamiseta,
			String posicion) {
		super(apellido, nombre, dni, fechaNac);
		this.altura = altura;
		this.peso = peso;
		this.numCamiseta = numCamiseta;
		this.posicion = posicion;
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

	@Override
	public String toString() {
		return "Jugador [altura=" + altura + ", peso=" + peso + ", numCamiseta=" + numCamiseta + ", posicion="
				+ posicion + "]";
	}

}
