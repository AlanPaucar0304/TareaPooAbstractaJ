package ec.edu.espoch.tareapoo5.objetos;

public class Moto extends Vehiculo {
    public Moto() {
        super(90.0, 6);
    }

    @Override
    public void transportar() {
        System.out.println("La moto transporta productos pequeños rapidamente en areas urbanas.");
    }
}