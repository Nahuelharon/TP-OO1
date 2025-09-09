package main;

import java.util.Date;

public class Partido {
    private Cancha cancha;   // en lugar de String estadio
    private Date fechaPart;
    private Equipo visitante;
    private Equipo local;

    public Partido(Cancha cancha, Date fechaPart, Equipo visitante, Equipo local) {
        this.cancha = cancha;
        this.fechaPart = fechaPart;
        this.visitante = visitante;
        this.local = local;
    }

    public Cancha getCancha() {
        return cancha;
    }

    public void setCancha(Cancha cancha) {
        this.cancha = cancha;
    }

    public Date getFechaPart() {
        return fechaPart;
    }

    public void setFechaPart(Date fechaPart) {
        this.fechaPart = fechaPart;
    }

    public Equipo getVisitante() {
        return visitante;
    }

    public void setVisitante(Equipo visitante) {
        this.visitante = visitante;
    }

    public Equipo getLocal() {
        return local;
    }

    public void setLocal(Equipo local) {
        this.local = local;
    }

    @Override
    public String toString() {
        return "Partido [cancha=" + cancha + ", local=" + local + ", visitante=" + visitante + "]";
    }
}
