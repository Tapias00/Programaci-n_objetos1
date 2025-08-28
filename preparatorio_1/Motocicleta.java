public class Motocicleta extends Vehiculo {
    // Atributos específicos de la motocicleta
    private double capacidadCarga;
    private String tipoCombustible;
    private int cilindrada;
    
    // Constructor
    public Motocicleta(String placa, String marca, int añoFabricacion, String codigoInterno, 
                       double capacidadCarga, String tipoCombustible, int cilindrada) {
        super(placa, marca, añoFabricacion, codigoInterno);
        this.capacidadCarga = capacidadCarga;
        this.tipoCombustible = tipoCombustible;
        this.cilindrada = cilindrada;
    }
    
    // Métodos de acceso para encapsulamiento
    public double getCapacidadCarga() {
        return capacidadCarga;
    }
    
    public String getTipoCombustible() {
        return tipoCombustible;
    }
    
    public int getCilindrada() {
        return cilindrada;
    }
    
    // Métodos de modificación para encapsulamiento
    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }
    
    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }
    
    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
    
    // Sobrescritura del método abstracto para polimorfismo
    @Override
    public double calcularCostoMantenimiento() {
        // Costo fijo bajo para motocicletas
        double costoBase = 150.0;
        double costoPorCarga = capacidadCarga * 5.0;
        double costoPorCilindrada = cilindrada * 0.5;
        double costoPorAño = (2024 - getAñoFabricacion()) * 20.0;
        
        return costoBase + costoPorCarga + costoPorCilindrada + costoPorAño;
    }
    
    // Sobrescritura del método toString
    @Override
    public String toString() {
        return super.toString() + ", Tipo: Motocicleta, Capacidad de carga: " + capacidadCarga + 
               " kg, Combustible: " + tipoCombustible + ", Cilindrada: " + cilindrada + "cc";
    }
} 