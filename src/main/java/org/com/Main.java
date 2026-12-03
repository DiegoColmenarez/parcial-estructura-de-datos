package org.com;

import org.com.model.Comunidad;
import org.com.structure.ArbolComunidades;
import org.com.structure.SeguimientoGrafo;
import org.com.view.Menu;

public class Main {
    static void main(String[] args) {
        SeguimientoGrafo grafo = new SeguimientoGrafo();
        ArbolComunidades arbol = new ArbolComunidades(new Comunidad("red", "Red Social"));
hi
        DatosPrueba.cargar(grafo, arbol);
        new Menu(grafo, arbol).iniciar();
    }
}