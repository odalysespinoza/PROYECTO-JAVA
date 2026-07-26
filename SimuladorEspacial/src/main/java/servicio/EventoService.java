package servicio;

import modelo.Destino;
import java.util.Random;

public class EventoService {
    private final Random random = new Random();

    public EventoResult generarEvento(Destino destino) {
        int rand = random.nextInt(20) + 1;
        String mensaje = "Ninguno";
        boolean afectaExito = false;
        double penalizacion = 0;

        if (rand <= 3) {
            if (rand == 1) {
                mensaje = "¡Viento favorable! Tiempo de viaje reducido.";
            } else if (rand == 2) {
                mensaje = "¡Descubrimiento de recursos en el camino! +10% de carga útil.";
            } else {
                mensaje = "¡Comunicaciones mejoradas! +5% de eficiencia.";
            }
        } else if (rand <= 8) {
            if (rand == 4) {
                mensaje = "Tormenta solar leve. Pérdida del 5% de delta-V.";
                afectaExito = true;
                penalizacion = 0.05;
            } else if (rand == 5) {
                mensaje = "Fallo en sistema de navegación. Retraso de 10 días.";
            } else if (rand == 6) {
                mensaje = "Pérdida de 5% de combustible por fuga.";
                afectaExito = true;
                penalizacion = 0.05;
            } else if (rand == 7) {
                mensaje = "Comunicaciones interrumpidas por 5 días.";
            } else {
                mensaje = "Panel solar dañado. -10% de energía.";
            }
        } else if (rand <= 12) {
            if (rand == 9 && destino.getId() == 3) {
                mensaje = "¡TORMENTA DE POLVO EN MARTE! +15% de delta-V requerido.";
                afectaExito = true;
                penalizacion = 0.15;
            } else if (rand == 10 && destino.getId() == 5) {
                mensaje = "¡RADIACIÓN EXTREMA EN EUROPA! -20% de eficiencia.";
                afectaExito = true;
                penalizacion = 0.20;
            } else if (rand == 11 && destino.getId() == 2) {
                mensaje = "Polvo lunar en paneles. -10% de energía.";
            } else {
                mensaje = "Micro-meteorito. Daños menores.";
            }
        } else if (rand <= 14) {
            if (rand == 13) {
                mensaje = "¡FALLA EN MOTOR PRINCIPAL! +25% de delta-V requerido.";
                afectaExito = true;
                penalizacion = 0.25;
            } else {
                mensaje = "Pérdida de 20% de oxígeno por fuga.";
            }
        }

        return new EventoResult(mensaje, afectaExito, penalizacion);
    }

    public static class EventoResult {
        public final String mensaje;
        public final boolean afectaExito;
        public final double penalizacion;

        public EventoResult(String mensaje, boolean afectaExito, double penalizacion) {
            this.mensaje = mensaje;
            this.afectaExito = afectaExito;
            this.penalizacion = penalizacion;
        }
    }
}