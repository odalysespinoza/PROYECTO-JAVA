package servicio;

import modelo.*;
import java.util.*;

public class SimuladorService {
    private final List<Destino> destinos;
    private final List<VehiculoEspacial> vehiculos;
    private final Map<Destino, Colonia> colonias;
    private final List<Mision> historial;
    private int diasTranscurridos;
    private Mision misionPlanificada;  // NUEVO

    public SimuladorService() {
        this.destinos = DatosIniciales.getDestinos();
        this.vehiculos = DatosIniciales.getVehiculos();
        this.colonias = DatosIniciales.getColoniasIniciales(destinos);
        this.historial = new ArrayList<>();
        this.diasTranscurridos = 0;
        this.misionPlanificada = null;
    }

    public List<Destino> getDestinos() { return destinos; }
    public List<VehiculoEspacial> getVehiculos() { return vehiculos; }
    public Map<Destino, Colonia> getColonias() { return colonias; }
    public int getDiasTranscurridos() { return diasTranscurridos; }
    public void setDiasTranscurridos(int dias) { this.diasTranscurridos = dias; }

    // NUEVOS métodos para planificación
    public Mision getMisionPlanificada() { return misionPlanificada; }
    public void setMisionPlanificada(Mision mision) { this.misionPlanificada = mision; }
    public void limpiarPlanificacion() { this.misionPlanificada = null; }

    public Destino getDestinoPorId(int id) {
        return destinos.stream().filter(d -> d.getId() == id).findFirst().orElse(null);
    }

    public VehiculoEspacial getVehiculoPorId(int id) {
        return vehiculos.stream().filter(v -> v.getId() == id).findFirst().orElse(null);
    }

    public Colonia getColonia(Destino destino) {
        return colonias.get(destino);
    }

    public void actualizarBase(Destino destino, double carga, boolean tripulada) {
        Colonia colonia = colonias.get(destino);
        colonia.addRecursos(carga);
        if (tripulada) {
            colonia.addPoblacion(2);
        }
        colonia.addComida(carga * 0.1);
        colonia.addOxigeno(carga * 0.05);
        colonia.addEnergia(carga * 0.08);
    }

    public void avanzarTiempo(int dias) {
        this.diasTranscurridos += dias;

        for (Map.Entry<Destino, Colonia> entry : colonias.entrySet()) {
            Colonia colonia = entry.getValue();
            if (colonia.getPoblacion() > 0) {
                colonia.restarComida(colonia.getPoblacion() * 0.5 * dias);
                colonia.restarOxigeno(colonia.getPoblacion() * 0.2 * dias);
                colonia.restarEnergia(colonia.getPoblacion() * 0.3 * dias);

                colonia.addComida(colonia.getInvernaderos() * 50 * dias);
                colonia.addOxigeno(colonia.getPlantasOxigeno() * 10 * dias);
                colonia.addEnergia(colonia.getPanelesSolares() * 20 * dias);

                if (colonia.getComida() == 0) {
                    System.out.println("¡CRISIS EN " + entry.getKey().getNombre() + "! Sin comida. La población sufre.");
                    colonia.addPoblacion(-1);
                }
                if (colonia.getOxigeno() == 0) {
                    System.out.println("¡CRISIS EN " + entry.getKey().getNombre() + "! Sin oxígeno. La población sufre.");
                    colonia.addPoblacion(-1);
                }
                if (colonia.getEnergia() == 0) {
                    System.out.println("¡CRISIS EN " + entry.getKey().getNombre() + "! Sin energía. Sistemas apagados.");
                }
            }
        }
    }

    public void agregarHistorial(Mision mision) {
        historial.add(0, mision);
        if (historial.size() > 10) {
            historial.remove(historial.size() - 1);
        }
    }

    public List<Mision> getHistorial() {
        return historial;
    }

    public void mostrarResumenFinal() {
        ColoniaService coloniaService = new ColoniaService(this, null);
        coloniaService.mostrarEstadoColonias();
    }
}