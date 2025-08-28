import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class MenuInteractivo {
    private SistemaGestionFlota sistema;
    private Scanner scanner;
    
    public MenuInteractivo() {
        this.sistema = new SistemaGestionFlota();
        this.scanner = new Scanner(System.in);
        inicializarFlota(); // Agregar algunos vehículos de ejemplo
    }
    
    // Inicializar la flota con algunos vehículos de ejemplo
    private void inicializarFlota() {
        Autobus autobus1 = new Autobus("ABC123", "Mercedes", 2020, "BUS001", 50, 101);
        Autobus autobus2 = new Autobus("XYZ789", "Volvo", 2019, "BUS002", 45, 102);
        
        Taxi taxi1 = new Taxi("TAX456", "Toyota", 2021, "TAX001", "LIC001", "Amarillo");
        Taxi taxi2 = new Taxi("TAX789", "Honda", 2022, "TAX002", "LIC002", "Verde");
        
        Motocicleta moto1 = new Motocicleta("MOT123", "Honda", 2023, "MOT001", 150.0, "Gasolina", 125);
        Motocicleta moto2 = new Motocicleta("MOT456", "Yamaha", 2022, "MOT002", 200.0, "Gasolina", 150);
        
        sistema.agregarVehiculo(autobus1);
        sistema.agregarVehiculo(autobus2);
        sistema.agregarVehiculo(taxi1);
        sistema.agregarVehiculo(taxi2);
        sistema.agregarVehiculo(moto1);
        sistema.agregarVehiculo(moto2);
        
        System.out.println("✅ Flota inicializada con 6 vehículos de ejemplo");
    }
    
    // Mostrar el menú principal
    public void mostrarMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("🚗 SISTEMA DE GESTIÓN DE FLOTA DE VEHÍCULOS");
            System.out.println("=".repeat(60));
            System.out.println("1. 📋 Mostrar toda la flota");
            System.out.println("2. 💰 Calcular costos de mantenimiento");
            System.out.println("3. 🔧 Registrar mantenimientos");
            System.out.println("4. 🔍 Buscar vehículo por placa");
            System.out.println("5. 🔍 Buscar vehículo por código interno");
            System.out.println("6. ➕ Agregar nuevo vehículo");
            System.out.println("7. 🚌 Agregar autobús");
            System.out.println("8. 🚕 Agregar taxi");
            System.out.println("9. 🏍️ Agregar motocicleta");
            System.out.println("10. 🎭 Demostrar polimorfismo");
            System.out.println("11. 📚 Explicar conceptos de POO");
            System.out.println("0. ❌ Salir del sistema");
            System.out.println("=".repeat(60));
            
            System.out.print("Seleccione una opción: ");
            int opcion = obtenerEntero();
            
            switch (opcion) {
                case 1:
                    mostrarFlota();
                    break;
                case 2:
                    calcularCostos();
                    break;
                case 3:
                    registrarMantenimientos();
                    break;
                case 4:
                    buscarPorPlaca();
                    break;
                case 5:
                    buscarPorCodigo();
                    break;
                case 6:
                    agregarVehiculo();
                    break;
                case 7:
                    agregarAutobus();
                    break;
                case 8:
                    agregarTaxi();
                    break;
                case 9:
                    agregarMotocicleta();
                    break;
                case 10:
                    demostrarPolimorfismo();
                    break;
                case 11:
                    explicarConceptosPOO();
                    break;
                case 0:
                    System.out.println("👋 ¡Gracias por usar el sistema! ¡Hasta luego!");
                    scanner.close();
                    return;
                default:
                    System.out.println("❌ Opción no válida. Intente nuevamente.");
            }
            
            System.out.println("\nPresione ENTER para continuar...");
            scanner.nextLine();
        }
    }
    
    // Opción 1: Mostrar toda la flota
    private void mostrarFlota() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📋 MOSTRANDO TODA LA FLOTA");
        System.out.println("=".repeat(60));
        sistema.mostrarFlota();
    }
    
    // Opción 2: Calcular costos de mantenimiento
    private void calcularCostos() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("💰 CALCULANDO COSTOS DE MANTENIMIENTO");
        System.out.println("=".repeat(60));
        sistema.calcularCostosMantenimiento();
    }
    
    // Opción 3: Registrar mantenimientos
    private void registrarMantenimientos() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🔧 REGISTRANDO MANTENIMIENTOS");
        System.out.println("=".repeat(60));
        sistema.registrarMantenimientoFlota();
    }
    
    // Opción 4: Buscar vehículo por placa
    private void buscarPorPlaca() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🔍 BUSCAR VEHÍCULO POR PLACA");
        System.out.println("=".repeat(60));
        
        System.out.print("Ingrese la placa a buscar: ");
        String placa = scanner.nextLine();
        
        Vehiculo encontrado = sistema.buscarPorPlaca(placa);
        if (encontrado != null) {
            System.out.println("✅ Vehículo encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("❌ No se encontró ningún vehículo con la placa: " + placa);
        }
    }
    
    // Opción 5: Buscar vehículo por código interno
    private void buscarPorCodigo() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🔍 BUSCAR VEHÍCULO POR CÓDIGO INTERNO");
        System.out.println("=".repeat(60));
        
        System.out.print("Ingrese el código interno a buscar: ");
        String codigo = scanner.nextLine();
        
        Vehiculo encontrado = sistema.buscarPorCodigoInterno(codigo);
        if (encontrado != null) {
            System.out.println("✅ Vehículo encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("❌ No se encontró ningún vehículo con el código: " + codigo);
        }
    }
    
    // Opción 6: Agregar vehículo genérico
    private void agregarVehiculo() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("➕ AGREGAR NUEVO VEHÍCULO");
        System.out.println("=".repeat(60));
        System.out.println("⚠️  No se pueden crear vehículos genéricos (clase abstracta)");
        System.out.println("💡 Use las opciones 7, 8 o 9 para agregar tipos específicos");
    }
    
    // Opción 7: Agregar autobús
    private void agregarAutobus() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚌 AGREGAR NUEVO AUTOBÚS");
        System.out.println("=".repeat(60));
        
        try {
            System.out.print("Placa: ");
            String placa = scanner.nextLine();
            
            System.out.print("Marca: ");
            String marca = scanner.nextLine();
            
            System.out.print("Año de fabricación: ");
            int año = obtenerEntero();
            
            System.out.print("Código interno: ");
            String codigo = scanner.nextLine();
            
            System.out.print("Capacidad de pasajeros: ");
            int capacidad = obtenerEntero();
            
            System.out.print("Número de ruta: ");
            int ruta = obtenerEntero();
            
            Autobus nuevoAutobus = new Autobus(placa, marca, año, codigo, capacidad, ruta);
            sistema.agregarVehiculo(nuevoAutobus);
            
            System.out.println("✅ Autobús agregado exitosamente!");
            
        } catch (Exception e) {
            System.out.println("❌ Error al crear el autobús: " + e.getMessage());
        }
    }
    
    // Opción 8: Agregar taxi
    private void agregarTaxi() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚕 AGREGAR NUEVO TAXI");
        System.out.println("=".repeat(60));
        
        try {
            System.out.print("Placa: ");
            String placa = scanner.nextLine();
            
            System.out.print("Marca: ");
            String marca = scanner.nextLine();
            
            System.out.print("Año de fabricación: ");
            int año = obtenerEntero();
            
            System.out.print("Código interno: ");
            String codigo = scanner.nextLine();
            
            System.out.print("Número de licencia: ");
            String licencia = scanner.nextLine();
            
            System.out.print("Color: ");
            String color = scanner.nextLine();
            
            Taxi nuevoTaxi = new Taxi(placa, marca, año, codigo, licencia, color);
            sistema.agregarVehiculo(nuevoTaxi);
            
            System.out.println("✅ Taxi agregado exitosamente!");
            
        } catch (Exception e) {
            System.out.println("❌ Error al crear el taxi: " + e.getMessage());
        }
    }
    
    // Opción 9: Agregar motocicleta
    private void agregarMotocicleta() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🏍️ AGREGAR NUEVA MOTOCICLETA");
        System.out.println("=".repeat(60));
        
        try {
            System.out.print("Placa: ");
            String placa = scanner.nextLine();
            
            System.out.print("Marca: ");
            String marca = scanner.nextLine();
            
            System.out.print("Año de fabricación: ");
            int año = obtenerEntero();
            
            System.out.print("Código interno: ");
            String codigo = scanner.nextLine();
            
            System.out.print("Capacidad de carga (kg): ");
            double carga = obtenerDouble();
            
            System.out.print("Tipo de combustible: ");
            String combustible = scanner.nextLine();
            
            System.out.print("Cilindrada (cc): ");
            int cilindrada = obtenerEntero();
            
            Motocicleta nuevaMoto = new Motocicleta(placa, marca, año, codigo, carga, combustible, cilindrada);
            sistema.agregarVehiculo(nuevaMoto);
            
            System.out.println("✅ Motocicleta agregada exitosamente!");
            
        } catch (Exception e) {
            System.out.println("❌ Error al crear la motocicleta: " + e.getMessage());
        }
    }
    
    // Opción 10: Demostrar polimorfismo
    private void demostrarPolimorfismo() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🎭 DEMOSTRACIÓN DE POLIMORFISMO");
        System.out.println("=".repeat(60));
        
        System.out.println("📖 Explicación del polimorfismo:");
        System.out.println("   - Todos los vehículos se tratan como 'Vehiculo'");
        System.out.println("   - Cada uno calcula su costo de manera diferente");
        System.out.println("   - El mismo método se comporta según el tipo real");
        
        System.out.println("\n🔍 Demostración práctica:");
        List<Vehiculo> vehiculos = new ArrayList<>();
        
        // Crear diferentes tipos de vehículos
        vehiculos.add(new Autobus("DEMO1", "Demo", 2020, "DEMO001", 30, 999));
        vehiculos.add(new Taxi("DEMO2", "Demo", 2020, "DEMO002", "LIC999", "Rojo"));
        vehiculos.add(new Motocicleta("DEMO3", "Demo", 2020, "DEMO003", 100.0, "Gasolina", 100));
        
        System.out.println("\n📊 Comparando costos de mantenimiento:");
        for (Vehiculo v : vehiculos) {
            System.out.printf("   %s: $%.2f%n", 
                v.getClass().getSimpleName(), 
                v.calcularCostoMantenimiento());
        }
        
        System.out.println("\n💡 Observa cómo el mismo método 'calcularCostoMantenimiento()'");
        System.out.println("   produce resultados diferentes según el tipo de vehículo.");
    }
    
    // Opción 11: Explicar conceptos de POO
    private void explicarConceptosPOO() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📚 CONCEPTOS DE PROGRAMACIÓN ORIENTADA A OBJETOS");
        System.out.println("=".repeat(60));
        
        System.out.println("🔒 ENCAPSULAMIENTO:");
        System.out.println("   - Los atributos son privados (private)");
        System.out.println("   - Solo se acceden mediante getters y setters");
        System.out.println("   - Protege los datos de acceso directo");
        
        System.out.println("\n🏗️ HERENCIA:");
        System.out.println("   - Autobus, Taxi y Motocicleta heredan de Vehiculo");
        System.out.println("   - Comparten atributos comunes (placa, marca, año)");
        System.out.println("   - Evitan duplicación de código");
        
        System.out.println("\n🎭 ABSTRACCIÓN:");
        System.out.println("   - Vehiculo es una clase abstracta");
        System.out.println("   - No se puede instanciar directamente");
        System.out.println("   - Define el concepto general de 'vehículo'");
        
        System.out.println("\n🔄 POLIMORFISMO:");
        System.out.println("   - El método calcularCostoMantenimiento() se comporta");
        System.out.println("     diferente según el tipo de vehículo");
        System.out.println("   - Permite tratar a todos como 'Vehiculo'");
        
        System.out.println("\n⚡ SOBRECARGA (Overloading):");
        System.out.println("   - registrarMantenimiento() tiene dos versiones:");
        System.out.println("     * Por placa: registrarMantenimiento(String placa)");
        System.out.println("     * Por código: registrarMantenimiento(String codigo, boolean esCodigo)");
        
        System.out.println("\n🔀 SOBRESCRITURA (Overriding):");
        System.out.println("   - Cada subclase redefine calcularCostoMantenimiento()");
        System.out.println("   - Cada subclase redefine toString()");
        System.out.println("   - Comportamiento específico según el tipo");
    }
    
    // Métodos auxiliares para entrada de datos
    private int obtenerEntero() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("❌ Error: Ingrese un número entero válido: ");
            }
        }
    }
    
    private double obtenerDouble() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("❌ Error: Ingrese un número decimal válido: ");
            }
        }
    }
    
    // Método main para ejecutar el menú
    public static void main(String[] args) {
        System.out.println("🚀 Iniciando Sistema de Gestión de Flota...");
        MenuInteractivo menu = new MenuInteractivo();
        menu.mostrarMenu();
    }
} 