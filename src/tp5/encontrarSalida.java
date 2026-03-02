package ProgramacionIII.tp5;

import ProgramacionIII.tp4.Grafo;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

public class encontrarSalida {

    private ArrayList<Integer> solucion;
    private ArrayList<Integer> visitado;

    public encontrarSalida() {
        this.solucion = new ArrayList<>();
        this.visitado = new ArrayList<>();
    }

    public ArrayList<Integer> buscarSalida(Grafo grafo, Integer nodoEntrada,Integer nodoSalida) {

        this.visitado.clear();
        this.solucion.clear();
        ArrayList<Integer> parcial= new ArrayList();
        parcial.add(nodoEntrada);
        visitado.add(nodoEntrada);

        this.recorreSoluciones(grafo, nodoEntrada, parcial, nodoSalida);

        return this.solucion;
    }

    private void recorreSoluciones(Grafo g, Integer nodo, ArrayList<Integer> solucionparcial, Integer salida) {
        if (nodo == salida) {
            int cantnodos = solucionparcial.size();
            if (cantnodos > this.solucion.size()) {
                this.solucion.clear();
                this.solucion.addAll(solucionparcial);
            }
        } else {
            Iterator ady = g.obtenerAdyacentes(nodo);
            for (Iterator it = ady; it.hasNext(); ) {
                Integer next = (Integer) it.next();
                if (!visitado.contains(next)){
                    visitado.add(next);
                    solucionparcial.add(next);
                    this.recorreSoluciones(g, next, solucionparcial, salida);
                    visitado.remove(next);
                    solucionparcial.remove(next);
                }

            }

        }
    }
}
