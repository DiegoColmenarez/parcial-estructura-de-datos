package org.com.structure;

import org.com.model.Comunidad;
import org.com.model.Usuario;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ArbolComunidades {

    private final Nodo raiz;

    public ArbolComunidades(Comunidad comunidadRaiz) {
        this.raiz = new Nodo(comunidadRaiz);
    }

    public Nodo getRaiz() { return raiz; }

    public boolean insertar(String idPadre, Comunidad nueva) {
        Nodo padre = buscarNodo(idPadre);
        if (padre == null) return false;
        if (buscarNodo(nueva.getId()) != null) return false;
        Nodo nodo = new Nodo(nueva);
        nodo.setPadre(padre);
        padre.getHijos().add(nodo);
        return true;
    }

    public Nodo buscarNodo(String id) {
        return buscarDesde(raiz, id);
    }

    public Comunidad buscar(String id) {
        Nodo n = buscarNodo(id);
        return n == null ? null : n.getDato();
    }

    private Nodo buscarDesde(Nodo actual, String id) {
        if (actual.getDato().getId().equals(id)) return actual;
        for (Nodo hijo : actual.getHijos()) {
            Nodo encontrado = buscarDesde(hijo, id);
            if (encontrado != null) return encontrado;
        }
        return null;
    }

    public boolean modificarNombre(String id, String nuevoNombre) {
        Nodo n = buscarNodo(id);
        if (n == null) return false;
        n.getDato().setNombre(nuevoNombre);
        return true;
    }

    public boolean eliminar(String id) {
        Nodo n = buscarNodo(id);
        if (n == null || n == raiz) return false;
        if (!n.esHoja()) return false;
        n.getPadre().getHijos().remove(n);
        n.setPadre(null);
        return true;
    }

    public List<Comunidad> hijos(String id) {
        List<Comunidad> resultado = new ArrayList<>();
        Nodo n = buscarNodo(id);
        if (n != null) for (Nodo h : n.getHijos()) resultado.add(h.getDato());
        return resultado;
    }

    public Comunidad padre(String id) {
        Nodo n = buscarNodo(id);
        if (n == null || n.getPadre() == null) return null;
        return n.getPadre().getDato();
    }

    public int nivel(String id) {
        Nodo n = buscarNodo(id);
        if (n == null) return -1;
        int nivel = 0;
        while (n.getPadre() != null) {
            n = n.getPadre();
            nivel++;
        }
        return nivel;
    }

    public int altura() { return alturaDesde(raiz); }

    public int altura(String id) {
        Nodo n = buscarNodo(id);
        return n == null ? -1 : alturaDesde(n);
    }

    private int alturaDesde(Nodo nodo) {
        int max = 0;
        for (Nodo hijo : nodo.getHijos()) {
            max = Math.max(max, 1 + alturaDesde(hijo));
        }
        return max;
    }

    public int totalNodos() { return contar(raiz); }

    private int contar(Nodo n) {
        int total = 1;
        for (Nodo h : n.getHijos()) total += contar(h);
        return total;
    }

    public List<Comunidad> recorridoProfundidad() {
        List<Comunidad> orden = new ArrayList<>();
        preorden(raiz, orden);
        return orden;
    }

    private void preorden(Nodo n, List<Comunidad> orden) {
        orden.add(n.getDato());
        for (Nodo h : n.getHijos()) preorden(h, orden);
    }

    public List<Comunidad> recorridoPorNiveles() {
        List<Comunidad> orden = new ArrayList<>();
        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();
            orden.add(actual.getDato());
            cola.addAll(actual.getHijos());
        }
        return orden;
    }

    public boolean agregarMiembro(String idComunidad, Usuario usuario) {
        Comunidad c = buscar(idComunidad);
        return c != null && c.agregarMiembro(usuario);
    }

    public List<Comunidad> comunidadesDe(Usuario usuario) {
        List<Comunidad> resultado = new ArrayList<>();
        for (Comunidad c : recorridoProfundidad()) {
            if (c.tieneMiembro(usuario)) resultado.add(c);
        }
        return resultado;
    }

    public List<Comunidad> comunidadesCompartidas(Usuario a, Usuario b) {
        List<Comunidad> resultado = new ArrayList<>();
        for (Comunidad c : recorridoProfundidad()) {
            if (c.tieneMiembro(a) && c.tieneMiembro(b)) resultado.add(c);
        }
        return resultado;
    }
}
