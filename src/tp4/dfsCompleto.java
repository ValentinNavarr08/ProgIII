package ProgramacionIII.tp4;

import sun.awt.image.ImageWatched;
import sun.rmi.runtime.NewThreadAction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

public class dfsCompleto {
    private Grafo grafo;
    private ArrayList<Integer> negros;
    private HashMap<Integer,Integer> amarillos;
    private int tiempo;
    private ArrayList<String> tiempoEncontrado;

    public dfsCompleto(Grafo grafooriginal){
        this.grafo = grafooriginal;
        this.negros = new ArrayList<>();
        this.amarillos = new HashMap<>();
        this.tiempoEncontrado = new ArrayList<>();
    }

    public void comenzarRecorrido(int nInicio){
        //tiempo 0
        this.tiempo =0;
        //visita todos los vertices
        Iterator i= grafo.obtenerVertices();
        for (Iterator it =i; it.hasNext();) {
            Integer nodo = (Integer) it.next();
            if(!negros.contains(nodo)){
                visitar(nodo);
            }
        }

    }

    private void visitar(int nodo){
        System.out.println(nodo);
        //lo pone en amarillo
        this.amarillos.put(nodo,nodo);

        //le asigna el tiempo encontrado
        this.tiempo = this.tiempo+1;
        this.tiempoEncontrado.add("Nodo+ "+nodo+" encontado en tiempo: "+tiempo);


        //recorre adyasentes
        Iterator i= grafo.obtenerAdyacentes(nodo);
        for (Iterator it =i; it.hasNext();) {
            Integer nodoAd = (Integer) it.next();
            if(!negros.contains(nodoAd) && !amarillos.containsKey(nodoAd)){
                visitar(nodoAd);
            }
            else if(amarillos.containsKey(nodoAd)){
                System.out.println("hay ciclo");
            }
        }

        //lo pone en negro

        if (amarillos.containsKey(nodo)) {
            amarillos.remove(nodo);
        }
        negros.add(nodo);
        this.tiempo = this.tiempo+1;
    }
}
