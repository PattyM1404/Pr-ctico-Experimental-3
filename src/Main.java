// Clase Main.java
public class Main {
    public static void main(String[] args) {
        // Crear un torneo
        Torneo torneo = new Torneo();

        // Agregar equipos
        torneo.agregarEquipo("Barcelona");
        torneo.agregarEquipo("Emelec");

        // Crear jugadores
        Jugador j1 = new Jugador("Andrés", 10);
        Jugador j2 = new Jugador("Carlos", 7);
        Jugador j3 = new Jugador("Pedro", 9);

        // Registrar jugadores en equipos
        torneo.agregarJugadorAEquipo("Barcelona", j1);
        torneo.agregarJugadorAEquipo("Barcelona", j2);
        torneo.agregarJugadorAEquipo("Emelec", j3);

        // Mostrar todo el torneo
        System.out.println("\n--- Torneo Registrado ---");
        torneo.mostrarTorneo();

        // Buscar un jugador
        System.out.println("\n--- Búsqueda de Jugador ---");
        torneo.buscarJugador("Carlos");
        torneo.buscarJugador("Juan"); // jugador que no existe
    }
}
