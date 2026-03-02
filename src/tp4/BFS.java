package ProgramacionIII.tp4;

import java.util.*;

public class BFS {


    private ArrayList<Integer> visitados;
    private LinkedList<Integer> fila;

    public BFS(){
        this.fila = new LinkedList<>();
        this.visitados = new ArrayList<>();
    }

    public void comenzarRecorrido(Grafo grafo){
        fila.clear();

        Iterator ite = grafo.obtenerVertices();
        for (Iterator it =ite; it.hasNext();) {
            Integer nodo = (Integer) it.next();
            if (!visitados.contains(nodo)){
                visitar(grafo, nodo);
            }
        }

    }

    private void visitar(Grafo grafo, Integer nodo){
        fila.addLast(nodo);
        visitados.add(nodo);

        while (!fila.isEmpty()){
            Integer primero = (Integer) fila.getFirst();
            System.out.println(fila.getFirst());
            Iterator ite = grafo.obtenerAdyacentes(primero);
            for (Iterator it =ite; it.hasNext();){
                Integer nodito = (Integer) it.next();
                if (!visitados.contains(nodito)){
                    visitados.add(nodito);
                    fila.addLast(nodito);
                }
            }
            fila.removeFirst();
        }

    }
}
