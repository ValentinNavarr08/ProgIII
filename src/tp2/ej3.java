package ProgramacionIII.tp2;
import java.util.ArrayList;

public class ej3 {

    public static int convertiBinaro(int n){
        System.out.println(n%2);
        if (n < 0)
            n = Math.abs(n);
        if (n == 0){
            return 0;
        }
        else if(n != 1){
            return convertiBinaro(n/2);
        }
        else {
            System.out.println("-");
            return 1;
        }
    }

    public static ArrayList<Integer> secuenciaFibo(int cantnumeros, ArrayList<Integer> suc){

        if(cantnumeros > 0){
            Integer sigElem= (suc.get(suc.size()-2) + (suc.get(suc.size()-1)));
            suc.add(sigElem);
            return secuenciaFibo(cantnumeros-1, suc);
        }
        else{
            return suc;
        }

    }

    public static void main(String[] args) {
  /*      int numero = -40;
        convertiBinaro(numero);*/

        ArrayList<Integer> inicial= new ArrayList<Integer>();
        inicial.add(0);
        inicial.add(1);

        ArrayList<Integer> sucesionCompleta = secuenciaFibo(100,inicial);
       /* System.out.println(sucesionCompleta);*/

        int contador = 0;
        for (Integer elem: sucesionCompleta){
            System.out.println("[" + contador+"] ->   "+ elem);
            contador++;
        }
    }

}
