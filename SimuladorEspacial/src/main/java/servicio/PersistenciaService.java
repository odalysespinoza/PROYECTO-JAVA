package servicio;

import modelo.*;
import java.io.*;
import java.util.*;

public class PersistenciaService {
    private static final String ARCHIVO = "simulador_save.dat";

    public static void guardarPartida(SimuladorService simulador) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeInt(simulador.getDiasTranscurridos());
            
            Map<Destino, Colonia> colonias = simulador.getColonias();
            oos.writeInt(colonias.size());
            for (Map.Entry<Destino, Colonia> entry : colonias.entrySet()) {
                oos.writeInt(entry.getKey().getId());
                Colonia c = entry.getValue();
                oos.writeInt(c.getPoblacion());
                oos.writeDouble(c.getRecursos());
                oos.writeDouble(c.getComida());
                oos.writeDouble(c.getOxigeno());
                oos.writeDouble(c.getEnergia());
                oos.writeInt(c.getHabitats());
                oos.writeInt(c.getInvernaderos());
                oos.writeInt(c.getPanelesSolares());
                oos.writeInt(c.getPlantasOxigeno());
            }
            
            List<Mision> historial = simulador.getHistorial();
            oos.writeInt(historial.size());
            for (Mision m : historial) {
                oos.writeUTF(m.getNombre());
                oos.writeInt(m.getVehiculo().getId());
                oos.writeInt(m.getDestino().getId());
                oos.writeDouble(m.getCarga());
                oos.writeBoolean(m.isTripulada());
                oos.writeDouble(m.getDvTotal());
                oos.writeBoolean(m.isExitosa());
                oos.writeUTF(m.getMensajeEvento());
                oos.writeDouble(m.getPenalizacionDv());
            }
            
            System.out.println("✅ Partida guardada exitosamente en '" + ARCHIVO + "'");
        } catch (IOException e) {
            System.out.println("❌ Error al guardar la partida: " + e.getMessage());
        }
    }

    public static boolean cargarPartida(SimuladorService simulador) {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            return false;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            int dias = ois.readInt();
            simulador.setDiasTranscurridos(dias);
            
            int numColonias = ois.readInt();
            for (int i = 0; i < numColonias; i++) {
                int destinoId = ois.readInt();
                Destino destino = simulador.getDestinoPorId(destinoId);
                Colonia colonia = simulador.getColonia(destino);
                
                colonia.setPoblacion(ois.readInt());
                colonia.setRecursos(ois.readDouble());
                colonia.setComida(ois.readDouble());
                colonia.setOxigeno(ois.readDouble());
                colonia.setEnergia(ois.readDouble());
                colonia.setHabitats(ois.readInt());
                colonia.setInvernaderos(ois.readInt());
                colonia.setPanelesSolares(ois.readInt());
                colonia.setPlantasOxigeno(ois.readInt());
            }
            
            int numMisiones = ois.readInt();
            for (int i = 0; i < numMisiones; i++) {
                String nombre = ois.readUTF();
                int vehiculoId = ois.readInt();
                int destinoId = ois.readInt();
                double carga = ois.readDouble();
                boolean tripulada = ois.readBoolean();
                double dvTotal = ois.readDouble();
                boolean exitosa = ois.readBoolean();
                String mensajeEvento = ois.readUTF();
                double penalizacion = ois.readDouble();
                
                VehiculoEspacial vehiculo = simulador.getVehiculoPorId(vehiculoId);
                Destino destino = simulador.getDestinoPorId(destinoId);
                Mision mision = new Mision(nombre, vehiculo, destino, carga, tripulada, dvTotal, exitosa, mensajeEvento, penalizacion);
                simulador.agregarHistorial(mision);
            }
            
            System.out.println("✅ Partida cargada exitosamente desde '" + ARCHIVO + "'");
            System.out.println("   Días transcurridos: " + dias);
            return true;
        } catch (IOException e) {
            System.out.println("❌ Error al cargar la partida: " + e.getMessage());
            return false;
        }
    }
}