package ProgramacionIII.tp5.ej2;



import java.util.ArrayList;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> dataset = new ArrayList<>();
        dataset.add(1);
        dataset.add(2);
        dataset.add(3);
        dataset.add(9);
        dataset.add(4);
        dataset.add(5);
        dataset.add(10);
        dataset.add(11);

        Algej2 algoritmo = new Algej2(9);
        HashMap sol = algoritmo.getSoluciones(dataset);
        for(Object o: sol.keySet()){
            System.out.println(sol.get(o));
        }
    }
}