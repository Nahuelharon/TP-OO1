package paquete;

import java.time.LocalDate;

public class Partido {

	private int idPart;
	private String estadio;
	private LocalDate fechaPart;
	private Equipo visitante;
	private Equipo Local;
	
	public Partido(int idPart, String estadio, LocalDate fechaPart, Equipo visitante, Equipo local) {
		super();
		this.idPart = idPart;
		this.estadio = estadio;
		this.fechaPart = fechaPart;
		this.visitante = visitante;
		Local = local;
	}

	public int getIdPart() {
		return idPart;
	}

	public void setIdPart(int idPart) {
		this.idPart = idPart;
	}

	public String getEstadio() {
		return estadio;
	}

	public void setEstadio(String estadio) {
		this.estadio = estadio;
	}

	public LocalDate getFechaPart() {
		return fechaPart;
	}

	public void setFechaPart(LocalDate fechaPart) {
		this.fechaPart = fechaPart;
	}

	public Equipo getVisitante() {
		return visitante;
	}

	public void setVisitante(Equipo visitante) {
		this.visitante = visitante;
	}

	public Equipo getLocal() {
		return Local;
	}

	public void setLocal(Equipo local) {
		Local = local;
	}

	@Override
	public String toString() {
		return "Partido [idPart=" + idPart + ", estadio=" + estadio + ", fechaPart=" + fechaPart + ", visitante="
				+ visitante + ", Local=" + Local + "]";
	}
	
	
}
