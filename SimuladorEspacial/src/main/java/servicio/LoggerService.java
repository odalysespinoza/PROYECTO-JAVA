package servicio;

import modelo.Mision;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerService {
    private static final String ARCHIVO_LOG = "misiones.log";
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void registrarMision(Mision mision) {
        try (FileWriter fw = new FileWriter(ARCHIVO_LOG, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter pw = new PrintWriter(bw)) {
            
            String timestamp = LocalDateTime.now().format(FORMATO);
            String estado = mision.isExitosa() ? "✅ EXITOSA" : "❌ FALLIDA";
            
            pw.println("========================================");
            pw.println("📅 " + timestamp);
            pw.println("🚀 Mision: " + mision.getNombre());
            pw.println("📍 Destino: " + mision.getDestino().getNombre());
            pw.println("🛸 Vehiculo: " + mision.getVehiculo().getNombre());
            pw.println("📦 Carga: " + mision.getCarga() + " toneladas");
            pw.println("👨‍🚀 Tripulada: " + (mision.isTripulada() ? "SI" : "NO"));
            pw.println("📊 Delta-V: " + String.format("%.2f", mision.getDvTotal()) + " m/s");
            pw.println("🎯 Estado: " + estado);
            if (!mision.getMensajeEvento().equals("Ninguno")) {
                pw.println("⚡ Evento: " + mision.getMensajeEvento());
            }
            pw.println("========================================");
            pw.println();
            
            System.out.println("📝 Mision registrada en el log: " + ARCHIVO_LOG);
        } catch (IOException e) {
            System.out.println("❌ Error al escribir el log: " + e.getMessage());
        }
    }

    public static void verLog() {
        File archivo = new File(ARCHIVO_LOG);
        if (!archivo.exists()) {
            System.out.println("📭 No hay misiones registradas aún.");
            return;
        }
        
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_LOG))) {
            System.out.println("\n📋 ========== HISTORIAL COMPLETO DE MISIONES ==========");
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
            System.out.println("📋 =================================================");
        } catch (IOException e) {
            System.out.println("❌ Error al leer el log: " + e.getMessage());
        }
    }
}