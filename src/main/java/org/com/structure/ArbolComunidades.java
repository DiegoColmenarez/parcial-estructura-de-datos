package org.com.structure;

import org.com.model.Comunidad;

public class ArbolComunidades {

    private final Nodo raiz;

    public ArbolComunidades(Comunidad comunidadRaiz) {
        this.raiz = new Nodo(comunidadRaiz);
    }

    public Nodo getRaiz() { return raiz; }

}
