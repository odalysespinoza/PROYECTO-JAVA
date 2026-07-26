package util;

import modelo.VehiculoEspacial;
import modelo.Destino;

public class CalculosUtil {
    
    public static final double GRAVEDAD = 9.81;

    public static double calcularDeltaV(VehiculoEspacial vehiculo, double carga, boolean tripulada) {
        int tripulacion = tripulada ? 2 : 0;
        double pesoTripulacion = tripulacion * 2;

        double masaInicial1 = vehiculo.getMasaSeca1() + vehiculo.getMasaSeca2() + carga + pesoTripulacion + 
                             vehiculo.getCombustible1() + vehiculo.getCombustible2();
        double masaFinal1 = vehiculo.getMasaSeca1() + vehiculo.getMasaSeca2() + carga + pesoTripulacion + 
                           vehiculo.getCombustible2();
        double dv1 = vehiculo.getIsp1() * GRAVEDAD * Math.log(masaInicial1 / masaFinal1);

        double masaInicial2 = vehiculo.getMasaSeca2() + carga + pesoTripulacion + vehiculo.getCombustible2();
        double masaFinal2 = vehiculo.getMasaSeca2() + carga + pesoTripulacion;
        double dv2 = vehiculo.getIsp2() * GRAVEDAD * Math.log(masaInicial2 / masaFinal2);

        return dv1 + dv2;
    }

    public static double calcularOxigenoNecesario(Destino destino, VehiculoEspacial vehiculo, boolean tripulada) {
        if (!tripulada) return 0;
        double oxigeno = vehiculo.getCapacidadOxigeno();
        if (destino.getId() == 4 || destino.getId() == 5) {
            oxigeno *= 1.5;
        }
        return oxigeno;
    }
}