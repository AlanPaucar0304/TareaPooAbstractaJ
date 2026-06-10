package ec.edu.espoch.tareapoo5.objetos;

import ec.edu.espoch.tareapoo5.Interface.DaoVehiculo;

public class Vehiculos implements DaoVehiculo {
    private Vehiculo[] listaVehiculos;
    private int contador;

    public Vehiculos() {
        listaVehiculos = new Vehiculo[10];
        contador = 0;
    }

    @Override
    public boolean guardar(Vehiculo vehiculo) {
        vehiculo.setId(contador + 1);
        listaVehiculos[contador] = vehiculo;
        contador++;
        return true;
    }

    @Override
    public boolean actualizar(Vehiculo vehiculo) {
        for (int i = 0; i < contador; i++) {
            if (listaVehiculos[i].getId() == vehiculo.getId()) {
                listaVehiculos[i] = vehiculo;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        for (int i = 0; i < contador; i++) {
            if (listaVehiculos[i].getId() == id) {
                listaVehiculos[i] = null;
                contador--;
                return true;
            }
        }
        return false;
    }

    @Override
    public Vehiculo buscarPorId(int id) {
        for (int i = 0; i < contador; i++) {
            if (listaVehiculos[i].getId() == id) {
                return listaVehiculos[i];
            }
        }
        return null;
    }
}