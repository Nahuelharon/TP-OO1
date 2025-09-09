package main;

import java.util.Date;

public class Entrenador extends Persona {

    private String estrategia;

	public Entrenador(String apellido, String nombre, Long dni, Date fechaNac, String estrategia) {
		super(apellido, nombre, dni, fechaNac);
		this.estrategia = estrategia;
	}

	public String getEstrategia() {
		return estrategia;
	}

	public void setEstrategia(String estrategia) {
		this.estrategia = estrategia;
	}

	@Override
	public String toString() {
		return "Entrenador [estrategia=" + estrategia + "]";
	}

   
    
}
