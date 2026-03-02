package ProgramacionIII.tp2;


public class ej4 {

    public static int encontrarelem(int pos, int[] array){
        if (pos >= array.length){
            return -1;
        }
        else if(array[pos] == pos){
            return pos;
        }
        else return encontrarelem(pos+1, array);
    }


    public static void main(String[] args) {

        int inicial[] = {-3, -1, 2, 5, 4, 6, 10};

        int elem = encontrarelem(0, inicial);
        System.out.println(elem);

    }
}
