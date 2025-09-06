// Clase Equipo.java
import java.util.HashSet;
import java.util.Set;

public class Equipo {
    private String nombre;
    private Set<Jugador> jugadores;

    // Constructor
    public Equipo(String nombre) {
        this.nombre = nombre;
        this.jugadores = new HashSet<>(); // Conjunto de jugadores
    }

    public String getNombre() {
        return nombre;
    }

    public Set<Jugador> getJugadores() {
        return jugadores;
    }

    // Método para añadir un jugador al equipo
    public boolean agregarJugador(Jugador jugador) {
        return jugadores.add(jugador); // add devuelve false si ya existe
    }

    // Método para eliminar un jugador del equipo
    public boolean eliminarJugador(Jugador jugador) {
        return jugadores.remove(jugador);
    }

    @Override
    public String toString() {
        return "Equipo: " + nombre + " | Jugadores: " + jugadores;
    }
}
