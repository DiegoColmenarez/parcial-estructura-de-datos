package org.com.structure;

import org.com.model.Comunidad;
import java.util.ArrayList;
import java.util.List;

public class Nodo {

    private final Comunidad dato;
    private Nodo padre;
    private final List<Nodo> hijos = new ArrayList<>();

    public Nodo(Comunidad dato) { this.dato = dato; }

    public Comunidad getDato() { return dato; }
    public Nodo getPadre() { return padre; }
    public void setPadre(Nodo padre) { this.padre = padre; }
    public List<Nodo> getHijos() { return hijos; }
    public boolean esHoja() { return hijos.isEmpty(); }
}
