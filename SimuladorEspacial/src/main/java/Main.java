import modelo.*;
import servicio.*;
import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static SimuladorService simulador;
    private static MisionService misionService;
    private static ColoniaService coloniaService;

    public static void main(String[] args) {
        simulador = new SimuladorService();
        misionService = new MisionService(simulador, scanner);
        coloniaService = new ColoniaService(simulador, scanner);

        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            int opcion = leerInt(1, 12);

            switch (opcion) {
                case 1:
                    mostrarVehiculos();
                    break;
                case 2:
                    mostrarDestinos();
                    break;
                case 3:
                    coloniaService.mostrarDetallesDestino();
                    break;
                case 4:
                    misionService.planificarMision();
                    break;
                case 5:
                    misionService.simularMision();
                    break;
                case 6:
                    mostrarHistorial();
                    break;
                case 7:
                    coloniaService.mostrarEstadoColonias();
                    break;
                case 8:
                    coloniaService.construirModulo();
                    break;
                case 9:
                    PersistenciaService.guardarPartida(simulador);
                    break;
                case 10:
                    if (PersistenciaService.cargarPartida(simulador)) {
                        System.out.println("¡Partida cargada!");
                    } else {
                        System.out.println("No hay partida guardada.");
                    }
                    break;
                case 11:
                    LoggerService.verLog();
                    break;
                case 12:
                    continuar = false;
                    System.out.println("\n¡Gracias por usar el simulador!");
                    System.out.println("\n=============================== RESUMEN FINAL ===============================");
                    simulador.mostrarResumenFinal();
                    break;
            }

            if (continuar) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n==============================================================");
        System.out.println("   SIMULADOR DE MISIONES ESPACIALES");
        System.out.println("==============================================================");
        System.out.println();
        System.out.println("Días transcurridos: " + simulador.getDiasTranscurridos());
        System.out.println();
        System.out.println("1. Ver vehiculos espaciales disponibles");
        System.out.println("2. Ver destinos disponibles");
        System.out.println("3. Ver detalles de un destino");
        System.out.println("4. Planificar nueva mision");
        System.out.println("5. Simular mision");
        System.out.println("6. Ver historial");
        System.out.println("7. Ver estado de colonias");
        System.out.println("8. Construir modulo en base");
        System.out.println("9. Guardar partida");
        System.out.println("10. Cargar partida");
        System.out.println("11. Ver log de misiones");
        System.out.println("12. Salir");
        System.out.println();
        System.out.print("Seleccione una opcion: ");
    }

    private static void mostrarVehiculos() {
        System.out.println("\n==============================================================");
        System.out.println("   VEHICULOS ESPACIALES DISPONIBLES");
        System.out.println("==============================================================");
        System.out.println();
        for (VehiculoEspacial v : simulador.getVehiculos()) {
            System.out.println(v.getId() + ". " + v.getNombre());
            System.out.println(v.getDescripcion());
            System.out.println("   - Isp etapa 1: " + v.getIsp1() + " s (vacío)");
            System.out.println("   - Isp etapa 2: " + v.getIsp2() + " s (vacío mejorado)");
            System.out.println("   - Combustible total: " + v.getCombustible1() + " + " + v.getCombustible2() + " toneladas");
            System.out.println("   - Masa seca: " + v.getMasaSeca1() + " + " + v.getMasaSeca2() + " toneladas");
            System.out.println("   - Capacidad carga: " + v.getCapacidadCarga() + " toneladas");
            System.out.println("   - MISIÓN TRIPULADA: " + (v.isPermitidoTripulacion() ? "SI" : "NO (Solo recursos)"));
            System.out.println("   - NOTA: " + v.getNota());
            System.out.println();
        }
    }

    private static void mostrarDestinos() {
        System.out.println("\n==============================================================");
        System.out.println("   DESTINOS ESPACIALES DISPONIBLES");
        System.out.println("==============================================================");
        System.out.println();
        for (Destino d : simulador.getDestinos()) {
            System.out.println(d.getId() + ". " + d.getNombre());
            System.out.println("   - Delta-V requerido: " + d.getDvReq() + " m/s");
            System.out.println("   - Tiempo de viaje: " + d.getTiempoViaje() + " días");
            System.out.println("   - Oxígeno necesario: " + d.getOxReq() + " kg");
            String tripulacion = d.getId() == 5 ? "No recomendada (radiación)" : 
                                d.getId() == 1 ? "Opcional" : "Recomendada";
            System.out.println("   - Tripulacion: " + tripulacion);
            System.out.println();
        }
    }

    private static void mostrarHistorial() {
        System.out.println("\n===============================");
        System.out.println("   HISTORIAL DE MISIONES");
        System.out.println("===============================");
        System.out.println();

        List<Mision> historial = simulador.getHistorial();
        if (historial.isEmpty()) {
            System.out.println("No hay misiones en el historial.");
            System.out.println("Simule una mision para guardar el historial.");
            return;
        }

        System.out.println("MISIONES REGISTRADAS (" + historial.size() + "):");
        System.out.println("--------------------------------------------------");
        System.out.println();

        int exitosas = 0;
        int tripuladas = 0;
        double dvPromedio = 0;

        for (int i = 0; i < historial.size(); i++) {
            Mision m = historial.get(i);
            System.out.println("Mision #" + (i + 1) + ": " + m.getNombre());
            System.out.println("  Destino: " + m.getDestino().getNombre());
            System.out.println("  Vehiculo: " + m.getVehiculo().getId());
            System.out.println("  Masa de carga: " + m.getCarga() + " toneladas");
            System.out.println("  Tripulacion: " + (m.isTripulada() ? "Si (2 astronautas)" : "No (Solo recursos)"));
            System.out.println("  Delta-V total: " + String.format("%.2f", m.getDvTotal()) + " m/s");
            System.out.println("  Delta-V requerido: " + m.getDestino().getDvReq() + " m/s");
            System.out.println("  Estado: " + (m.isExitosa() ? "EXITOSA" : "NO VIABLE"));
            if (!m.getMensajeEvento().equals("Ninguno")) {
                System.out.println("  Evento: " + m.getMensajeEvento());
            }
            System.out.println("--------------------------------------------------");
            System.out.println();

            if (m.isExitosa()) exitosas++;
            if (m.isTripulada()) tripuladas++;
            dvPromedio += m.getDvTotal();
        }

        dvPromedio /= historial.size();

        System.out.println("=============================== ESTADISTICAS ===============================");
        System.out.println("Total de misiones: " + historial.size());
        System.out.println("Misiones exitosas: " + exitosas);
        System.out.println("Misiones fallidas: " + (historial.size() - exitosas));
        System.out.println("Tasa de exito: " + String.format("%.1f", (exitosas * 100.0 / historial.size())) + "%");
        System.out.println();
        System.out.println("Misiones tripuladas: " + tripuladas);
        System.out.println("Misiones no tripuladas: " + (historial.size() - tripuladas));
        System.out.println();
        System.out.println("Delta-V promedio: " + String.format("%.2f", dvPromedio) + " m/s");
        System.out.println();

        System.out.print("¿Desea ver los detalles de una mision especifica? (1=Si, 0=No): ");
        if (leerInt(0, 1) == 1) {
            System.out.print("Ingrese el numero de mision (1-" + historial.size() + "): ");
            int idx = leerInt(1, historial.size()) - 1;
            Mision m = historial.get(idx);
            
            System.out.println("\n===============================");
            System.out.println("   DETALLES DE MISION #" + (idx + 1));
            System.out.println("===============================");
            System.out.println();
            System.out.println("Nombre: " + m.getNombre());
            System.out.println("Destino: " + m.getDestino().getNombre());
            System.out.println("Vehiculo: " + m.getVehiculo().getNombre());
            System.out.println("Carga: " + m.getCarga() + " toneladas");
            System.out.println("Tripulacion: " + (m.isTripulada() ? "Si" : "No"));
            System.out.println("Delta-V: " + String.format("%.2f", m.getDvTotal()) + " m/s");
            System.out.println("Delta-V requerido: " + m.getDestino().getDvReq() + " m/s");
            System.out.println("Estado: " + (m.isExitosa() ? "EXITOSA" : "NO VIABLE"));
            if (!m.getMensajeEvento().equals("Ninguno")) {
                System.out.println("Evento: " + m.getMensajeEvento());
            }
            System.out.println();
        }
    }

    private static int leerInt(int min, int max) {
        while (true) {
            try {
                int valor = Integer.parseInt(scanner.nextLine());
                if (valor >= min && valor <= max) return valor;
                System.out.print("Valor no valido. Ingrese entre " + min + " y " + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero valido: ");
            }
        }
    }
}