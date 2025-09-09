package main;

import java.util.List;
import java.util.ArrayList;

public class Complejo {
    private String nombre;
    private List<Cancha> canchas;  // lista de canchas

    public Complejo(String nombre) {
        this.nombre = nombre;
        this.canchas = new ArrayList<>();
    }

    public void agregarCancha(Cancha cancha) {
        canchas.add(cancha);
    }

    public List<Cancha> getCanchas() {
        return canchas;
    }

    @Override
    public String toString() {
        return "Complejo [nombre=" + nombre + ", canchas=" + canchas + "]";
    }
}