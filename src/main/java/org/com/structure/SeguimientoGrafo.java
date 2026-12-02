package org.com.structure;

import org.com.model.Usuario;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
}
