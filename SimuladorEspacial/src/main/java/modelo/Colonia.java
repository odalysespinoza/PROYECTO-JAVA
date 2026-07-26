package modelo;

public class Colonia {
    private final Destino destino;
    private int poblacion;
    private double recursos;
    private double comida;
    private double oxigeno;
    private double energia;
    private int habitats;
    private int invernaderos;
    private int panelesSolares;
    private int plantasOxigeno;

    public Colonia(Destino destino) {
        this.destino = destino;
        this.poblacion = 0;
        this.recursos = 0;
        this.comida = 0;
        this.oxigeno = 0;
        this.energia = 0;
        this.habitats = 0;
        this.invernaderos = 0;
        this.panelesSolares = 0;
        this.plantasOxigeno = 0;
    }

    public Destino getDestino() { return destino; }
    public int getPoblacion() { return poblacion; }
    public void setPoblacion(int poblacion) { this.poblacion = Math.max(0, poblacion); }
    public void addPoblacion(int cantidad) { this.poblacion = Math.max(0, this.poblacion + cantidad); }
    
    public double getRecursos() { return recursos; }
    public void setRecursos(double recursos) { this.recursos = Math.max(0, recursos); }
    public void addRecursos(double cantidad) { this.recursos = Math.max(0, this.recursos + cantidad); }
    public void restarRecursos(double cantidad) { this.recursos = Math.max(0, this.recursos - cantidad); }
    
    public double getComida() { return comida; }
    public void setComida(double comida) { this.comida = Math.max(0, comida); }
    public void addComida(double cantidad) { this.comida = Math.max(0, this.comida + cantidad); }
    public void restarComida(double cantidad) { this.comida = Math.max(0, this.comida - cantidad); }
    
    public double getOxigeno() { return oxigeno; }
    public void setOxigeno(double oxigeno) { this.oxigeno = Math.max(0, oxigeno); }
    public void addOxigeno(double cantidad) { this.oxigeno = Math.max(0, this.oxigeno + cantidad); }
    public void restarOxigeno(double cantidad) { this.oxigeno = Math.max(0, this.oxigeno - cantidad); }
    
    public double getEnergia() { return energia; }
    public void setEnergia(double energia) { this.energia = Math.max(0, energia); }
    public void addEnergia(double cantidad) { this.energia = Math.max(0, this.energia + cantidad); }
    public void restarEnergia(double cantidad) { this.energia = Math.max(0, this.energia - cantidad); }
    
    public int getHabitats() { return habitats; }
    public void setHabitats(int habitats) { this.habitats = Math.max(0, habitats); }
    public void addHabitats(int cantidad) { this.habitats = Math.max(0, this.habitats + cantidad); }
    
    public int getInvernaderos() { return invernaderos; }
    public void setInvernaderos(int invernaderos) { this.invernaderos = Math.max(0, invernaderos); }
    public void addInvernaderos(int cantidad) { this.invernaderos = Math.max(0, this.invernaderos + cantidad); }
    
    public int getPanelesSolares() { return panelesSolares; }
    public void setPanelesSolares(int panelesSolares) { this.panelesSolares = Math.max(0, panelesSolares); }
    public void addPanelesSolares(int cantidad) { this.panelesSolares = Math.max(0, this.panelesSolares + cantidad); }
    
    public int getPlantasOxigeno() { return plantasOxigeno; }
    public void setPlantasOxigeno(int plantasOxigeno) { this.plantasOxigeno = Math.max(0, plantasOxigeno); }
    public void addPlantasOxigeno(int cantidad) { this.plantasOxigeno = Math.max(0, this.plantasOxigeno + cantidad); }

    public double getAutonomiaComida() {
        return poblacion > 0 ? comida / (poblacion * 0.5) : Double.POSITIVE_INFINITY;
    }

    public double getAutonomiaOxigeno() {
        return poblacion > 0 ? oxigeno / (poblacion * 0.2) : Double.POSITIVE_INFINITY;
    }

    public double getAutonomiaEnergia() {
        return poblacion > 0 ? energia / (poblacion * 0.3) : Double.POSITIVE_INFINITY;
    }

    public double getAutonomiaTotal() {
        if (poblacion == 0) return Double.POSITIVE_INFINITY;
        return (getAutonomiaComida() + getAutonomiaOxigeno() + getAutonomiaEnergia()) / 3;
    }

    public String getEstado() {
        if (poblacion == 0) return "SIN COLONIA";
        double autonomia = getAutonomiaTotal();
        if (autonomia > 100) return "AUTOSUFICIENTE";
        if (autonomia > 30) return "SEMI-AUTÓNOMA";
        return "DEPENDIENTE (necesita misiones)";
    }
}