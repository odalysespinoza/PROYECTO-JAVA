package servicio;

import modelo.*;
import util.CalculosUtil;
import java.util.*;

public class MisionService {
    private final SimuladorService simulador;
    private final Scanner scanner;
    private Mision misionPlanificada;

    public MisionService(SimuladorService simulador, Scanner scanner) {
        this.simulador = simulador;
        this.scanner = scanner;
    }

    public void planificarMision() {
        System.out.println("\n==============================================================");
        System.out.println("   PLANIFICACION DE MISION");
        System.out.println("==============================================================");
        System.out.println();

        System.out.print("Ingrese nombre de la mision: ");
        String nombre = scanner.nextLine();

        mostrarDestinos();
        System.out.print("Seleccione destino (1-" + simulador.getDestinos().size() + "): ");
        int destinoId = leerInt(1, simulador.getDestinos().size());
        Destino destino = simulador.getDestinoPorId(destinoId);

        mostrarVehiculos();
        System.out.print("Seleccione vehiculo (1-" + simulador.getVehiculos().size() + "): ");
        int vehiculoId = leerInt(1, simulador.getVehiculos().size());
        VehiculoEspacial vehiculo = simulador.getVehiculoPorId(vehiculoId);

        System.out.print("Ingrese masa de carga en toneladas: ");
        double carga = leerDouble(0, Double.MAX_VALUE);

        System.out.print("¿Mision tripulada? (1=Si, 0=No): ");
        boolean tripulada = leerInt(0, 1) == 1;

        if (!vehiculo.isPermitidoTripulacion() && tripulada) {
            System.out.println("\nADVERTENCIA: Este vehiculo NO permite misiones tripuladas.");
            System.out.println("Solo puede transportar recursos y carga.");
            System.out.println("\n¿Desea continuar como mision no tripulada?");
            System.out.print("1=Si, 0=No (cancelar): ");
            if (leerInt(0, 1) == 0) {
                System.out.println("Planificacion cancelada.");
                return;
            }
            tripulada = false;
        }

        if (destino.getId() == 5 && tripulada) {
            System.out.println("\nADVERTENCIA: Europa tiene altos niveles de radiacion.");
            System.out.println("No se recomiendan misiones tripuladas a este destino.");
            System.out.println("\n¿Desea continuar?");
            System.out.print("1=Si, 0=No (cancelar): ");
            if (leerInt(0, 1) == 0) {
                System.out.println("Planificacion cancelada.");
                return;
            }
        }

        double dvTotal = CalculosUtil.calcularDeltaV(vehiculo, carga, tripulada);
        boolean exitosa = validarMision(vehiculo, destino, carga, tripulada, dvTotal);

        misionPlanificada = new Mision(nombre, vehiculo, destino, carga, tripulada, dvTotal, exitosa, "", 0);

        System.out.println("\n=============================== PLANIFICACION GUARDADA ===============================");
        System.out.println("Mision: " + nombre);
        System.out.println("Destino: " + destino.getNombre());
        System.out.println("Vehiculo: " + vehiculo.getNombre());
        System.out.println("Masa de carga: " + carga + " toneladas");
        System.out.println("Tripulacion: " + (tripulada ? "Si (2 astronautas)" : "No (Solo recursos)"));
        System.out.println("Delta-V requerido: " + destino.getDvReq() + " m/s");
        System.out.println("Delta-V disponible: " + String.format("%.2f", dvTotal) + " m/s");
        System.out.println("\nConfiguracion guardada con exito.");
        System.out.println("Use Simular Mision para evaluar la viabilidad de la mision.");
    }

