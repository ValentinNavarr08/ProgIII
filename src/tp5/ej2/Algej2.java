package ProgramacionIII.tp5.ej2;

import javax.naming.ldap.HasControls;
import java.util.ArrayList;
import java.util.HashMap;

public class Algej2 {
    private HashMap<String,ArrayList> soluciones;
    private int n;
    private int CantSolucion;

    public Algej2(int n){
        this.soluciones = new HashMap();
        this.n = n;
        this.CantSolucion = 0;
    }

    public HashMap<String,ArrayList> getSoluciones(ArrayList<Integer> set) {
        ArrayList sParcial = new ArrayList();
        for(int i = 0; i < set.size(); i++){
            sParcial.add(false);
        }
        this.buscarBack(0,new ArrayList<>(set),sParcial);
        System.out.println(this.CantSolucion);
        return this.soluciones;
    }

    private ArrayList buscarBack(int pos, ArrayList<Integer> set, ArrayList<Boolean> sParcial) {
            int valor = this.getSuma(set,sParcial);
            if(valor == this.n){
                return soluciones.put(String.valueOf(sParcial.hashCode()), new ArrayList<>(sParcial));
            }
            else{
                    if(!podar(set,sParcial)){
                        for(int i=pos; i<set.size(); i++){
                            sParcial.set(i,true);
                            this.buscarBack(i+1,set,sParcial);
                            if(sParcial.size()-1 == i){
                                this.CantSolucion++;
                            }
                            sParcial.set(i,false);
                        }



                    }
                return sParcial;
            }
    }

    private int getSuma(ArrayList<Integer> set, ArrayList<Boolean> boolano) {
        int suma=0;
        for(int i=0; i<boolano.size();i++){
            if(boolano.get(i) == true && i < set.size()){
                suma+=set.get(i);
            }
        }
        return suma;
    }
    private boolean podar(ArrayList<Integer> set, ArrayList<Boolean> arreglo){
        return this.getSuma(set,arreglo) > this.n;
    }
}
