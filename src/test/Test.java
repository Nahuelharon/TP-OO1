package test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import paquete.Entrenador;
import paquete.Equipo;
import paquete.Jugador;

public class Test {

	public int crearId(List<Jugador> jugadores) {

		int ultId = 1;

		if (!jugadores.isEmpty()) {
			ultId = jugadores.get(jugadores.size() - 1).getId() + 1;
		}
		return ultId;
	}

	public int crearIdEnt(List<Entrenador> entrenadores) {

		int ultId = 1;

		if (!entrenadores.isEmpty()) {
			ultId = entrenadores.get(entrenadores.size() - 1).getId() + 1;
		}
		return ultId;
	}

	public List<Jugador> crearListasDeJugadores() {
		List<Jugador> jugadores = new ArrayList<>();
		jugadores.add(new Jugador(crearId(jugadores), "Juan", "Pérez", 100001, LocalDate.of(1999, 11, 21), 1.80f, 75.0f,
				9, "Delantero"));
		jugadores.add(new Jugador(crearId(jugadores), "Carlos", "Gómez", 100002, LocalDate.of(1998, 3, 15), 1.85f,
				80.0f, 4, "Defensor"));
		jugadores.add(new Jugador(crearId(jugadores), "Martín", "López", 100003, LocalDate.of(2000, 7, 9), 1.78f, 72.0f,
				8, "Mediocampista"));
		jugadores.add(new Jugador(crearId(jugadores), "Andrés", "Silva", 100004, LocalDate.of(1997, 1, 30), 1.90f,
				82.0f, 1, "Arquero"));
		jugadores.add(new Jugador(crearId(jugadores), "Diego", "Torres", 100005, LocalDate.of(2001, 12, 5), 1.82f,
				76.0f, 11, "Delantero"));
		jugadores.add(new Jugador(crearId(jugadores), "Lucas", "Díaz", 100006, LocalDate.of(1999, 4, 18), 1.83f, 78.0f,
				2, "Defensor"));
		jugadores.add(new Jugador(crearId(jugadores), "Santiago", "Rojas", 100007, LocalDate.of(2000, 6, 25), 1.76f,
				70.0f, 5, "Mediocampista"));
		jugadores.add(new Jugador(crearId(jugadores), "Matías", "Ruiz", 100008, LocalDate.of(1998, 10, 3), 1.79f, 74.0f,
				10, "Delantero"));
		jugadores.add(new Jugador(crearId(jugadores), "Pablo", "Fernández", 100009, LocalDate.of(1997, 9, 14), 1.84f,
				79.0f, 3, "Defensor"));
		jugadores.add(new Jugador(crearId(jugadores), "Fernando", "Castro", 100010, LocalDate.of(1999, 8, 7), 1.77f,
				71.0f, 6, "Mediocampista"));
		jugadores.add(new Jugador(crearId(jugadores), "Gonzalo", "Soto", 100011, LocalDate.of(2001, 2, 11), 1.81f,
				76.0f, 7, "Delantero"));
		jugadores.add(new Jugador(crearId(jugadores), "Ezequiel", "Ramos", 100012, LocalDate.of(1998, 5, 22), 1.85f,
				80.0f, 12, "Defensor"));
		jugadores.add(new Jugador(crearId(jugadores), "Hernán", "Cabrera", 100013, LocalDate.of(1996, 12, 9), 1.88f,
				83.0f, 13, "Arquero"));
		jugadores.add(new Jugador(crearId(jugadores), "Nicolás", "Vega", 100014, LocalDate.of(2000, 3, 2), 1.75f, 69.0f,
				14, "Mediocampista"));
		jugadores.add(new Jugador(crearId(jugadores), "Julián", "Molina", 100015, LocalDate.of(1999, 11, 28), 1.82f,
				75.0f, 15, "Delantero"));
		jugadores.add(new Jugador(crearId(jugadores), "Rodrigo", "Herrera", 100016, LocalDate.of(1997, 8, 16), 1.86f,
				81.0f, 16, "Defensor"));
		jugadores.add(new Jugador(crearId(jugadores), "Sebastián", "Ortiz", 100017, LocalDate.of(1998, 9, 5), 1.79f,
				73.0f, 17, "Mediocampista"));
		jugadores.add(new Jugador(crearId(jugadores), "Facundo", "Acosta", 100018, LocalDate.of(2001, 1, 19), 1.83f,
				77.0f, 18, "Delantero"));
		jugadores.add(new Jugador(crearId(jugadores), "Tomás", "Navarro", 100019, LocalDate.of(2000, 4, 13), 1.85f,
				79.0f, 19, "Defensor"));
		jugadores.add(new Jugador(crearId(jugadores), "Agustín", "Correa", 100020, LocalDate.of(1999, 10, 8), 1.78f,
				72.0f, 20, "Mediocampista"));
		return jugadores;
	}

	public List<Entrenador> crearLstEntrenadores(){
		
		
		List<Entrenador> lstEntrenadores = new ArrayList<>();
		lstEntrenadores.add(new Entrenador(crearIdEnt(lstEntrenadores), "Martínez", "Carlos", 1111111, LocalDate.of(1980, 5, 14), "Ofensiva"));
		lstEntrenadores.add(new Entrenador(crearIdEnt(lstEntrenadores), "Gómez", "Ricardo", 2222222, LocalDate.of(1975, 8, 9), "Defensiva"));
		lstEntrenadores.add(new Entrenador(crearIdEnt(lstEntrenadores), "Pérez", "Jorge", 3333333, LocalDate.of(1985, 1, 22), "Posesión"));
		lstEntrenadores.add(new Entrenador(crearIdEnt(lstEntrenadores), "López", "Andrés", 4444444, LocalDate.of(1978, 11, 2), "Presión alta"));
		lstEntrenadores.add(new Entrenador(crearIdEnt(lstEntrenadores), "Ramírez", "Fernando", 5555555, LocalDate.of(1982, 7, 30), "Contraataque"));

		return lstEntrenadores;
	}

	public static void main(String[] args) {

		Test test1 = new Test();
		List<Jugador> lstJugadorAvalado = test1.crearListasDeJugadores();

		List<Jugador> lstJugadores = new ArrayList<>();

		List<Entrenador> lstEntrenadorAvalado = test1.crearLstEntrenadores();
		Equipo equipo = new Equipo(lstJugadores, "QRS423",lstEntrenadorAvalado.get(4));

		equipo.agregarJugador(lstJugadorAvalado.get(4));
		System.out.println(equipo);


		/*equipo.quitarJugador(lstJugadorAvalado.get(4));
		System.out.println(equipo);*/
	
		/*Jugador jugAMod = lstJugadorAvalado.get(4);*/
		Jugador jugAMod = new Jugador(test1.crearId(lstJugadorAvalado), "martin", "Sirio", 100021, LocalDate.of(1996, 12, 20), 1.70f, 65.0f,
				9, "Delantero");
		equipo.agregarJugador(jugAMod);
		System.out.println("original "+jugAMod);
		jugAMod.setAltura(1.67f);
		Jugador modificado = equipo.modificarJugador(jugAMod);
		System.out.println("modificado "+modificado);
		
	}

}

