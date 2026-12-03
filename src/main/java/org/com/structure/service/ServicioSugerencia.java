package org.com.structure.service;

import org.com.model.Comunidad;
import org.com.model.Usuario;
import org.com.structure.ArbolComunidades;
import org.com.structure.SeguimientoGrafo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ServicioSugerencia {

    private final SeguimientoGrafo grafo;
    private final ArbolComunidades arbol;

    public ServicioSugerencia(SeguimientoGrafo grafo, ArbolComunidades arbol) {
        this.grafo = grafo;
        this.arbol = arbol;
    }

    public Map<Usuario, List<Comunidad>> sugerirA(Usuario x) {
        Map<Usuario, List<Comunidad>> sugerencias = new LinkedHashMap<>();
        Map<Usuario, Integer> niveles = SeguimientoGrafo.recorrerBFS(grafo, x);

        for (Map.Entry<Usuario, Integer> e : niveles.entrySet()) {
            if (e.getValue() != 2) continue;
            List<Comunidad> compartidas = arbol.comunidadesCompartidas(x, e.getKey());
            if (!compartidas.isEmpty()) {
                sugerencias.put(e.getKey(), compartidas);
            }
        }
        return sugerencias;
    }
}
