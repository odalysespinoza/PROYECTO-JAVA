package modelo;

public class Destino {
    private final int id;
    private final String nombre;
    private final double dvReq;
    private final int tiempoViaje;
    private final double oxReq;
    private final double gravedad;
    private final double atmosfera;
    private final String recursosLocales;
    private final String peligros;
    private final int dificultad;

    public Destino(int id, String nombre, double dvReq, int tiempoViaje, double oxReq, 
                   double gravedad, double atmosfera, String recursosLocales, 
                   String peligros, int dificultad) {
        this.id = id;
        this.nombre = nombre;
        this.dvReq = dvReq;
        this.tiempoViaje = tiempoViaje;
        this.oxReq = oxReq;
        this.gravedad = gravedad;
        this.atmosfera = atmosfera;
        this.recursosLocales = recursosLocales;
        this.peligros = peligros;
        this.dificultad = dificultad;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getDvReq() { return dvReq; }
    public int getTiempoViaje() { return tiempoViaje; }
    public double getOxReq() { return oxReq; }
    public double getGravedad() { return gravedad; }
    public double getAtmosfera() { return atmosfera; }
    public String getRecursosLocales() { return recursosLocales; }
    public String getPeligros() { return peligros; }
    public int getDificultad() { return dificultad; }

    @Override
    public String toString() {
        return nombre;
    }
}