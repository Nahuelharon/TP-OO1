package main;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Torneo {

	private String nomTorneo;
	private String temporada;
	private Date fechaInic;
	private Date fechaFin;
	
	List<Partido> partidos = new ArrayList<>();
	List<Equipo> equipos = new ArrayList<>();
	
	
	
	public Torneo(String nomTorneo, String temporada, Date fechaInic, Date fechaFin, List<Partido> partidos,
			List<Equipo> equipos) {
		super();
		this.nomTorneo = nomTorneo;
		this.temporada = temporada;
		this.fechaInic = fechaInic;
		this.fechaFin = fechaFin;
		this.partidos = partidos;
		this.equipos = equipos;
	}



	public String getNomTorneo() {
		return nomTorneo;
	}



	public void setNomTorneo(String nomTorneo) {
		this.nomTorneo = nomTorneo;
	}



	public String getTemporada() {
		return temporada;
	}



	public void setTemporada(String temporada) {
		this.temporada = temporada;
	}



	public Date getFechaInic() {
		return fechaInic;
	}



	public void setFechaInic(Date fechaInic) {
		this.fechaInic = fechaInic;
	}



	public Date getFechaFin() {
		return fechaFin;
	}



	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}



	public List<Partido> getPartidos() {
		return partidos;
	}



	public void setPartidos(List<Partido> partidos) {
		this.partidos = partidos;
	}



	public List<Equipo> getEquipos() {
		return equipos;
	}



	public void setEquipos(List<Equipo> equipos) {
		this.equipos = equipos;
	}



	@Override
	public String toString() {
		return "Torneo [nomTorneo=" + nomTorneo + ", temporada=" + temporada + ", fechaInic=" + fechaInic
				+ ", fechaFin=" + fechaFin + ", partidos=" + partidos + ", equipos=" + equipos + "]";
	}

	
	
}
