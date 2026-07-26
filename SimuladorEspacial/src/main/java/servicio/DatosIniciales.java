package servicio;

import modelo.*;
import java.util.*;

public class DatosIniciales {
    
    public static List<Destino> getDestinos() {
        return Arrays.asList(
            new Destino(1, "Órbita Baja (LEO)", 9400, 0, 0, 0, 0, "Solar", "Radiación", 1),
            new Destino(2, "Luna", 12600, 3, 30, 0.17, 0, "Helio-3, Agua (polos)", "Radiación, Polvo", 2),
            new Destino(3, "Marte", 12600, 210, 2100, 0.38, 0.1, "Agua, CO2, Metales", "Tormentas polvo, Radiación", 3),
            new Destino(4, "Asteroide", 14500, 300, 3000, 0.05, 0, "Metales, Agua", "Microgravedad, Radiación", 4),
            new Destino(5, "Europa", 17500, 600, 6000, 0.13, 0.01, "Agua (océano), Sales", "Radiación extrema, Criogenia", 5),
            
            // NUEVOS DESTINOS
            new Destino(6, "Venus", 18000, 120, 0, 0.91, 92, "CO2, Ácido sulfúrico", "Efecto invernadero extremo, Presión", 5),
            new Destino(7, "Fobos (Luna de Marte)", 13500, 150, 1500, 0.002, 0, "Polvo, Minerales", "Microgravedad, Radiación", 3),
            new Destino(8, "Ganímedes (Luna de Júpiter)", 19000, 700, 7000, 0.15, 0.001, "Agua, Hielo", "Radiación alta, Criogenia", 4),
            new Destino(9, "Titán (Luna de Saturno)", 21000, 800, 8000, 0.14, 1.45, "Metano, Nitrógeno, Agua", "Temperaturas extremas, Criogenia", 5),
            new Destino(10, "Ceres (Planeta Enano)", 15500, 400, 4000, 0.03, 0.001, "Agua, Metales, Sales", "Baja gravedad, Radiación", 3)
        );
    }

    public static List<VehiculoEspacial> getVehiculos() {
        return Arrays.asList(
            new VehiculoEspacial(1, "SpaceX - Starship", 200, 120, 3400, 1500, 363, 380, 150, 100, true, 
                "Etapa 1 (Super Heavy): 33 motores Raptor\nEtapa 2 (Starship): 3 motores Raptor + 3 Vacuum",
                "Ideal para misiones pesadas a Marte"),
            new VehiculoEspacial(2, "SpaceX - Falcon Heavy", 138, 4, 1100, 110, 311, 348, 63.8, 80, false,
                "Etapa 1: 3 cores × 9 motores Merlin\nEtapa 2: 1 motor Merlin Vacuum",
                "Excelente para misiones lunares"),
            new VehiculoEspacial(3, "NASA - SLS Bloque 1", 95, 3.5, 730, 90, 366, 462, 95, 90, false,
                "Etapa 1: 4 motores RS-25 + 2 SRBs\nEtapa 2: 1 motor RL10",
                "Bueno para misiones científicas"),
            new VehiculoEspacial(4, "NASA - SLS Bloque 2", 105, 5, 930, 150, 366, 462, 130, 120, true,
                "Etapa 1: 4 motores RS-25 + 2 SRBs mejorados\nEtapa 2: 4 motores RL10",
                "El más potente para misiones profundas"),
            
            // NUEVOS VEHÍCULOS
            new VehiculoEspacial(5, "Blue Origin - New Glenn", 100, 15, 800, 200, 350, 370, 45, 85, false,
                "Etapa 1: 7 motores BE-4\nEtapa 2: 2 motores BE-3U",
                "Competencia directa al Falcon Heavy"),
            new VehiculoEspacial(6, "ULA - Vulcan Centaur", 120, 10, 900, 120, 340, 365, 27, 80, false,
                "Etapa 1: 2 motores BE-4\nEtapa 2: 2 motores RL10",
                "Versátil para misiones comerciales"),
            new VehiculoEspacial(7, "Rocket Lab - Neutron", 50, 8, 400, 80, 330, 360, 8, 60, false,
                "Etapa 1: 9 motores Archimedes\nEtapa 2: 1 motor Archimedes Vacuum",
                "Pequeño pero eficiente"),
            new VehiculoEspacial(8, "SpaceX - Starship Super Heavy", 250, 150, 4000, 1800, 370, 390, 200, 150, true,
                "Etapa 1: 35 motores Raptor mejorados\nEtapa 2: 6 motores Raptor + 3 Vacuum",
                "¡La versión más potente del Starship!")
        );
    }

    public static Map<Destino, Colonia> getColoniasIniciales(List<Destino> destinos) {
        Map<Destino, Colonia> colonias = new HashMap<>();
        for (Destino destino : destinos) {
            colonias.put(destino, new Colonia(destino));
        }
        return colonias;
    }
}