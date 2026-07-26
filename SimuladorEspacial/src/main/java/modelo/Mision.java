package modelo;

public class Mision {
    private final String nombre;
    private final VehiculoEspacial vehiculo;
    private final Destino destino;
    private final double carga;
    private final boolean tripulada;
    private final double dvTotal;
    private final boolean exitosa;
    private final String mensajeEvento;
    private final double penalizacionDv;

    public Mision(String nombre, VehiculoEspacial vehiculo, Destino destino, double carga, 
                  boolean tripulada, double dvTotal, boolean exitosa, String mensajeEvento, double penalizacionDv) {
        this.nombre = nombre;
        this.vehiculo = vehiculo;
        this.destino = destino;
        this.carga = carga;
        this.tripulada = tripulada;
        this.dvTotal = dvTotal;
        this.exitosa = exitosa;
        this.mensajeEvento = mensajeEvento;
        this.penalizacionDv = penalizacionDv;
    }

    public String getNombre() { return nombre; }
    public VehiculoEspacial getVehiculo() { return vehiculo; }
    public Destino getDestino() { return destino; }
    public double getCarga() { return carga; }
    public boolean isTripulada() { return tripulada; }
    public double getDvTotal() { return dvTotal; }
    public boolean isExitosa() { return exitosa; }
    public String getMensajeEvento() { return mensajeEvento; }
    public double getPenalizacionDv() { return penalizacionDv; }
}