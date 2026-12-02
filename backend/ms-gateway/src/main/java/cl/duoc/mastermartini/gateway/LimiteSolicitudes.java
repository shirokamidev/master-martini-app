package cl.duoc.mastermartini.gateway;

import java.util.HashMap;
import java.util.Map;

final class LimiteSolicitudes {

    private final Map<String, Ventana> ventanas = new HashMap<>();
    private final int maximoClaves;

    LimiteSolicitudes(int maximoClaves) {
        this.maximoClaves = maximoClaves;
    }

    synchronized boolean permitir(String clave, int maximo, long duracion, long ahora) {
        Ventana ventana = ventanas.get(clave);
        if (ventana == null || ahora - ventana.inicio >= duracion) {
            if (ventanas.size() >= maximoClaves) {
                ventanas.values().removeIf(v -> ahora - v.inicio >= v.duracion);
            }
            if (!ventanas.containsKey(clave) && ventanas.size() >= maximoClaves) {
                return false;
            }
            ventana = new Ventana(ahora, duracion);
            ventanas.put(clave, ventana);
        }
        if (ventana.cantidad >= maximo) {
            return false;
        }
        ventana.cantidad++;
        return true;
    }

    private static final class Ventana {
        private final long inicio;
        private final long duracion;
        private int cantidad;

        private Ventana(long inicio, long duracion) {
            this.inicio = inicio;
            this.duracion = duracion;
        }
    }
}
