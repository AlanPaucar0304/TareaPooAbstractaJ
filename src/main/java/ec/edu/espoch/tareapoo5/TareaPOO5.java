package ec.edu.espoch.tareapoo5;

import ec.edu.espoch.tareapoo5.objetos.Avion;
import ec.edu.espoch.tareapoo5.objetos.Carro;
import ec.edu.espoch.tareapoo5.objetos.Moto;
import ec.edu.espoch.tareapoo5.objetos.Vehiculo;
import ec.edu.espoch.tareapoo5.objetos.Vehiculos;
import ec.edu.espoch.tareapoo5.sistema.SistemaTransporte;

public class TareaPOO5 {

    public static void main(String[] args) {
        Vehiculos vehiculos = new Vehiculos();
        Avion avion = new Avion();

        vehiculos.guardar(new Carro());
        vehiculos.guardar(new Moto());
        vehiculos.guardar(avion);

        SistemaTransporte sistema = new SistemaTransporte();
        double distancia;

        for (int i = 1; i <= 3; i++) {
            Vehiculo v = vehiculos.buscarPorId(i);
            System.out.println("Vehiculo " + i);
            v.transportar();
            System.out.println("Velocidad: " + v.getVelocidad() + " km/h");
            System.out.println("Tiempo: " + v.getTiempo() + " horas");

            if (i == 3) {
                distancia = sistema.calcularDistancia(avion.getVelocidad(), avion.getTiempo(), avion.getEficiencia());
                System.out.println("Eficiencia: " + avion.getEficiencia());
            } else {
                distancia = sistema.calcularDistancia(v.getVelocidad(), v.getTiempo());
            }

            System.out.println("Distancia Recorrida: " + distancia + " km");

            if (i == 2) {
                System.out.println("Distancia estimada Moto (1h): " + sistema.calcularDistancia(v.getVelocidad()) + " km");
            }
        }
    }
}