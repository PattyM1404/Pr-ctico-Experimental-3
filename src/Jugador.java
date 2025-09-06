// Clase Jugador.java
public class Jugador {
    private String nombre;
    private int numero;

    // Constructor
    public Jugador(String nombre, int numero) {
        this.nombre = nombre;
        this.numero = numero;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getNumero() {
        return numero;
    }

    // Sobrescribimos toString para mostrar el jugador de forma legible
    @Override
    public String toString() {
        return "Jugador: " + nombre + " (N° " + numero + ")";
    }

    // Sobrescribimos equals y hashCode para que Set evite duplicados
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // mismo objeto
        if (obj == null || getClass() != obj.getClass()) return false;
        Jugador jugador = (Jugador) obj;
        return numero == jugador.numero && nombre.equals(jugador.nombre);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode() + numero;
    }
}

