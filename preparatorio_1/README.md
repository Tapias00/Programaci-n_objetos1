# Sistema de Gestión de Flota de Vehículos

## Descripción del Sistema

Este sistema implementa una solución completa para la gestión de flota de vehículos de una empresa de transporte urbano, incluyendo autobuses, taxis y motocicletas de reparto.

## Arquitectura del Sistema

### 1. Clase Abstracta Base: `Vehiculo`
- **Abstracción**: La clase `Vehiculo` es abstracta y no puede instanciarse directamente
- **Encapsulamiento**: Todos los atributos son privados y se acceden mediante getters y setters
- **Método Abstracto**: `calcularCostoMantenimiento()` que debe ser implementado por las subclases

### 2. Clases Concretas que Heredan de `Vehiculo`

#### `Autobus`
- Atributos específicos: capacidad de pasajeros, número de ruta
- Costo de mantenimiento: alto (costo base + costo por pasajero + costo por año)

#### `Taxi`
- Atributos específicos: número de licencia, color, disponibilidad
- Costo de mantenimiento: medio (costo base + costo por año + penalización por indisponibilidad)

#### `Motocicleta`
- Atributos específicos: capacidad de carga, tipo de combustible, cilindrada
- Costo de mantenimiento: bajo (costo base + costo por carga + costo por cilindrada + costo por año)

### 3. Clase Principal: `SistemaGestionFlota`
- Gestiona la colección de vehículos
- Implementa métodos para agregar, buscar y mostrar vehículos
- Demuestra el uso de polimorfismo y sobrecarga

## Implementación de los Pilares de POO

### 🔒 **Encapsulamiento**
- Todos los atributos son privados (`private`)
- Acceso controlado mediante métodos públicos (`getters` y `setters`)
- Los datos internos están protegidos de acceso directo externo

### 🏗️ **Herencia**
- `Autobus`, `Taxi` y `Motocicleta` heredan de la clase base `Vehiculo`
- Comparten atributos comunes (placa, marca, año de fabricación, código interno)
- Evita duplicación de código y facilita el mantenimiento

### 🎭 **Abstracción**
- La clase `Vehiculo` es abstracta y representa el concepto general
- No se puede crear una instancia directa de `Vehiculo`
- Define la interfaz común para todos los tipos de vehículos

### 🔄 **Polimorfismo**
- El método `calcularCostoMantenimiento()` se comporta diferente según el tipo de vehículo
- Se puede tratar a todos los vehículos de manera uniforme a través de la referencia base
- Permite agregar nuevos tipos de vehículos sin modificar el código existente

### ⚡ **Sobrecarga (Overloading)**
- El método `registrarMantenimiento()` tiene dos versiones:
  - `registrarMantenimiento(String placa)`
  - `registrarMantenimiento(String codigoInterno, boolean esCodigoInterno)`
- Mismo nombre, diferentes parámetros

### 🔀 **Sobrescritura (Overriding)**
- Cada subclase redefine el método `calcularCostoMantenimiento()`
- Cada subclase redefine el método `toString()`
- Comportamiento específico según el tipo de vehículo

## Características del Sistema

### Gestión de Flota
- Agregar vehículos de diferentes tipos
- Mostrar información completa de la flota
- Búsqueda por placa o código interno

### Cálculo de Costos
- Cálculo automático de costos de mantenimiento
- Diferentes fórmulas según el tipo de vehículo
- Consideración de factores específicos (capacidad, año, etc.)

### Registro de Mantenimiento
- Múltiples formas de identificación (placa o código interno)
- Sistema flexible de registro
- Trazabilidad completa de operaciones

## Ejecución del Sistema

Para ejecutar el sistema:

```bash
javac *.java
java SistemaGestionFlota
```

## Salida Esperada

El sistema mostrará:
1. Lista completa de vehículos en la flota
2. Costos de mantenimiento calculados para cada vehículo
3. Registro de mantenimientos usando sobrecarga
4. Búsquedas de vehículos por diferentes criterios
5. Demostración de polimorfismo

## Ventajas del Diseño

- **Extensibilidad**: Fácil agregar nuevos tipos de vehículos
- **Mantenibilidad**: Código organizado y reutilizable
- **Flexibilidad**: Múltiples formas de operar con los vehículos
- **Robustez**: Validación y control de acceso a datos
- **Escalabilidad**: Estructura preparada para crecimiento futuro

## Consideraciones de Diseño

- Uso de colecciones genéricas para manejo de flota
- Implementación de patrones de diseño estándar
- Código autodocumentado con comentarios explicativos
- Manejo de errores y validaciones básicas
- Interfaz de usuario por consola para demostración 