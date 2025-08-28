# 🚗 INSTRUCCIONES DEL MENÚ INTERACTIVO

## 🎯 **¿Qué es el Menú Interactivo?**

El **`MenuInteractivo.java`** es una interfaz de usuario completa que te permite **explorar y probar** todas las funcionalidades del sistema de gestión de flota de vehículos. Es **perfecto para aprender POO** porque puedes ver en tiempo real cómo funcionan los conceptos.

---

## 🚀 **Cómo Ejecutar el Menú**

### **1. Compilar el Sistema**
```bash
javac *.java
```

### **2. Ejecutar el Menú**
```bash
java MenuInteractivo
```

---

## 📋 **OPCIONES DEL MENÚ EXPLICADAS**

### **🔍 OPCIONES DE CONSULTA (1-5)**

#### **1. 📋 Mostrar toda la flota**
- **¿Qué hace?** Muestra todos los vehículos en el sistema
- **¿Qué demuestra?** Herencia y polimorfismo en `toString()`
- **¿Por qué es útil?** Ver cómo cada tipo de vehículo se representa diferente

#### **2. 💰 Calcular costos de mantenimiento**
- **¿Qué hace?** Calcula costos para toda la flota
- **¿Qué demuestra?** **POLIMORFISMO** - mismo método, diferentes resultados
- **¿Por qué es útil?** Ver cómo `calcularCostoMantenimiento()` se comporta diferente según el tipo

#### **3. 🔧 Registrar mantenimientos**
- **¿Qué hace?** Registra mantenimientos usando sobrecarga
- **¿Qué demuestra?** **SOBRECARGA** - mismo método, diferentes parámetros
- **¿Por qué es útil?** Ver cómo un método puede tener múltiples versiones

#### **4. 🔍 Buscar vehículo por placa**
- **¿Qué hace?** Busca un vehículo específico por su placa
- **¿Qué demuestra?** Encapsulamiento y búsqueda en colecciones
- **¿Por qué es útil?** Practicar entrada de datos y búsquedas

#### **5. 🔍 Buscar vehículo por código interno**
- **¿Qué hace?** Busca un vehículo por su código interno
- **¿Qué demuestra?** Múltiples formas de identificar objetos
- **¿Por qué es útil?** Ver flexibilidad en el diseño del sistema

---

### **➕ OPCIONES DE CREACIÓN (6-9)**

#### **6. ➕ Agregar nuevo vehículo**
- **¿Qué hace?** Muestra por qué no se pueden crear vehículos genéricos
- **¿Qué demuestra?** **ABSTRACCIÓN** - clases abstractas no se instancian
- **¿Por qué es útil?** Entender la diferencia entre abstracto y concreto

#### **7. 🚌 Agregar autobús**
- **¿Qué hace?** Te guía para crear un nuevo autobús
- **¿Qué demuestra?** **HERENCIA** - constructor con `super()`
- **¿Por qué es útil?** Practicar creación de objetos y entrada de datos

#### **8. 🚕 Agregar taxi**
- **¿Qué hace?** Te guía para crear un nuevo taxi
- **¿Qué demuestra?** **ENCAPSULAMIENTO** - uso de getters/setters
- **¿Por qué es útil?** Ver cómo se protegen los datos

#### **9. 🏍️ Agregar motocicleta**
- **¿Qué hace?** Te guía para crear una nueva motocicleta
- **¿Qué demuestra?** **HERENCIA** - atributos específicos de la subclase
- **¿Por qué es útil?** Practicar con diferentes tipos de datos

---

### **🎓 OPCIONES EDUCATIVAS (10-11)**

#### **10. 🎭 Demostrar polimorfismo**
- **¿Qué hace?** Crea vehículos de ejemplo y muestra polimorfismo
- **¿Qué demuestra?** **POLIMORFISMO** en acción
- **¿Por qué es útil?** Ver el concepto más importante de POO funcionando

