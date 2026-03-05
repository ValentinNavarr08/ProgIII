package ProgramacionIII.examenes.backtracking.ejEventos;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Evento> eventos = new ArrayList<Evento>();
        for(int i = 0; i < 5; i++){
            Evento e = new Evento("E "+i, 1,0);
            eventos.add(e);
        }

        eventos.get(0).sethoraInicio(10.00);
        eventos.get(0).sethoraFin(11.00);

        eventos.get(1).sethoraInicio(11.00);
        eventos.get(1).sethoraFin(12.00);

        eventos.get(2).sethoraInicio(12.00);
        eventos.get(2).sethoraFin(14.00);

        eventos.get(3).sethoraInicio(13.00);
        eventos.get(3).sethoraFin(15.00);

        eventos.get(4).sethoraInicio(14.30);
        eventos.get(4).sethoraFin(20.00);

        Backtracking alg = new Backtracking();
        ArrayList solu = alg.getSolucion(eventos);

        for(int i = 0; i < solu.size(); i++){
            System.out.println(eventos.get(i));
            System.out.println(solu.get(i));
        }
    }
}
