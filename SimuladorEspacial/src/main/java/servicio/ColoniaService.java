package servicio;

import modelo.*;
import java.util.*;

public class ColoniaService {
    private final SimuladorService simulador;
    private final Scanner scanner;

    public ColoniaService(SimuladorService simulador, Scanner scanner) {
        this.simulador = simulador;
        this.scanner = scanner;
    }

    public void mostrarEstadoColonias() {
        System.out.println("\n==============================================================");
        System.out.println("   ESTADO DE COLONIAS ESPACIALES");
        System.out.println("==============================================================");
        System.out.println();
        System.out.println("Días transcurridos: " + simulador.getDiasTranscurridos());
        System.out.println();

        double totalPoblacion = 0;
        double totalRecursos = 0;

        for (Map.Entry<Destino, Colonia> entry : simulador.getColonias().entrySet()) {
            Destino destino = entry.getKey();
            Colonia colonia = entry.getValue();

            System.out.println("--- " + destino.getNombre() + " ---");
            System.out.println("  Poblacion: " + colonia.getPoblacion() + " astronautas");
            System.out.println("  Recursos: " + String.format("%.2f", colonia.getRecursos()) + " toneladas");
            System.out.println("  Comida: " + String.format("%.2f", colonia.getComida()) + " días de autonomía");
            System.out.println("  Oxígeno: " + String.format("%.2f", colonia.getOxigeno()) + " días de autonomía");
            System.out.println("  Energía: " + String.format("%.2f", colonia.getEnergia()) + " días de autonomía");
            System.out.println("  Modulos: Hábitats(" + colonia.getHabitats() + ") Invernaderos(" + 
                             colonia.getInvernaderos() + ") Paneles(" + colonia.getPanelesSolares() + 
                             ") Plantas Oxígeno(" + colonia.getPlantasOxigeno() + ")");

            if (colonia.getPoblacion() > 0) {
                System.out.println("  Autonomía: " + String.format("%.2f", colonia.getAutonomiaTotal()) + " días");
                System.out.println("  Estado: " + colonia.getEstado());
            } else {
                System.out.println("  Estado: SIN COLONIA");
            }

            totalPoblacion += colonia.getPoblacion();
            totalRecursos += colonia.getRecursos();
            System.out.println();
        }

        System.out.println("===============================");
        System.out.println("   TOTALES");
        System.out.println("===============================");
        System.out.println("Poblacion total en el espacio: " + (int)totalPoblacion + " astronautas");
        System.out.println("Recursos totales en el espacio: " + String.format("%.2f", totalRecursos) + " toneladas");
        System.out.println();

        if (totalPoblacion > 0) {
            System.out.println("¡La humanidad ha comenzado a colonizar el espacio!");
            System.out.println("Cada misión exitosa contribuye al desarrollo espacial.");
        } else {
            System.out.println("Aun no hay colonias establecidas.");
            System.out.println("Envia misiones exitosas para comenzar la colonización.");
        }
        System.out.println();
    }

    public void construirModulo() {
        System.out.println("\n===============================");
        System.out.println("   CONSTRUIR MÓDULO EN BASE");
        System.out.println("===============================");
        System.out.println();

        System.out.print("Seleccione destino (1-" + simulador.getDestinos().size() + "): ");
        int destinoId = leerInt(1, simulador.getDestinos().size());
        Destino destino = simulador.getDestinoPorId(destinoId);
        Colonia colonia = simulador.getColonia(destino);

        System.out.println("\nSeleccione tipo de modulo:");
        System.out.println("1. Hábitat (20 toneladas) - +10 capacidad");
        System.out.println("2. Invernadero (15 toneladas) - +50 comida/día");
        System.out.println("3. Paneles Solares (5 toneladas) - +20 energía/día");
        System.out.println("4. Planta de Oxígeno (10 toneladas) - +10 oxígeno/día");
        System.out.print("\nOpción: ");
        int tipoId = leerInt(1, 4);
        TipoModulo tipo = TipoModulo.fromId(tipoId);

        if (colonia.getRecursos() >= tipo.getCostoRecursos()) {
            colonia.restarRecursos(tipo.getCostoRecursos());

            switch (tipo) {
                case HABITAT:
                    colonia.addHabitats(1);
                    break;
                case INVERNADERO:
                    colonia.addInvernaderos(1);
                    break;
                case PANELES_SOLARES:
                    colonia.addPanelesSolares(1);
                    break;
                case PLANTA_OXIGENO:
                    colonia.addPlantasOxigeno(1);
                    break;
            }

            System.out.println("\n¡" + tipo.getNombre() + " construido en " + destino.getNombre() + "!");
            switch (tipo) {
                case HABITAT:
                    System.out.println(String.format(tipo.getMensajeConstruccion(), colonia.getHabitats() * 10));
                    break;
                default:
                    System.out.println(String.format(tipo.getMensajeConstruccion(), (int)(colonia.getPoblacion() * tipo.getProduccion())));
                    break;
            }
        } else {
            System.out.println("\nRecursos insuficientes. Necesitas " + tipo.getCostoRecursos() + " toneladas.");
        }
        System.out.println();
    }

    public void mostrarDetallesDestino() {
        System.out.print("\nSeleccione destino (1-" + simulador.getDestinos().size() + "): ");
        int destinoId = leerInt(1, simulador.getDestinos().size());
        Destino destino = simulador.getDestinoPorId(destinoId);

        System.out.println("\n===============================");
        System.out.println("   " + destino.getNombre());
        System.out.println("===============================");
        System.out.println();
        System.out.println("--- REQUISITOS DE VIAJE ---");
        System.out.println("Delta-V requerido: " + destino.getDvReq() + " m/s");
        System.out.println("Tiempo de viaje: " + destino.getTiempoViaje() + " días");
        System.out.println("Oxígeno necesario: " + destino.getOxReq() + " kg");
        System.out.println();
        System.out.println("--- CARACTERÍSTICAS ---");
        System.out.println("Gravedad: " + destino.getGravedad() + " g");
        if (destino.getAtmosfera() > 0.05) {
            System.out.println("Atmosfera: Presente (" + destino.getAtmosfera() + " bar)");
        } else {
            System.out.println("Atmosfera: muy delgada o inexistente");
        }
        System.out.println("Recursos locales: " + destino.getRecursosLocales());
        System.out.println("Peligros: " + destino.getPeligros());
        System.out.println();
        System.out.println("Dificultad: " + destino.getDificultad() + " / 5 estrellas");
        System.out.println();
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
}