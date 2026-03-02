package ProgramacionIII.tp5;

import ProgramacionIII.tp4.GrafoDirigido;

import javax.lang.model.type.ArrayType;
import java.util.ArrayList;

public class main {
    public static void main(String args[]){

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
        grafito.agregarArco(5,6,22F);
        grafito.agregarArco(6,6+1,22F);
        grafito.agregarArco(8-1,8,22F);
        grafito.agregarArco(8,1,22F);
        // Obtengo el arco entre 1 y 2, y le pido la etiqueta
        Float etiqueta = grafito.obtenerArco(1, 2).getEtiqueta();
        Float etiqueta2 = grafito.obtenerArco(2, 4).getEtiqueta();

        encontrarSalida encontrar = new encontrarSalida();
        System.out.println(encontrar.buscarSalida(grafito, 1,8));


    }
}
