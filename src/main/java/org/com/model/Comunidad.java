package org.com.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Comunidad {

    private final String id;
    private String nombre;
    private final List<Usuario> miembros = new ArrayList<>();

    public Comunidad(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Usuario> getMiembros() { return new ArrayList<>(miembros); }

    public boolean agregarMiembro(Usuario u) {
        if (miembros.contains(u)) return false;
        return miembros.add(u);
    }

    public boolean quitarMiembro(Usuario u) { return miembros.remove(u); }

    public boolean tieneMiembro(Usuario u) { return miembros.contains(u); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Comunidad)) return false;
        return id.equals(((Comunidad) o).id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() { return nombre; }
}