package ec.edu.espoch.tareapoo5.Interface;

import ec.edu.espoch.tareapoo5.objetos.Vehiculo;

public interface DaoVehiculo {

    boolean guardar(Vehiculo vehiculo);

    boolean actualizar(Vehiculo vehiculo);

    boolean eliminar(int id);

    Vehiculo buscarPorId(int id);
}
