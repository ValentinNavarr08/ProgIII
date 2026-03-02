package ProgramacionIII.tp4;

import javax.swing.plaf.synth.SynthEditorPaneUI;
import java.util.ArrayList;
import java.util.HashMap;

import java.util.Iterator;
import java.util.Map;


public class GrafoDirigido<T> implements Grafo<T> {

    private int cantVertices;
    private int cantArcos;
    //creo un mapa diferente para cada elemento
    private HashMap<Integer, Integer> vertices;
    private HashMap<String,Arco> arcos;

    public GrafoDirigido() {
        this.cantVertices = 0;
        this.cantArcos = 0;
        vertices = new HashMap<>();
        arcos = new  HashMap<>();
    }

    @Override
    public void agregarVertice(int verticeId) {
        this.vertices.put(verticeId, verticeId);
        this.cantVertices++;
    }

    @Override
    public void borrarVertice(int verticeId) {
        this.vertices.remove(verticeId);
        this.cantVertices--;
    }

    @Override
    public void agregarArco(int verticeId1, int verticeId2, T etiqueta) {
        //creo el arco
        Arco arco = new Arco(verticeId1, verticeId2, etiqueta);

        // Genero una clave dependiendo de los vertices
        String clave = verticeId1 + "-" + verticeId2;

        arcos.put(clave, arco);
        this.cantArcos++;
    }

    @Override
    public void borrarArco(int verticeId1, int verticeId2) {
        String clave = verticeId1 + "-" + verticeId2;

        if(this.arcos.containsKey(clave)){
            this.arcos.remove(clave);
            this.cantArcos--;
        }
    }

    @Override
    public boolean contieneVertice(int verticeId) {
        return vertices.containsKey(verticeId);
    }

    @Override
    public boolean existeArco(int verticeId1, int verticeId2) {
        String clave = verticeId1 + "-" + verticeId2;
        return this.arcos.containsKey(clave);
    }

    @Override
    public Arco<T> obtenerArco(int verticeId1, int verticeId2) {
        String clave = verticeId1 + "-" + verticeId2;
        return arcos.get(clave);
    }

    @Override
    public int cantidadVertices() {
        return this.cantVertices;
    }

    @Override
    public int cantidadArcos() {
        return this.cantArcos;
    }

    @Override
    public Iterator<Integer> obtenerVertices() {
        ArrayList<Integer> copia = new ArrayList<>();
        for (Integer entry: vertices.values()) {
            copia.add(vertices.get(entry));
        }
        return copia.iterator();
    }

    @Override
    public Iterator<Integer> obtenerAdyacentes(int verticeId) {
        ArrayList<Integer> copia = new ArrayList<>();
        for (Arco<T> arco : arcos.values()) {
            if(arco.getVerticeOrigen() == verticeId){
                copia.add(arco.getVerticeDestino());
            }
        }
        return copia.iterator();
    }

    @Override
    public Iterator<Arco<T>> obtenerArcos() {
        ArrayList<Arco<T>> copia = new ArrayList<>();
        for (Arco<T> arco : arcos.values()) {
                copia.add(arco);
        }
        return copia.iterator();
    }

    public Iterator<Arco<T>> obtenerArcos(int verticeId){
        ArrayList<Arco<T>>  copia= new ArrayList<>();
        for (Arco<T> arco : arcos.values()) {
            if (arco.getVerticeOrigen() == verticeId || arco.getVerticeDestino() == verticeId) {
                copia.add(arco);
            }
        }
        return copia.iterator();
    }

}