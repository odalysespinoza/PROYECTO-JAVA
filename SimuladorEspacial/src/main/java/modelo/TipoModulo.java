package modelo;

public enum TipoModulo {
    HABITAT(1, "Hábitat", 20, 10, "Capacidad aumentada a %d personas"),
    INVERNADERO(2, "Invernadero", 15, 50, "Producción de comida: %d kg/día"),
    PANELES_SOLARES(3, "Paneles Solares", 5, 20, "Producción de energía: %d kWh/día"),
    PLANTA_OXIGENO(4, "Planta de Oxígeno", 10, 10, "Producción de oxígeno: %d kg/día");

    private final int id;
    private final String nombre;
    private final double costoRecursos;
    private final double produccion;
    private final String mensajeConstruccion;

    TipoModulo(int id, String nombre, double costoRecursos, double produccion, String mensajeConstruccion) {
        this.id = id;
        this.nombre = nombre;
        this.costoRecursos = costoRecursos;
        this.produccion = produccion;
        this.mensajeConstruccion = mensajeConstruccion;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getCostoRecursos() { return costoRecursos; }
    public double getProduccion() { return produccion; }
    public String getMensajeConstruccion() { return mensajeConstruccion; }

    public static TipoModulo fromId(int id) {
        for (TipoModulo tipo : values()) {
            if (tipo.id == id) return tipo;
        }
        return null;
    }
}