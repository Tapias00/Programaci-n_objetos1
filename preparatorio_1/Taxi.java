public class Taxi extends Vehiculo {
    // Atributos específicos del taxi
    private String numeroLicencia;
    private String color;
    private boolean disponible;
    
    // Constructor
    public Taxi(String placa, String marca, int añoFabricacion, String codigoInterno, 
                String numeroLicencia, String color) {
        super(placa, marca, añoFabricacion, codigoInterno);
        this.numeroLicencia = numeroLicencia;
        this.color = color;
        this.disponible = true;
    }
    
    // Métodos de acceso para encapsulamiento
    public String getNumeroLicencia() {
        return numeroLicencia;
    }
    
    public String getColor() {
        return color;
    }
    
    public boolean isDisponible() {
        return disponible;
    }
    
    // Métodos de modificación para encapsulamiento
    public void setNumeroLicencia(String numeroLicencia) {
        this.numeroLicencia = numeroLicencia;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    // Sobrescritura del método abstracto para polimorfismo
    @Override
    public double calcularCostoMantenimiento() {
        // Costo fijo medio para taxis
        double costoBase = 300.0;
        double costoPorAño = (2024 - getAñoFabricacion()) * 30.0;
        double costoDisponibilidad = disponible ? 0 : 50.0; // Penalización si no está disponible
        
        return costoBase + costoPorAño + costoDisponibilidad;
    }
    
    // Sobrescritura del método toString
    @Override
    public String toString() {
        return super.toString() + ", Tipo: Taxi, Licencia: " + numeroLicencia + 
               ", Color: " + color + ", Disponible: " + (disponible ? "Sí" : "No");
    }
} 