#### **11. 📚 Explicar conceptos de POO**
- **¿Qué hace?** Muestra explicaciones detalladas de cada concepto
- **¿Qué demuestra?** Resumen completo de lo aprendido
- **¿Por qué es útil?** Repasar antes de la prueba

---

## 💡 **CÓMO USAR EL MENÚ PARA APRENDER**

### **🎯 Para Principiantes (Primera vez)**
1. **Ejecuta el menú** y selecciona opción **11** (Explicar conceptos)
2. **Lee y entiende** cada concepto explicado
3. **Prueba la opción 1** (Mostrar flota) para ver la estructura
4. **Prueba la opción 2** (Calcular costos) para ver polimorfismo
5. **Prueba la opción 10** (Demostrar polimorfismo) para ver ejemplos

### **🔍 Para Practicar (Segunda vez)**
1. **Prueba las búsquedas** (opciones 4 y 5)
2. **Agrega nuevos vehículos** (opciones 7, 8, 9)
3. **Observa cómo cambia** la flota y los costos
4. **Experimenta** con diferentes valores

### **🎓 Para Dominar (Tercera vez)**
1. **Analiza el código** del menú
2. **Entiende cómo se implementa** cada funcionalidad
3. **Identifica patrones** de diseño
4. **Piensa en mejoras** o extensiones

---

## 🚨 **CONSEJOS IMPORTANTES**

### **✅ Hacer:**
- **Lee todas las opciones** antes de seleccionar
- **Experimenta** con diferentes valores
- **Observa** cómo cambian los resultados
- **Pregúntate** "¿por qué funciona así?"

### **❌ No hacer:**
- **No te frustres** si algo no funciona como esperas
- **No copies y pegues** sin entender
- **No te saltes** las explicaciones
- **No te limites** a una sola opción

---

## 🔬 **EJERCICIOS PRÁCTICOS**

### **Ejercicio 1: Explorar la Herencia**
1. Selecciona opción **1** (Mostrar flota)
2. Observa qué atributos comparten todos los vehículos
3. Observa qué atributos son específicos de cada tipo

### **Ejercicio 2: Ver Polimorfismo**
1. Selecciona opción **2** (Calcular costos)
2. Compara los costos de diferentes tipos de vehículos
3. Piensa por qué son diferentes

### **Ejercicio 3: Practicar Creación**
1. Selecciona opción **7** (Agregar autobús)
2. Crea un autobús con datos realistas
3. Verifica que se agregó correctamente

### **Ejercicio 4: Entender Abstracción**
1. Selecciona opción **6** (Agregar vehículo)
2. Lee el mensaje de error
3. Piensa por qué no se puede crear un "vehículo" genérico

---

## 🎯 **OBJETIVOS DE APRENDIZAJE**

### **Después de usar el menú, deberías poder:**
- ✅ **Explicar** qué es cada pilar de POO
- ✅ **Identificar** ejemplos de cada concepto en el código
- ✅ **Implementar** una estructura similar para otros problemas
- ✅ **Demostrar** cómo funciona el polimorfismo
- ✅ **Entender** por qué se usan clases abstractas

---

## 🚀 **PRÓXIMOS PASOS**

### **Una vez que domines el menú:**
1. **Modifica** el código para agregar nuevas funcionalidades
2. **Crea** nuevos tipos de vehículos
3. **Implementa** nuevos métodos polimórficos
4. **Diseña** tu propio sistema similar

---

## 💬 **¿Necesitas Ayuda?**

Si tienes dudas sobre:
- **Cómo usar alguna opción** → Lee esta guía
- **Por qué algo funciona así** → Usa la opción 11
- **Cómo implementar algo similar** → Analiza el código fuente
- **Conceptos de POO** → Practica con las opciones 10 y 11

---

**¡El menú interactivo es tu laboratorio de POO! Úsalo para experimentar, aprender y dominar todos los conceptos antes de tu prueba parcial.** 🎓✨ 