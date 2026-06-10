package ec.edu.espoch.tareapoo5.objetos;

public class Avion extends Vehiculo {
    private double eficiencia;

    public Avion() {
        super(550.0, 2);
        this.eficiencia = 1.1;
    }

    public double getEficiencia() {
        return eficiencia;
    }

    @Override
    public void transportar() {
        System.out.println("El avion transporta productos grandes o internacionales de forma rapida por aire.");
    }
}