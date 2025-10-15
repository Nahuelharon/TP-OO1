package paquete;

import java.util.List;
import java.util.Objects;

public class SysMain {

	private List<Jugador> lstJugadoresGen;
	private List<Equipo> lstEquipos;
	
	
	public SysMain(List<Jugador> lstJugadoresGen, List<Equipo> lstEquipos) {
		super();
		this.lstJugadoresGen = lstJugadoresGen;
		this.lstEquipos = lstEquipos;
	}


	public List<Jugador> getLstJugadoresGen() {
		return lstJugadoresGen;
	}


	public void setLstJugadoresGen(List<Jugador> lstJugadoresGen) {
		this.lstJugadoresGen = lstJugadoresGen;
	}


	public List<Equipo> getLstEquipos() {
		return lstEquipos;
	}


	public void setLstEquipos(List<Equipo> lstEquipos) {
		this.lstEquipos = lstEquipos;
	}


	@Override
	public String toString() {
		return "SysMain [lstJugadoresGen=" + lstJugadoresGen + ", lstEquipos=" + lstEquipos + "]";
	}

	
	/*@Override*/
	/*public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SysMain other = (SysMain) obj;
		return Objects.equals(lstEquipos, other.lstEquipos) && Objects.equals(lstJugadoresGen, other.lstJugadoresGen);
	}*/
	
	
	
	
	

	
}
