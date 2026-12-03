package org.com.view;

import org.com.model.Comunidad;
import org.com.model.Usuario;
import org.com.structure.ArbolComunidades;
import org.com.structure.SeguimientoGrafo;
import org.com.structure.service.ServicioSugerencia;
import java.util.Scanner;

public class Menu {

    private final SeguimientoGrafo grafo;
    private final ArbolComunidades arbol;
    private final ServicioSugerencia sugerencias;
    private final Scanner entrada = new Scanner(System.in);

    public Menu(SeguimientoGrafo grafo, ArbolComunidades arbol) {
        this.grafo = grafo;
        this.arbol = arbol;
        this.sugerencias = new ServicioSugerencia(grafo, arbol);
    }

    public void iniciar() {
        int opcion = -1;
        while (opcion != 0) {
            mostrarOpciones();
            opcion = leerEntero("Elige una opción: ");
            ejecutar(opcion);
        }
        Visualizador.mensaje("¡Hasta pronto!");
    }

    private void mostrarOpciones() {
        System.out.println("\n================ RED SOCIAL ================");
        System.out.println("--- Comunidades (árbol) ---");
        System.out.println(" 1. Crear comunidad o subcomunidad");
        System.out.println(" 2. Mostrar estructura de comunidades");
        System.out.println(" 3. Buscar comunidad");
        System.out.println(" 4. Mostrar recorridos de las comunidades");
        System.out.println(" 5. Consultar nivel y altura de una comunidad");
        System.out.println(" 6. Consultar comunidad padre y subcomunidades");
        System.out.println(" 7. Renombrar comunidad");
        System.out.println(" 8. Eliminar comunidad");
        System.out.println(" 9. Unir usuario a una comunidad");
        System.out.println("10. Ver comunidades de un usuario");
        System.out.println("--- Seguimiento (grafo) ---");
        System.out.println("11. Registrar usuario");
        System.out.println("12. Seguir a un usuario");
        System.out.println("13. Dejar de seguir a un usuario");
        System.out.println("14. Ver a quién sigue y quién sigue a un usuario");
        System.out.println("15. Verificar si un usuario sigue a otro");
        System.out.println("16. Explorar la red por niveles (BFS)");
        System.out.println("17. Explorar la red en profundidad (DFS)");
        System.out.println("18. Calcular grados de separación entre dos usuarios");
        System.out.println("19. Sugerir a quién seguir");
        System.out.println("20. Eliminar usuario");
        System.out.println("--- General ---");
        System.out.println("21. Mostrar información completa del sistema");
        System.out.println(" 0. Salir");
    }

    private void ejecutar(int opcion) {
        switch (opcion) {
            case 1:  crearComunidad(); break;
            case 2:  Visualizador.mostrarArbol(arbol); break;
            case 3:  buscarComunidad(); break;
            case 4:  Visualizador.mostrarRecorridosArbol(arbol); break;
            case 5:  Visualizador.mostrarNivelYAltura(arbol, pedirIdComunidad()); break;
            case 6:  Visualizador.mostrarHijosYPadre(arbol, pedirIdComunidad()); break;
            case 7:  renombrarComunidad(); break;
            case 8:  eliminarComunidad(); break;
            case 9:  unirUsuarioAComunidad(); break;
            case 10: verComunidadesDeUsuario(); break;
            case 11: registrarUsuario(); break;
            case 12: seguir(); break;
            case 13: dejarDeSeguir(); break;
            case 14: verSeguimiento(); break;
            case 15: verificarSeguimiento(); break;
            case 16: ejecutarBFS(); break;
            case 17: ejecutarDFS(); break;
            case 18: gradosDeSeparacion(); break;
            case 19: sugerir(); break;
            case 20: eliminarUsuario(); break;
            case 21: Visualizador.mostrarInformacionCompleta(grafo, arbol); break;
            case 0:  break;
            default: Visualizador.mensaje("Opción no válida.");
        }
    }

    private void crearComunidad() {
        Visualizador.mostrarIdsComunidades(arbol);
        String idPadre = leerTexto("Id de la comunidad padre: ");
        String id = leerTexto("Id de la nueva comunidad: ");
        String nombre = leerTexto("Nombre de la nueva comunidad: ");
        if (arbol.insertar(idPadre, new Comunidad(id, nombre))) {
            Visualizador.mensaje("Comunidad creada en el nivel " + arbol.nivel(id) + ".");
        } else {
            Visualizador.mensaje("No se pudo crear: el padre no existe o el id ya está en uso.");
        }
    }

    private void buscarComunidad() {
        String id = leerTexto("Id de la comunidad a buscar: ");
        Visualizador.mostrarBusqueda(id, arbol.buscar(id));
    }

