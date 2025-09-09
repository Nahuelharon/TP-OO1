package main;

public class RegistroEst {

	private int cantGoles;
	private Jugador asist;
	private float minJugados;
	
	public RegistroEst(int cantGoles, Jugador asist, float minJugados) {
		super();
		this.cantGoles = cantGoles;
		this.asist = asist;
		this.minJugados = minJugados;
	}

	public int getCantGoles() {
		return cantGoles;
	}

	public void setCantGoles(int cantGoles) {
		this.cantGoles = cantGoles;
	}

	public Jugador getAsist() {
		return asist;
	}

	public void setAsist(Jugador asist) {
		this.asist = asist;
	}

	public float getMinJugados() {
		return minJugados;
	}

	public void setMinJugados(float minJugados) {
		this.minJugados = minJugados;
	}

	@Override
	public String toString() {
		return "RegistroEst [cantGoles=" + cantGoles + ", asist=" + asist + ", minJugados=" + minJugados + "]";
	}
	
	
}
