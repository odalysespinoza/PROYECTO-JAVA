package modelo;

public class VehiculoEspacial {
    private final int id;
    private final String nombre;
    private final double masaSeca1;
    private final double masaSeca2;
    private final double combustible1;
    private final double combustible2;
    private final double isp1;
    private final double isp2;
    private final double capacidadCarga;
    private final double capacidadOxigeno;
    private final boolean permitidoTripulacion;
    private final String descripcion;
    private final String nota;

    public VehiculoEspacial(int id, String nombre, double masaSeca1, double masaSeca2,
                           double combustible1, double combustible2, double isp1, double isp2,
                           double capacidadCarga, double capacidadOxigeno, boolean permitidoTripulacion,
                           String descripcion, String nota) {
        this.id = id;
        this.nombre = nombre;
        this.masaSeca1 = masaSeca1;
        this.masaSeca2 = masaSeca2;
        this.combustible1 = combustible1;
        this.combustible2 = combustible2;
        this.isp1 = isp1;
        this.isp2 = isp2;
        this.capacidadCarga = capacidadCarga;
        this.capacidadOxigeno = capacidadOxigeno;
        this.permitidoTripulacion = permitidoTripulacion;
        this.descripcion = descripcion;
        this.nota = nota;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getMasaSeca1() { return masaSeca1; }
    public double getMasaSeca2() { return masaSeca2; }
    public double getCombustible1() { return combustible1; }
    public double getCombustible2() { return combustible2; }
    public double getIsp1() { return isp1; }
    public double getIsp2() { return isp2; }
    public double getCapacidadCarga() { return capacidadCarga; }
    public double getCapacidadOxigeno() { return capacidadOxigeno; }
    public boolean isPermitidoTripulacion() { return permitidoTripulacion; }
    public String getDescripcion() { return descripcion; }
    public String getNota() { return nota; }
}