package ProgramacionIII.examenes.backtracking.ejEventos;

public class Evento {
    private String nombre;
    private double horaInicio;
    private double horaFin;

    public Evento(String nombre, double horaInicio, double horaFin) {
        this.nombre = nombre;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double gethoraFin() {
        return horaFin;
    }

    public void sethoraFin(double horaFin) {
        this.horaFin = horaFin;
    }

    public double gethoraInicio() {
        return horaInicio;
    }

    public void sethoraInicio(double horaInicio) {
        this.horaInicio = horaInicio;
    }


    @Override
    public String toString() {
        return this.nombre+"inicio: "+this.horaInicio+"fin: "+this.horaFin;
    }
}
