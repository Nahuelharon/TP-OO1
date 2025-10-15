package paquete;

import java.time.LocalDate;
import java.util.Objects;



public class Persona {

	protected String apellido;
	protected String nombre;
	protected long dni;
	protected LocalDate FechaNac;
	
	public Persona(String apellido, String nombre, long dni, LocalDate fechaNac) {
		super();
		this.apellido = apellido;
		this.nombre = nombre;
		this.dni = dni;
		FechaNac = fechaNac;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public long getDni() {
		return dni;
	}

	public void setDni(long dni) {
		this.dni = dni;
	}

	public LocalDate getFechaNac() {
		return FechaNac;
	}

	public void setFechaNac(LocalDate fechaNac) {
		FechaNac = fechaNac;
	}
	
	
	@Override
	public String toString() {
		return "Persona [apellido=" + apellido + ", nombre=" + nombre + ", dni=" + dni + ", FechaNac=" + FechaNac + "]";
	}

	
	public boolean equals(Persona pe) {
		
		return this.getDni()==pe.getDni();
		
	}
	
	
}
