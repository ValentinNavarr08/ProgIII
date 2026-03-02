package ProgramacionIII.tp4;

import javafx.geometry.VerticalDirection;

import javax.annotation.processing.SupportedSourceVersion;
import javax.swing.plaf.synth.SynthEditorPaneUI;
import java.util.Iterator;

public class Main {

    public static void main(String[] args) {

        // Creo un grafo dirigdo donde las etiquetas de los arcos son valores Float
        GrafoDirigido<Float> grafito = new GrafoDirigido<>();

        // Agrego los vertices 1 y 2
        for(int i=1; i<9; i++){
            grafito.agregarVertice(i);
        }

        // Genero un arco desde 1 hasta 2 con el valor de etiqueta 3
        grafito.agregarArco(1, 2, 3F);
        grafito.agregarArco(1, 3, 33F);
        grafito.agregarArco(1, 8, 8F);
        grafito.agregarArco(2,4,22F);
        grafito.agregarArco(4,5,22F);
        grafito.agregarArco(4,8,22F);
        grafito.agregarArco(8,1,22F);

        // Obtengo el arco entre 1 y 2, y le pido la etiqueta
        Float etiqueta = grafito.obtenerArco(1, 2).getEtiqueta();
        Float etiqueta2 = grafito.obtenerArco(2, 4).getEtiqueta();

        /*Arco a = grafito.obtenerArco(1, 2);

        Iterator it= grafito.obtenerVertices();
        System.out.println(it);


        for (Iterator iter = it; iter.hasNext();) {
            Integer ar = (Integer) iter.next();
            System.out.println(ar);
        }

        System.out.println(etiqueta);
        System.out.println(etiqueta2);// Debería imprimir 3
    */

    /*    DFS r1 = new DFS(grafito);
        r1.comenzarRecorrido(1);
*/

    /*    BFS r2= new BFS();
        r2.comenzarRecorrido(grafito);*/

        dfsCompleto r3 = new dfsCompleto(grafito);
        r3.comenzarRecorrido(1);
    }

}