    public void simularMision() {
        System.out.println("\n===============================");
        System.out.println("   SIMULACION DE MISION");
        System.out.println("===============================");
        System.out.println();

        Mision mision = misionPlanificada;

        if (mision != null) {
            System.out.println("Se detecta una planificacion previa:");
            System.out.println("  Mision: " + mision.getNombre());
            System.out.println("  Vehiculo: " + mision.getVehiculo().getNombre());
            System.out.println("  Carga: " + mision.getCarga() + " toneladas");
            System.out.println("  Tripulacion: " + (mision.isTripulada() ? "Si" : "No"));
            System.out.println("\n¿Desea usar estos datos?");
            System.out.print("1=Si, 0=No (ingresar nuevos): ");
            if (leerInt(0, 1) == 0) {
                mision = null;
            }
        }

        if (mision == null) {
            System.out.println("Ingrese los datos de la mision:");
            mostrarDestinos();
            System.out.print("Seleccione destino (1-" + simulador.getDestinos().size() + "): ");
            int destinoId = leerInt(1, simulador.getDestinos().size());
            Destino destino = simulador.getDestinoPorId(destinoId);

            mostrarVehiculos();
            System.out.print("Seleccione vehiculo (1-" + simulador.getVehiculos().size() + "): ");
            int vehiculoId = leerInt(1, simulador.getVehiculos().size());
            VehiculoEspacial vehiculo = simulador.getVehiculoPorId(vehiculoId);

            System.out.print("Ingrese masa de carga en toneladas: ");
            double carga = leerDouble(0, Double.MAX_VALUE);

            System.out.print("¿Mision tripulada? (1=Si, 0=No): ");
            boolean tripulada = leerInt(0, 1) == 1;

            if (!vehiculo.isPermitidoTripulacion() && tripulada) {
                System.out.println("\nADVERTENCIA: Este vehiculo NO permite misiones tripuladas.");
                System.out.println("Se configurará como mision no tripulada.");
                tripulada = false;
            }

            double dvTotal = CalculosUtil.calcularDeltaV(vehiculo, carga, tripulada);
            boolean exitosa = validarMision(vehiculo, destino, carga, tripulada, dvTotal);
            mision = new Mision("Mision sin planificar", vehiculo, destino, carga, tripulada, dvTotal, exitosa, "", 0);
        }

        EventoService eventoService = new EventoService();
        EventoService.EventoResult evento = eventoService.generarEvento(mision.getDestino());
        
        double dvReq = mision.getDestino().getDvReq();
        if (evento.afectaExito) {
            dvReq *= (1 + evento.penalizacion);
            System.out.println("\n¡EVENTO DURANTE LA MISION!");
            System.out.println(evento.mensaje);
            System.out.println("Delta-V requerido ajustado: " + String.format("%.2f", dvReq) + " m/s");
            System.out.println();
            esperarTecla();
        } else if (!evento.mensaje.equals("Ninguno")) {
            System.out.println("\nEvento: " + evento.mensaje);
            System.out.println();
        }

        VehiculoEspacial vehiculo = mision.getVehiculo();
        Destino destino = mision.getDestino();
        double carga = mision.getCarga();
        boolean tripulada = mision.isTripulada();
        double dvTotal = mision.getDvTotal();

        boolean exito = true;
        StringBuilder resultado = new StringBuilder();

        if (dvTotal < dvReq) {
            exito = false;
            resultado.append("Delta-V insuficiente. ");
        }

        if (carga > vehiculo.getCapacidadCarga()) {
            exito = false;
            resultado.append("Masa de carga excede la capacidad maxima. ");
        }

        double oxigenoDisponible = CalculosUtil.calcularOxigenoNecesario(destino, vehiculo, tripulada);
        if (tripulada && oxigenoDisponible < destino.getOxReq()) {
            exito = false;
            resultado.append("Oxigeno insuficiente. ");
        }

        if (exito) {
            simulador.actualizarBase(destino, carga, tripulada);
            simulador.avanzarTiempo(destino.getTiempoViaje());
        }

        Mision misionFinal = new Mision(mision.getNombre(), vehiculo, destino, carga, tripulada, dvTotal, exito, 
                                       evento.mensaje, evento.penalizacion);
        simulador.agregarHistorial(misionFinal);
        
        // Guardar en el log - USANDO LA CLASE SEPARADA
        LoggerService.registrarMision(misionFinal);

        mostrarResultados(misionFinal, dvReq, oxigenoDisponible, resultado.toString());
    }

    private boolean validarMision(VehiculoEspacial vehiculo, Destino destino, double carga, boolean tripulada, double dvTotal) {
        if (carga > vehiculo.getCapacidadCarga()) return false;
        if (dvTotal < destino.getDvReq()) return false;
        if (tripulada) {
            double oxigeno = CalculosUtil.calcularOxigenoNecesario(destino, vehiculo, tripulada);
            if (oxigeno < destino.getOxReq()) return false;
        }
        return true;
    }

