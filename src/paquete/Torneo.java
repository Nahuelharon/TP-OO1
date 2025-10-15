package paquete;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Torneo {

	private String nombTorneo;
	private List<Equipo> lstEquipo;
	private String temporada;
	private LocalDate fechaInic;
	private LocalDate fechaFin;
	private List<Partido> lstPartido;

	public Torneo(String nombTorneo, List<Equipo> lstEquipo, String temporada, LocalDate fechaInic, LocalDate fechaFin,
			List<Partido> lstPartido) {
		super();
		this.nombTorneo = nombTorneo;
		this.lstEquipo = lstEquipo;
		this.temporada = temporada;
		this.fechaInic = fechaInic;
		this.fechaFin = fechaFin;
		this.lstPartido = lstPartido;
	}

	public String getNombTorneo() {
		return nombTorneo;
	}

	public void setNombTorneo(String nombTorneo) {
		this.nombTorneo = nombTorneo;
	}

	public List<Equipo> getLstEquipo() {
		return lstEquipo;
	}

	public void setLstEquipo(List<Equipo> lstEquipo) {
		this.lstEquipo = lstEquipo;
	}

	public String getTemporada() {
		return temporada;
	}

	public void setTemporada(String temporada) {
		this.temporada = temporada;
	}

	public LocalDate getFechaInic() {
		return fechaInic;
	}

	public void setFechaInic(LocalDate fechaInic) {
		this.fechaInic = fechaInic;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}

	public List<Partido> getLstPartido() {
		return lstPartido;
	}

	public void setLstPartido(List<Partido> lstPartido) {
		this.lstPartido = lstPartido;
	}

	public void agregarEquipo(Equipo equipo) {
		lstEquipo.add(equipo);
	}

	public List<Equipo> traerEquipos() {
		return lstEquipo;
	}

	public Equipo traerEquipoPorCodigo(String codUnico) {
		for (Equipo e : lstEquipo) {
			if (e.getCodUnico().equalsIgnoreCase(codUnico)) {
				return e;
			}
		}
		return null;
	}

	/*
	 * public boolean eliminarEquipo(String codUnico) { Equipo equipo =
	 * traerEquipoPorCodigo(codUnico); if (equipo != null) {
	 * lstEquipo.remove(equipo); return true; } return false; }¨
	 */

	public void agregarPartido(Partido partido) {
		lstPartido.add(partido);
	}

	public List<Partido> traerPartidos() {
		return lstPartido;
	}

	public Partido traerPartidoPorId(int idPart) {
		for (Partido p : lstPartido) {
			if (p.getIdPart() == idPart) {
				return p;
			}
		}
		return null;
	}

	public boolean eliminarPartido(int idPart) {
		Partido partido = traerPartidoPorId(idPart);
		if (partido != null) {
			lstPartido.remove(partido);
			return true;
		}
		return false;
	}

	@Override
	public String toString() {
		return "Torneo [nombTorneo=" + nombTorneo + ", lstEquipo=" + lstEquipo + ", temporada=" + temporada
				+ ", fechaInic=" + fechaInic + ", fechaFin=" + fechaFin + ", lstPartido=" + lstPartido + "]";
	}

	public boolean equals(Torneo tor) {
		if (tor == null) {
			return false;
		}
		return this.getNombTorneo().equalsIgnoreCase(tor.getNombTorneo())
				&& this.getTemporada().equalsIgnoreCase(tor.getTemporada());
	}

}
