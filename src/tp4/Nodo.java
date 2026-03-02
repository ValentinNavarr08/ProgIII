package ProgramacionIII.tp4;

public class Nodo {

    private Integer id;
    private String color;

    public Nodo(Integer id){
        this.id = id;
        this.color = "BLANCO";
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean esBlanco(){
        if (this.color == "BLANCO")
            return true;
        else return false;
    }

    public boolean esAmarillo(){
        if (this.color == "AMARILLO")
            return true;
        else return false;
    }

    public boolean esNegro(){
        if (this.color == "NEGRO")
            return true;
        else return false;
    }


}
