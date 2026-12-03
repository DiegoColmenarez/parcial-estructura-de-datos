package org.com.view;

import org.com.model.Comunidad;
import org.com.model.Usuario;
import org.com.structure.ArbolComunidades;
import org.com.structure.Nodo;
import org.com.structure.SeguimientoGrafo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Visualizador {

    private Visualizador() { }

    public static void titulo(String texto) {
        System.out.println("\n=== " + texto + " ===");
    }

    public static void mensaje(String texto) {
        System.out.println(texto);
    }

    private static String unir(List<?> elementos) {
        if (elementos.isEmpty()) return "(ninguno)";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < elementos.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(elementos.get(i));
        }
        return sb.toString();
    }

    public static void mostrarIdsUsuarios(SeguimientoGrafo grafo) {
        List<String> ids = new ArrayList<>();
        for (Usuario u : grafo.usuarios()) ids.add(u.getId());
        System.out.println("Usuarios disponibles: " + unir(ids));
    }

    public static void mostrarIdsComunidades(ArbolComunidades arbol) {
        List<String> ids = new ArrayList<>();
        for (Comunidad c : arbol.recorridoProfundidad()) ids.add(c.getId());
        System.out.println("Comunidades disponibles: " + unir(ids));
    }

    public static void mostrarArbol(ArbolComunidades arbol) {
        titulo("Estructura de comunidades");
        System.out.println(arbol.getRaiz().getDato().getNombre());
        dibujarHijos(arbol.getRaiz(), "");
        System.out.println("Total de nodos: " + arbol.totalNodos()
                + " | Altura del árbol: " + arbol.altura());
    }

    private static void dibujarHijos(Nodo nodo, String prefijo) {
        List<Nodo> hijos = nodo.getHijos();
        for (int i = 0; i < hijos.size(); i++) {
            boolean ultimo = (i == hijos.size() - 1);
            System.out.println(prefijo + (ultimo ? "└── " : "├── ")
                    + hijos.get(i).getDato().getNombre());
            dibujarHijos(hijos.get(i), prefijo + (ultimo ? "    " : "│   "));
        }
    }

    public static void mostrarRecorridosArbol(ArbolComunidades arbol) {
        titulo("Recorrido en profundidad (preorden)");
        System.out.println(unir(arbol.recorridoProfundidad()));
        System.out.println("-> Cada comunidad aparece justo antes de sus subcomunidades.");

        titulo("Recorrido por niveles");
        Map<Integer, List<Comunidad>> porNivel = new LinkedHashMap<>();
        for (Comunidad c : arbol.recorridoPorNiveles()) {
            porNivel.computeIfAbsent(arbol.nivel(c.getId()), k -> new ArrayList<>()).add(c);
        }
        for (Map.Entry<Integer, List<Comunidad>> e : porNivel.entrySet()) {
            System.out.println("Nivel " + e.getKey() + ": " + unir(e.getValue()));
        }
        System.out.println("-> Primero lo más cercano a la raíz, luego los niveles inferiores.");
    }

    public static void mostrarBusqueda(String id, Comunidad encontrada) {
        if (encontrada == null) {
            System.out.println("No existe ninguna comunidad con id '" + id + "'.");
        } else {
            System.out.println("Encontrada: " + encontrada.getNombre()
                    + " (id: " + encontrada.getId() + ", miembros: "
                    + encontrada.getMiembros().size() + ")");
        }
    }

    public static void mostrarNivelYAltura(ArbolComunidades arbol, String id) {
        if (arbol.buscar(id) == null) {
            System.out.println("No existe ninguna comunidad con id '" + id + "'.");
            return;
        }
        System.out.println("Comunidad: " + arbol.buscar(id));
        System.out.println("Nivel: " + arbol.nivel(id) + " (la raíz es el nivel 0)");
        System.out.println("Altura de su subárbol: " + arbol.altura(id));
        System.out.println("Altura de todo el árbol: " + arbol.altura());
    }

    public static void mostrarHijosYPadre(ArbolComunidades arbol, String id) {
        if (arbol.buscar(id) == null) {
            System.out.println("No existe ninguna comunidad con id '" + id + "'.");
            return;
        }
        Comunidad padre = arbol.padre(id);
        System.out.println("Comunidad: " + arbol.buscar(id));
        System.out.println("Pertenece a: " + (padre == null ? "(es la raíz)" : padre));
        System.out.println("Subcomunidades directas: " + unir(arbol.hijos(id)));
    }

    public static void mostrarComunidadesDe(ArbolComunidades arbol, Usuario u) {
        System.out.println("Comunidades de " + u + ": " + unir(arbol.comunidadesDe(u)));
    }

    public static void mostrarSeguimiento(SeguimientoGrafo grafo, Usuario u) {
        titulo("Seguimiento de " + u);
        System.out.println("Sigue a (" + grafo.gradoSalida(u) + "): " + unir(grafo.seguidosPor(u)));
        System.out.println("Lo siguen (" + grafo.gradoEntrada(u) + "): " + unir(grafo.seguidoresDe(u)));
        System.out.println("Grado de salida: " + grafo.gradoSalida(u)
                + " | Grado de entrada: " + grafo.gradoEntrada(u));
    }

    public static void mostrarRed(SeguimientoGrafo grafo) {
        titulo("Red de seguimiento (lista de adyacencia)");
        for (Usuario u : grafo.usuarios()) {
            System.out.printf("%-10s -> %-45s [sale %d | entra %d]%n",
                    u, unir(grafo.seguidosPor(u)), grafo.gradoSalida(u), grafo.gradoEntrada(u));
        }
        System.out.println("Usuarios: " + grafo.totalUsuarios()
                + " | Conexiones: " + grafo.totalConexiones());
    }

    public static void mostrarSigueA(SeguimientoGrafo grafo, Usuario a, Usuario b) {
        System.out.println(grafo.sigueA(a, b)
                ? a + " SÍ sigue a " + b + " (existe la conexión " + a + " -> " + b + ")"
                : a + " NO sigue a " + b + " (no existe la conexión " + a + " -> " + b + ")");
        System.out.println("En sentido contrario, " + b + (grafo.sigueA(b, a) ? " SÍ" : " NO")
                + " sigue a " + a + ".");
    }

    public static void mostrarBFS(SeguimientoGrafo grafo, Usuario inicio) {
        titulo("BFS (por niveles) desde " + inicio);
        Map<Usuario, Integer> niveles = SeguimientoGrafo.recorrerBFS(grafo, inicio);
        Map<Integer, List<Usuario>> porNivel = new LinkedHashMap<>();
        for (Map.Entry<Usuario, Integer> e : niveles.entrySet()) {
            porNivel.computeIfAbsent(e.getValue(), k -> new ArrayList<>()).add(e.getKey());
        }
        for (Map.Entry<Integer, List<Usuario>> e : porNivel.entrySet()) {
            System.out.println("Nivel " + e.getKey() + ": " + unir(e.getValue()));
        }
        System.out.println("Orden de visita: " + unir(new ArrayList<>(niveles.keySet())));
    }

    public static void mostrarDFS(SeguimientoGrafo grafo, Usuario inicio) {
        titulo("DFS (en profundidad) desde " + inicio);
        System.out.println("Orden de visita: " + unir(SeguimientoGrafo.recorrerDFS(grafo, inicio)));
    }

    public static void mostrarGradosSeparacion(SeguimientoGrafo grafo, Usuario a, Usuario b) {
        Integer distancia = SeguimientoGrafo.recorrerBFS(grafo, a).get(b);
        if (distancia == null) {
            System.out.println("No hay camino de " + a + " hacia " + b
                    + ": siguiendo las flechas no se puede llegar.");
        } else {
            System.out.println("Hay camino de " + a + " hacia " + b
                    + ": " + distancia + " salto(s) como mínimo.");
        }
    }

    public static void mostrarSugerencias(Usuario x, Map<Usuario, List<Comunidad>> sugerencias) {
        titulo("Sugerencias para " + x);
        if (sugerencias.isEmpty()) {
            System.out.println("No hay sugerencias: nadie a dos saltos comparte comunidad con " + x + ".");
            return;
        }
        for (Map.Entry<Usuario, List<Comunidad>> e : sugerencias.entrySet()) {
            System.out.println("- " + e.getKey() + " (comparten: " + unir(e.getValue()) + ")");
        }
    }

    public static void mostrarInformacionCompleta(SeguimientoGrafo grafo, ArbolComunidades arbol) {
        mostrarArbol(arbol);

        titulo("Miembros por comunidad");
        for (Comunidad c : arbol.recorridoProfundidad()) {
            if (!c.getMiembros().isEmpty()) {
                System.out.println(c + ": " + unir(c.getMiembros()));
            }
        }
        mostrarRed(grafo);
    }
}