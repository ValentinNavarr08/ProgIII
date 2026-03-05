package ProgramacionIII.examenes.backtracking.ejEventos;

import java.util.ArrayList;

public class Backtracking {

    private ArrayList<Boolean> mejorSol;
    private int cantEventosMejorSolucion;

    public Backtracking() {
        this.mejorSol = new ArrayList<>();
        this.cantEventosMejorSolucion = 0;
    }

    public ArrayList<Boolean> getSolucion(ArrayList<Evento> eventos){
        ArrayList<Boolean> sParcial = new ArrayList<>();
        for(Evento evento: eventos){
            sParcial.add(Boolean.FALSE);
        }
        this.operar(0, eventos,sParcial);
        return this.mejorSol;
    }

    private void operar(int pos, ArrayList<Evento> eventos,ArrayList<Boolean> sParcial){
        if(eventos.size() == pos){
            this.determinarMejor(eventos, sParcial);
        }
        else{
            for(int i=pos; i<eventos.size();i++){
                sParcial.set(i,true);
                this.operar(i+1,eventos,sParcial);
                sParcial.set(i,false);
            }
        }

    }

    private void determinarMejor(ArrayList<Evento> eventos, ArrayList<Boolean> sParcial){
        System.out.println(sParcial);
        int pos = 0;
        int cantEventos =0;
        boolean corta = true;

        while(pos < sParcial.size()-1 && corta){
            if(sParcial.get(pos) == Boolean.TRUE){
                cantEventos ++;
            }

            if(sParcial.get(pos) == Boolean.TRUE && sParcial.get(pos+1) == Boolean.TRUE){
                Evento anterior  = eventos.get(pos);
                Evento siguiente = eventos.get(pos+1);

                if (anterior.gethoraFin()<= siguiente.gethoraInicio()){
                    pos++;
                }
                else{
                    corta = false;
                }
            }
            else{
                pos++;
            }
        }


        if(pos == eventos.size()-1){
            // si llega a este punto y queda a lo ultimo del arreglo la solucion es Final (cumple las condiciones)
            if(this.cantEventosMejorSolucion < cantEventos){
                this.mejorSol.clear();
                this.mejorSol.addAll(sParcial);
                this.cantEventosMejorSolucion = cantEventos;
                System.out.println("entra mejor solucion");
            }
        }


    }

}
