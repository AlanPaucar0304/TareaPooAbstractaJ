package ec.edu.espoch.tareapoo5.sistema;

public class SistemaTransporte {

    public double calcularDistancia(double velocidad) {
        return velocidad;
    }

    public double calcularDistancia(double velocidad, int tiempo) {
        return velocidad * tiempo;
    }

    public double calcularDistancia(double velocidad, int tiempo, double eficiencia) {
        return velocidad * tiempo * eficiencia;
    }
}
