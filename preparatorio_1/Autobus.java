public class Autobus extends Vehiculo {
    // Atributos específicos del autobús
    private int capacidadPasajeros;
    private int numeroRuta;
    
    // Constructor
    public Autobus(String placa, String marca, int añoFabricacion, String codigoInterno, 
                   int capacidadPasajeros, int numeroRuta) {
        super(placa, marca, añoFabricacion, codigoInterno);
        this.capacidadPasajeros = capacidadPasajeros;
        this.numeroRuta = numeroRuta;
    }
    
    // Métodos de acceso para encapsulamiento
    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }
    
    public int getNumeroRuta() {
        return numeroRuta;
    }
    
    // Métodos de modificación para encapsulamiento
    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }
    
    public void setNumeroRuta(int numeroRuta) {
        this.numeroRuta = numeroRuta;
    }
    
    // Sobrescritura del método abstracto para polimorfismo
    @Override
    public double calcularCostoMantenimiento() {
        // Costo fijo alto para autobuses
        double costoBase = 500.0;
        double costoPorPasajero = capacidadPasajeros * 2.0;
        double costoPorAño = (2024 - getAñoFabricacion()) * 50.0;
        
        return costoBase + costoPorPasajero + costoPorAño;
    }
    
    // Sobrescritura del método toString
    @Override
    public String toString() {
        return super.toString() + ", Tipo: Autobús, Capacidad: " + capacidadPasajeros + 
               " pasajeros, Ruta: " + numeroRuta;
    }
} 