package ec.edu.espoch.tareapoo5.objetos;

public abstract class Vehiculo {

    private double velocidad;
    private int tiempo;
    private int id;

    public Vehiculo(double velocidad, int tiempo) {
        this.velocidad = velocidad;
        this.tiempo = tiempo;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public int getTiempo() {
        return tiempo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public abstract void transportar();

}
