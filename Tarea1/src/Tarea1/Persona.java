package Tarea1;

import java.time.LocalDate;

public class Persona implements Comparable<Persona> {
    private String nombre;
    private LocalDate fechaNac;

    public Persona(String nombre, LocalDate fechaNac) {
        this.nombre = nombre;
        this.fechaNac = fechaNac;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    @Override
    public int compareTo(Persona otra) {
        return this.fechaNac.compareTo(otra.fechaNac);
    }

    @Override
    public String toString() {
        return nombre + " (" + fechaNac + ")";
    }
}