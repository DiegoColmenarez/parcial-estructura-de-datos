package org.com.structure;

import org.com.model.Usuario;

import java.util.*;

public class SeguimientoGrafo {

    private final Map<Usuario, List<Usuario>> adyacencias = new LinkedHashMap<>();

    public boolean agregarUsuario(Usuario usuario) {
        if (adyacencias.containsKey(usuario)) return false;
        adyacencias.put(usuario, new ArrayList<>());
        return true;
    }

    public boolean existe(Usuario usuario) { return adyacencias.containsKey(usuario); }

    public boolean eliminarUsuario(Usuario usuario) {
        if (!existe(usuario)) return false;
        adyacencias.remove(usuario);
        for (List<Usuario> seguidos : adyacencias.values()) {
            seguidos.remove(usuario);
        }
        return true;
    }

    public boolean seguir(Usuario a, Usuario b) {
        if (!existe(a) || !existe(b)) return false;
        if (a.equals(b)) return false;
        if (adyacencias.get(a).contains(b)) return false;
        adyacencias.get(a).add(b);
        return true;
    }

    public boolean dejarDeSeguir(Usuario a, Usuario b) {
        if (!existe(a)) return false;
        return adyacencias.get(a).remove(b);
    }

    public List<Usuario> seguidosPor(Usuario usuario) {
        if (!existe(usuario)) return new ArrayList<>();
        return new ArrayList<>(adyacencias.get(usuario));
    }

    public List<Usuario> seguidoresDe(Usuario usuario) {
        List<Usuario> resultado = new ArrayList<>();
        for (Map.Entry<Usuario, List<Usuario>> usuarioListEntry : adyacencias.entrySet()) {
            if (usuarioListEntry.getValue().contains(usuario)){
                resultado.add(usuarioListEntry.getKey());
            }
        }
        return resultado;
    }

    public static Map<Usuario, Integer> recorrerBFS(SeguimientoGrafo grafo, Usuario inicio) {
        Map<Usuario, Integer> nivel = new LinkedHashMap<>();
        if (!grafo.existe(inicio)) return nivel;

        Queue<Usuario> cola = new LinkedList<>();
        nivel.put(inicio, 0);
        cola.add(inicio);

        while (!cola.isEmpty()) {
            Usuario actual = cola.poll();
            for (Usuario vecino : grafo.seguidosPor(actual)) {
                if (!nivel.containsKey(vecino)) {
                    nivel.put(vecino, nivel.get(actual) + 1);
                    cola.add(vecino);
                }
            }
        }
        return nivel;
    }

    public static List<Usuario> recorrerDFS(SeguimientoGrafo grafo, Usuario inicio) {
        List<Usuario> orden = new ArrayList<>();
        if (!grafo.existe(inicio)) return orden;
        Set<Usuario> visitados = new HashSet<>();
        visitar(grafo, inicio, visitados, orden);
        return orden;
    }

    private static void visitar(SeguimientoGrafo grafo, Usuario actual, Set<Usuario> visitados, List<Usuario> orden) {
        visitados.add(actual);
        orden.add(actual);
        for (Usuario vecino : grafo.seguidosPor(actual)) {
            if (!visitados.contains(vecino)) {
                visitar(grafo, vecino, visitados, orden);
            }
        }
    }

    public boolean sigueA(Usuario a, Usuario b) {
        return existe(a) && adyacencias.get(a).contains(b);
    }

    public int gradoSalida(Usuario usuario) { return seguidosPor(usuario).size(); }

    public int gradoEntrada(Usuario usuario) { return seguidoresDe(usuario).size(); }

    public List<Usuario> usuarios() { return new ArrayList<>(adyacencias.keySet()); }

    public int totalUsuarios() { return adyacencias.size(); }

    public int totalConexiones() {
        int total = 0;
        for (List<Usuario> list : adyacencias.values()) total += list.size();
        return total;
    }
}
