package main;

import java.util.ArrayList;
import java.util.List;

public class Equipo {

	private String codUnico;
	private Entrenador entrenador;
	
	List<Jugador> jugadores = new ArrayList<>();

	public Equipo(String codUnico, Entrenador entrenador, List<Jugador> jugadores) {
		super();
		this.codUnico = codUnico;
		this.entrenador = entrenador;
		this.jugadores = jugadores;
	}

	public String getCodUnico() {
		return codUnico;
	}

	public void setCodUnico(String codUnico) {
		this.codUnico = codUnico;
	}

	public Entrenador getEntrenador() {
		return entrenador;
	}

	public void setEntrenador(Entrenador entrenador) {
		this.entrenador = entrenador;
	}

	public List<Jugador> getJugadores() {
		return jugadores;
	}

	public void setJugadores(List<Jugador> jugadores) {
		this.jugadores = jugadores;
	}

	@Override
	public String toString() {
		return "Equipo [codUnico=" + codUnico + ", entrenador=" + entrenador + ", jugadores=" + jugadores + "]";
	}
	
}
	
