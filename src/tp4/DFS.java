package ProgramacionIII.tp4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class DFS {

    private Grafo grafo;
    private ArrayList<Integer> encontrados;
    private int tiempo;
    private ArrayList<String> tiempoEncontrado;

    public DFS(Grafo grafooriginal){
        this.grafo = grafooriginal;
        this.encontrados = new ArrayList<>();
        this.tiempoEncontrado = new ArrayList<>();
    }

    public void comenzarRecorrido(int nInicio){
        //tiempo 0
        this.tiempo =0;
        //visita todos los vertices
        Iterator i= grafo.obtenerVertices();
        for (Iterator it =i; it.hasNext();) {
            Integer nodo = (Integer) it.next();
            if(!encontrados.contains(nodo)){
                visitar(nodo);
            }
        }

    }

    private void visitar(int nodo){
        System.out.println(nodo);
        //lo pone en amarillo
        /*this.blancos.remove(nodo);
        this.amarillos.add(nodo);*/

        //le asigna el tiempo encontrado
        this.tiempo = this.tiempo+1;
        this.tiempoEncontrado.add("Nodo+ "+nodo+" encontado en tiempo: "+tiempo);


        //recorre adyasentes
        Iterator i= grafo.obtenerAdyacentes(nodo);
        for (Iterator it =i; it.hasNext();) {
            Integer nodoAd = (Integer) it.next();
            if(!encontrados.contains(nodoAd)){
                visitar(nodoAd);
            }
        }

        //lo pone en negro
        encontrados.add(nodo);
        this.tiempo = this.tiempo+1;
    }
}
