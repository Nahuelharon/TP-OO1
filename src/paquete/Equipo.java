package paquete;

import java.util.ArrayList;
import java.util.List;

public class Equipo {

	private List<Jugador> lstJugadores;
	private String codUnico;
	private Entrenador entrenador;

	public Equipo(List<Jugador> lstJugadores, String codUnico, Entrenador entrenador) {
		super();
		this.lstJugadores = lstJugadores;
		this.codUnico = codUnico;
		this.entrenador = entrenador;

	}

	public boolean agregarJugador(Jugador jugador) {

		return lstJugadores.add(jugador);
	}

	public boolean quitarJugador(Jugador jugador) {

		return lstJugadores.remove(jugador);
	}

	public Jugador modificarJugador(Jugador jugador) {
		Jugador j = traerJugador(jugador.getDni());
		
		if (j != null) {
			if (jugador.getAltura() != j.getAltura()) {
				j.setAltura(jugador.getAltura());
			}
			if (jugador.getPeso() != j.getPeso()) {
				j.setPeso(jugador.getPeso());
			}
			if (jugador.getNumCamiseta() != j.getNumCamiseta()) {
				j.setNumCamiseta(jugador.getNumCamiseta());
			}
			if (!jugador.getPosicion().equalsIgnoreCase(j.getPosicion())) {
				j.setPosicion(jugador.getPosicion());
			}

		}
		return j;
	}

	public Jugador traerJugador(long dni) {
		int i = 0;
		Jugador jugador = null;
		boolean encontrado = false;

		while (i < lstJugadores.size() && !encontrado) {
			if (lstJugadores.get(i).getDni() == dni) {
				jugador = lstJugadores.get(i);
				encontrado = true;
			}
			i++;
		}
		return jugador;
	}

	/*
	 * public Jugador traerJugadorPorId(int id) { int i = 0; Jugador jugador = null;
	 * boolean encontrado = false;
	 * 
	 * while (i < lstJugadores.size() && !encontrado) { if
	 * (lstJugadores.get(i).getId() == id) { jugador = lstJugadores.get(i);
	 * encontrado = true; } i++; } return jugador; }
	 */

	

	public List<Jugador> getLstJugadores() {
		return lstJugadores;
	}

	public void setLstJugadores(List<Jugador> lstJugadores) {
		this.lstJugadores = lstJugadores;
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

	@Override
	public String toString() {
		return "Equipo [lstJugadores=" + lstJugadores + ", codUnico=" + codUnico + ",\nentrenador=" + entrenador + "]";
	}
	
	public int crearId(List<Jugador> jugadores) {

		int ultId = 1;

		if (!jugadores.isEmpty()) {
			ultId = jugadores.get(jugadores.size() - 1).getId() + 1;
		}
		return ultId;
	}

	public boolean equals(Equipo eq) {

		return this.getCodUnico().equals(eq.getCodUnico());
	}

}
