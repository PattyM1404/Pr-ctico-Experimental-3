// Clase Torneo.java
import java.util.HashMap;
import java.util.Map;

public class Torneo {
    private Map<String, Equipo> equipos;

    // Constructor
    public Torneo() {
        equipos = new HashMap<>();
    }

    // Método para agregar un equipo al torneo
    public void agregarEquipo(String nombreEquipo) {
        if (!equipos.containsKey(nombreEquipo)) {
            equipos.put(nombreEquipo, new Equipo(nombreEquipo));
            System.out.println("Equipo agregado: " + nombreEquipo);
        } else {
            System.out.println("El equipo ya existe.");
        }
    }

    // Método para registrar un jugador en un equipo
    public void agregarJugadorAEquipo(String nombreEquipo, Jugador jugador) {
        Equipo equipo = equipos.get(nombreEquipo);
        if (equipo != null) {
            if (equipo.agregarJugador(jugador)) {
                System.out.println("Jugador agregado: " + jugador + " al equipo " + nombreEquipo);
            } else {
                System.out.println("El jugador ya existe en el equipo.");
            }
        } else {
            System.out.println("El equipo no existe.");
        }
    }

    // Mostrar todos los equipos y sus jugadores
    public void mostrarTorneo() {
        for (Equipo equipo : equipos.values()) {
            System.out.println(equipo);
        }
    }

    // Buscar en qué equipo está un jugador
    public void buscarJugador(String nombreJugador) {
        for (Equipo equipo : equipos.values()) {
            for (Jugador jugador : equipo.getJugadores()) {
                if (jugador.getNombre().equalsIgnoreCase(nombreJugador)) {
                    System.out.println("El jugador " + nombreJugador + " pertenece al equipo " + equipo.getNombre());
                    return;
                }
            }
        }
        System.out.println("El jugador " + nombreJugador + " no está registrado en ningún equipo.");
    }
}
