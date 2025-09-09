package main;

public class Cancha {
    private String tipo;  // fútbol, tenis, básquet, etc.
    private int capacidad;

    public Cancha(String tipo, int capacidad) {
        this.tipo = tipo;
        this.capacidad = capacidad;
    }

    // Getters y setters
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return "Cancha [tipo=" + tipo + ", capacidad=" + capacidad + "]";
    }
}