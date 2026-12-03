package org.com;

import org.com.model.Comunidad;
import org.com.model.Usuario;
import org.com.structure.ArbolComunidades;
import org.com.structure.SeguimientoGrafo;

public class DatosPrueba {

    private DatosPrueba() { }

    public static void cargar(SeguimientoGrafo g, ArbolComunidades a) {
        cargarArbol(a);
        cargarUsuarios(g);
        cargarSeguimientos(g);
        cargarMembresias(g, a);
    }

    private static void cargarArbol(ArbolComunidades a) {
        String[][] comunidades = {
                {"red", "dep", "Deportes"}, {"dep", "fut", "Fútbol"},
                {"fut", "futcar", "Fútbol Cartagena"}, {"fut", "futeu", "Fútbol Europeo"},
                {"dep", "nat", "Natación"},
                {"red", "mus", "Música"}, {"mus", "rock", "Rock"},
                {"rock", "rockalt", "Rock Alternativo"}, {"rock", "rockcla", "Rock Clásico"},
                {"mus", "vall", "Vallenato"},
                {"red", "not", "Noticias"}, {"not", "tec", "Tecnología"},
                {"tec", "ia", "Inteligencia Artificial"}, {"not", "pol", "Política"},
                {"red", "gam", "Gaming"}, {"gam", "retro", "Videojuegos Retro"}
        };
        for (String[] c : comunidades) a.insertar(c[0], new Comunidad(c[1], c[2]));
    }

    private static void cargarUsuarios(SeguimientoGrafo g) {
        String[][] usuarios = {
                {"ana", "Ana"}, {"carlos", "Carlos"}, {"maria", "María"}, {"luis", "Luis"},
                {"sofia", "Sofía"}, {"pedro", "Pedro"}, {"laura", "Laura"}, {"andres", "Andrés"},
                {"valentina", "Valentina"}, {"camilo", "Camilo"}, {"daniela", "Daniela"},
                {"jorge", "Jorge"}, {"mateo", "Mateo"}
        };
        for (String[] u : usuarios) g.agregarUsuario(new Usuario(u[0], u[1]));
    }

    private static void cargarSeguimientos(SeguimientoGrafo g) {
        String[][] sigue = {
                {"ana", "carlos"}, {"ana", "maria"},
                {"carlos", "luis"}, {"carlos", "pedro"},
                {"maria", "luis"}, {"maria", "sofia"},
                {"luis", "maria"}, {"luis", "laura"},
                {"sofia", "andres"},
                {"pedro", "laura"}, {"pedro", "valentina"},
                {"laura", "camilo"},
                {"andres", "valentina"}, {"andres", "daniela"},
                {"valentina", "camilo"}, {"valentina", "daniela"},
                {"camilo", "jorge"},
                {"daniela", "jorge"}, {"daniela", "ana"},
                {"jorge", "sofia"},
                {"mateo", "ana"}
        };
        for (String[] s : sigue) g.seguir(buscar(g, s[0]), buscar(g, s[1]));
    }

    private static void cargarMembresias(SeguimientoGrafo g, ArbolComunidades a) {
        String[][] miembros = {
                {"futcar", "ana", "carlos", "pedro"},
                {"futeu", "luis", "camilo"},
                {"nat", "laura", "daniela"},
                {"rockalt", "ana", "sofia", "valentina"},
                {"rockcla", "maria", "jorge", "andres"},
                {"vall", "carlos", "mateo", "laura"},
                {"ia", "ana", "luis", "andres", "camilo"},
                {"pol", "maria", "jorge"},
                {"retro", "pedro", "valentina", "mateo", "daniela"}
        };
        for (String[] fila : miembros) {
            for (int i = 1; i < fila.length; i++) {
                a.agregarMiembro(fila[0], buscar(g, fila[i]));
            }
        }
    }

    private static Usuario buscar(SeguimientoGrafo g, String id) {
        for (Usuario u : g.usuarios()) if (u.getId().equals(id)) return u;
        throw new IllegalArgumentException("Usuario inexistente: " + id);
    }
}
