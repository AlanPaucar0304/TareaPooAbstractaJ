package ec.edu.espoch.tareapoo5.objetos;

public class Carro extends Vehiculo {
    public Carro() {
        super(135.0, 5);
    }

    @Override
    public void transportar() {
        System.out.println("El carro transporta productos por carretera de forma eficiente.");
    }
}