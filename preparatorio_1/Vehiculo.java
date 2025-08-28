public abstract class Vehiculo {
    // Atributos privados para encapsulamiento
    private String placa;
    private String marca;
    private int añoFabricacion;
    private String codigoInterno;
    
    // Constructor
    public Vehiculo(String placa, String marca, int añoFabricacion, String codigoInterno) {
        this.placa = placa;
        this.marca = marca;
        this.añoFabricacion = añoFabricacion;
        this.codigoInterno = codigoInterno;
    }
    
    // Métodos de acceso (getters) para encapsulamiento
    public String getPlaca() {
        return placa;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public int getAñoFabricacion() {
        return añoFabricacion;
    }
    
    public String getCodigoInterno() {
        return codigoInterno;
    }
    
    // Métodos de modificación (setters) para encapsulamiento
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setAñoFabricacion(int añoFabricacion) {
        this.añoFabricacion = añoFabricacion;
    }
    
    public void setCodigoInterno(String codigoInterno) {
        this.codigoInterno = codigoInterno;
    }
    
    // Método abstracto para polimorfismo - cada subclase debe implementarlo
    public abstract double calcularCostoMantenimiento();
    
    // Método para registrar mantenimiento con sobrecarga
    public void registrarMantenimiento(String placa) {
        System.out.println("Mantenimiento registrado para vehículo con placa: " + placa);
    }
    
    public void registrarMantenimiento(String codigoInterno, boolean esCodigoInterno) {
        if (esCodigoInterno) {
            System.out.println("Mantenimiento registrado para vehículo con código interno: " + codigoInterno);
        }
    }
    
    // Método toString para mostrar información del vehículo
    @Override
    public String toString() {
        return "Placa: " + placa + ", Marca: " + marca + ", Año: " + añoFabricacion + ", Código: " + codigoInterno;
    }
} 