    private void renombrarComunidad() {
        String id = pedirIdComunidad();
        String nombre = leerTexto("Nuevo nombre: ");
        Visualizador.mensaje(arbol.modificarNombre(id, nombre)
                ? "Nombre actualizado; la comunidad conserva su lugar y sus miembros."
                : "No existe esa comunidad.");
    }

    private void eliminarComunidad() {
        String id = pedirIdComunidad();
        if (arbol.eliminar(id)) {
            Visualizador.mensaje("Comunidad eliminada.");
        } else {
            Visualizador.mensaje("No se pudo eliminar: no existe, es la raíz o todavía tiene subcomunidades.");
        }
    }

    private void unirUsuarioAComunidad() {
        Usuario u = pedirUsuario();
        if (u == null) return;
        String idComunidad = pedirIdComunidad();
        Visualizador.mensaje(arbol.agregarMiembro(idComunidad, u)
                ? u + " ahora es miembro de la comunidad."
                : "No se pudo: la comunidad no existe o " + u + " ya es miembro.");
    }

    private void verComunidadesDeUsuario() {
        Usuario u = pedirUsuario();
        if (u != null) Visualizador.mostrarComunidadesDe(arbol, u);
    }

    private void registrarUsuario() {
        String id = leerTexto("Id del usuario (sin espacios): ");
        String nombre = leerTexto("Nombre: ");
        Visualizador.mensaje(grafo.agregarUsuario(new Usuario(id, nombre))
                ? "Usuario registrado."
                : "Ya existe un usuario con ese id.");
    }

    private void seguir() {
        Usuario a = pedirUsuario("Usuario que va a seguir");
        Usuario b = pedirUsuario("Usuario a seguir");
        if (a == null || b == null) return;
        Visualizador.mensaje(grafo.seguir(a, b)
                ? a + " ahora sigue a " + b + " (conexión " + a + " -> " + b + ")."
                : "No se pudo: ya lo sigue o es el mismo usuario.");
    }

    private void dejarDeSeguir() {
        Usuario a = pedirUsuario("Usuario que deja de seguir");
        Usuario b = pedirUsuario("Usuario al que deja de seguir");
        if (a == null || b == null) return;
        Visualizador.mensaje(grafo.dejarDeSeguir(a, b)
                ? a + " dejó de seguir a " + b + "."
                : a + " no seguía a " + b + ".");
    }

    private void verSeguimiento() {
        Usuario u = pedirUsuario();
        if (u != null) Visualizador.mostrarSeguimiento(grafo, u);
    }

    private void verificarSeguimiento() {
        Usuario a = pedirUsuario("Primer usuario");
        Usuario b = pedirUsuario("Segundo usuario");
        if (a != null && b != null) Visualizador.mostrarSigueA(grafo, a, b);
    }

    private void ejecutarBFS() {
        Usuario u = pedirUsuario();
        if (u != null) Visualizador.mostrarBFS(grafo, u);
    }

    private void ejecutarDFS() {
        Usuario u = pedirUsuario();
        if (u != null) Visualizador.mostrarDFS(grafo, u);
    }

    private void gradosDeSeparacion() {
        Usuario a = pedirUsuario("Usuario de origen");
        Usuario b = pedirUsuario("Usuario de destino");
        if (a != null && b != null) Visualizador.mostrarGradosSeparacion(grafo, a, b);
    }

    private void sugerir() {
        Usuario u = pedirUsuario();
        if (u != null) Visualizador.mostrarSugerencias(u, sugerencias.sugerirA(u));
    }

    private void eliminarUsuario() {
        Usuario u = pedirUsuario();
        if (u == null) return;
        for (Comunidad c : arbol.comunidadesDe(u)) c.quitarMiembro(u);
        grafo.eliminarUsuario(u);
        Visualizador.mensaje(u + " fue eliminado de la red y de sus comunidades.");
    }

    private Usuario pedirUsuario() { return pedirUsuario("Usuario"); }

    private Usuario pedirUsuario(String etiqueta) {
        Visualizador.mostrarIdsUsuarios(grafo);
        String id = leerTexto(etiqueta + " (id): ");
        for (Usuario u : grafo.usuarios()) {
            if (u.getId().equals(id)) return u;
        }
        Visualizador.mensaje("No existe ningún usuario con id '" + id + "'.");
        return null;
    }

    private String pedirIdComunidad() {
        Visualizador.mostrarIdsComunidades(arbol);
        return leerTexto("Id de la comunidad: ");
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.hasNextLine() ? entrada.nextLine().trim() : "";
    }

    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        if (!entrada.hasNextLine()) return 0;
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}