    private void mostrarResultados(Mision mision, double dvReq, double oxigenoDisponible, String errores) {
        VehiculoEspacial vehiculo = mision.getVehiculo();
        Destino destino = mision.getDestino();

        System.out.println("\n==============================================================");
        System.out.println("   RESULTADOS DE LA SIMULACION");
        System.out.println("==============================================================");
        System.out.println();
        System.out.println("Mision: " + mision.getNombre());
        System.out.println("Destino: " + destino.getNombre());
        System.out.println("Vehiculo: " + vehiculo.getId());
        System.out.println();
        System.out.println("--- DATOS DE LA NAVE ---");
        System.out.println("Masa de carga: " + mision.getCarga() + " toneladas");
        System.out.println("Tripulacion: " + (mision.isTripulada() ? "2 astronautas" : "No tripulada"));
        System.out.println();
        System.out.println("--- REQUERIMIENTOS DE DELTA-V ---");
        System.out.println("Delta-V total requerido: " + String.format("%.2f", dvReq) + " m/s");
        System.out.println("Delta-V total disponible: " + String.format("%.2f", mision.getDvTotal()) + " m/s");
        if (mision.getDvTotal() < dvReq) {
            System.out.println("Deficit de Delta-V: " + String.format("%.2f", dvReq - mision.getDvTotal()) + " m/s");
        } else {
            System.out.println("Excedente de Delta-V: " + String.format("%.2f", mision.getDvTotal() - dvReq) + " m/s");
        }
        System.out.println();
        System.out.println("--- CARACTERÍSTICAS DEL DESTINO ---");
        System.out.println("Gravedad: " + destino.getGravedad() + " g");
        System.out.println("Atmosfera: " + destino.getAtmosfera() + " bar");
        System.out.println("Recursos locales: " + destino.getRecursosLocales());
        System.out.println("Peligros: " + destino.getPeligros());
        System.out.println("Dificultad: " + destino.getDificultad() + " / 5");
        System.out.println();
        System.out.println("--- RESULTADO ---");
        if (mision.isExitosa()) {
            System.out.println("¡MISION EXITOSA!");
            System.out.println("La mision puede realizarse con los recursos actuales.");
            System.out.println("\nRecursos entregados: " + mision.getCarga() + " toneladas a " + destino.getNombre());
            if (mision.isTripulada()) {
                System.out.println("Tripulacion entregada: 2 astronautas a " + destino.getNombre());
            }
            System.out.println("\nTiempo de viaje: " + destino.getTiempoViaje() + " días");
            System.out.println("Tiempo total transcurrido: " + simulador.getDiasTranscurridos() + " días");
            System.out.println("\nRecomendacion: Proceed with launch sequence.");
        } else {
            System.out.println("MISION NO VIABLE");
            System.out.println("Motivo: " + errores);
            System.out.println("\nRecomendaciones:");
            if (mision.getDvTotal() < dvReq) {
                System.out.println("- Reducir masa de carga o usar un vehiculo mas potente.");
                System.out.println("- El Starship (vehiculo 1) es el mas recomendado para largas distancias.");
                System.out.println("- El SLS Bloque 2 (vehiculo 4) es el mas potente para misiones profundas.");
            }
            if (mision.getCarga() > vehiculo.getCapacidadCarga()) {
                System.out.println("- Reducir la masa de carga a " + vehiculo.getCapacidadCarga() + " toneladas.");
            }
            if (mision.isTripulada() && oxigenoDisponible < destino.getOxReq()) {
                System.out.println("- Aumentar reservas de oxigeno a " + destino.getOxReq() + " kg.");
                System.out.println("- Considerar usar un vehiculo con mejor soporte vital (Starship o SLS Bloque 2).");
            }
        }
        System.out.println();
    }

    private void mostrarDestinos() {
        System.out.println("\n==============================================================");
        System.out.println("   DESTINOS ESPACIALES DISPONIBLES");
        System.out.println("==============================================================");
        System.out.println();
        for (Destino d : simulador.getDestinos()) {
            System.out.println(d.getId() + ". " + d.getNombre());
            System.out.println("   - Delta-V requerido: " + d.getDvReq() + " m/s");
            System.out.println("   - Tiempo de viaje: " + d.getTiempoViaje() + " días");
            System.out.println("   - Oxígeno necesario: " + d.getOxReq() + " kg");
            System.out.println();
        }
    }

    private void mostrarVehiculos() {
        System.out.println("\n==============================================================");
        System.out.println("   VEHICULOS ESPACIALES DISPONIBLES");
        System.out.println("==============================================================");
        System.out.println();
        for (VehiculoEspacial v : simulador.getVehiculos()) {
            System.out.println(v.getId() + ". " + v.getNombre());
            System.out.println(v.getDescripcion());
            System.out.println("   - Isp etapa 1: " + v.getIsp1() + " s");
            System.out.println("   - Isp etapa 2: " + v.getIsp2() + " s");
            System.out.println("   - Combustible total: " + v.getCombustible1() + " + " + v.getCombustible2() + " toneladas");
            System.out.println("   - Masa seca: " + v.getMasaSeca1() + " + " + v.getMasaSeca2() + " toneladas");
            System.out.println("   - Capacidad carga: " + v.getCapacidadCarga() + " toneladas");
            System.out.println("   - MISIÓN TRIPULADA: " + (v.isPermitidoTripulacion() ? "SI" : "NO (Solo recursos)"));
            System.out.println("   - NOTA: " + v.getNota());
            System.out.println();
        }
    }

    private int leerInt(int min, int max) {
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

    private double leerDouble(double min, double max) {
        while (true) {
            try {
                double valor = Double.parseDouble(scanner.nextLine());
                if (valor >= min) return valor;
                System.out.print("Ingrese un valor positivo: ");
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero valido: ");
            }
        }
    }

    private void esperarTecla() {
        System.out.println("\nPresione Enter para continuar...");
        scanner.nextLine();
    }
}