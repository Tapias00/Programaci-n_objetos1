import java.util.ArrayList;
import java.util.List;

public class SistemaGestionFlota {
    private List<Vehiculo> flota;
    
    public SistemaGestionFlota() {
        this.flota = new ArrayList<>();
    }
    
    // Método para agregar vehículos a la flota
    public void agregarVehiculo(Vehiculo vehiculo) {
        flota.add(vehiculo);
        System.out.println("Vehículo agregado a la flota: " + vehiculo.getPlaca());
    }
    
    // Método para mostrar todos los vehículos de la flota
    public void mostrarFlota() {
        System.out.println("\n=== FLOTA DE VEHÍCULOS ===");
        for (Vehiculo vehiculo : flota) {
            System.out.println(vehiculo);
        }
    }
    
    // Método para calcular costos de mantenimiento de toda la flota
    public void calcularCostosMantenimiento() {
        System.out.println("\n=== COSTOS DE MANTENIMIENTO ===");
        double costoTotal = 0;
        
        for (Vehiculo vehiculo : flota) {
            double costo = vehiculo.calcularCostoMantenimiento();
            System.out.println("Vehículo " + vehiculo.getPlaca() + ": $" + String.format("%.2f", costo));
            costoTotal += costo;
        }
        
        System.out.println("Costo total de mantenimiento: $" + String.format("%.2f", costoTotal));
    }
    
    // Método para registrar mantenimiento usando sobrecarga
    public void registrarMantenimientoFlota() {
        System.out.println("\n=== REGISTRO DE MANTENIMIENTO ===");
        
        for (Vehiculo vehiculo : flota) {
            // Usando sobrecarga - por placa
            vehiculo.registrarMantenimiento(vehiculo.getPlaca());
            
            // Usando sobrecarga - por código interno
            vehiculo.registrarMantenimiento(vehiculo.getCodigoInterno(), true);
        }
    }
    
    // Método para buscar vehículo por placa
    public Vehiculo buscarPorPlaca(String placa) {
        for (Vehiculo vehiculo : flota) {
            if (vehiculo.getPlaca().equals(placa)) {
                return vehiculo;
            }
        }
        return null;
    }
    
    // Método para buscar vehículo por código interno
    public Vehiculo buscarPorCodigoInterno(String codigo) {
        for (Vehiculo vehiculo : flota) {
            if (vehiculo.getCodigoInterno().equals(codigo)) {
                return vehiculo;
            }
        }
        return null;
    }
    
    public static void main(String[] args) {
        // Crear instancia del sistema
        SistemaGestionFlota sistema = new SistemaGestionFlota();
        
        // Crear diferentes tipos de vehículos
        Autobus autobus1 = new Autobus("ABC123", "Mercedes", 2020, "BUS001", 50, 101);
        Autobus autobus2 = new Autobus("XYZ789", "Volvo", 2019, "BUS002", 45, 102);
        
        Taxi taxi1 = new Taxi("TAX456", "Toyota", 2021, "TAX001", "LIC001", "Amarillo");
        Taxi taxi2 = new Taxi("TAX789", "Honda", 2022, "TAX002", "LIC002", "Verde");
        
        Motocicleta moto1 = new Motocicleta("MOT123", "Honda", 2023, "MOT001", 150.0, "Gasolina", 125);
        Motocicleta moto2 = new Motocicleta("MOT456", "Yamaha", 2022, "MOT002", 200.0, "Gasolina", 150);
        
        // Agregar vehículos a la flota
        sistema.agregarVehiculo(autobus1);
        sistema.agregarVehiculo(autobus2);
        sistema.agregarVehiculo(taxi1);
        sistema.agregarVehiculo(taxi2);
        sistema.agregarVehiculo(moto1);
        sistema.agregarVehiculo(moto2);
        
        // Mostrar la flota completa
        sistema.mostrarFlota();
        
        // Calcular costos de mantenimiento (polimorfismo)
        sistema.calcularCostosMantenimiento();
        
        // Registrar mantenimientos (sobrecarga)
        sistema.registrarMantenimientoFlota();
        
        // Demostrar búsqueda de vehículos
        System.out.println("\n=== BÚSQUEDA DE VEHÍCULOS ===");
        Vehiculo encontrado = sistema.buscarPorPlaca("ABC123");
        if (encontrado != null) {
            System.out.println("Vehículo encontrado por placa: " + encontrado);
        }
        
        encontrado = sistema.buscarPorCodigoInterno("TAX001");
        if (encontrado != null) {
            System.out.println("Vehículo encontrado por código interno: " + encontrado);
        }
        
        // Demostrar polimorfismo con diferentes tipos de vehículos
        System.out.println("\n=== DEMOSTRACIÓN DE POLIMORFISMO ===");
        List<Vehiculo> vehiculos = new ArrayList<>();
        vehiculos.add(autobus1);
        vehiculos.add(taxi1);
        vehiculos.add(moto1);
        
        for (Vehiculo v : vehiculos) {
            System.out.println("Tipo: " + v.getClass().getSimpleName() + 
                             " - Costo mantenimiento: $" + String.format("%.2f", v.calcularCostoMantenimiento()));
        }
    }
} 