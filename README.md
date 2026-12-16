# Estructuras de datos lineales

**Proyecto:** `icc-est-u2-actualizado`  
**Integrante:** Elian Rivera

## Descripción

Proyecto de implementación de estructuras de datos lineales en Java.
Organiza ejemplos de clase, demostraciones guiadas y ejercicios prácticos de
pilas (`stacks`) siguiendo una arquitectura modular por paquetes.

## Organización del proyecto

```text
src/
├── App.java
├── modelo/
│   └── Persona.java
└── stacks/
    ├── StacksEjemplos.java
    ├── demos/
    │   ├── StacksDemos.java
    │   ├── StackDemo1.java
    │   ├── StackDemo2.java
    │   └── StackDemo3.java
    └── exercises/
        ├── StacksEjercicios.java
        ├── StackEjercicio1.java
        ├── StackEjercicio2.java
        ├── StackEjercicio3.java
        ├── StackEjercicio5.java
        ├── StackEjercicio6.java
        ├── StackEjercicio7.java
        └── StackEjercicio8.java
```

## Componentes

| Componente | Responsabilidad |
|---|---|
| `App.java` | Punto de entrada del proyecto; instancia `StacksEjemplos`, `StacksDemos` y `StacksEjercicios`. |
| `modelo/` | Modelos de datos compartidos (`Persona.java`). |
| `stacks/` | Implementaciones, ejemplos y aplicaciones de pilas. |
| `demos/` | Demostraciones guiadas del material teórico (`StackDemo1`, `StackDemo2`, `StackDemo3`). |
| `exercises/` | Soluciones de los 7 ejercicios prácticos seleccionados (`3.01`, `3.02`, `3.03`, `3.05`, `3.06`, `3.07` y `3.08`). |
| `StacksEjemplos.java` | Ejemplos desarrollados en clase. |
| `StacksDemos.java` | Coordinación y ejecución de las tres demostraciones guiadas. |
| `StacksEjercicios.java` | Coordinación y ejecución de los siete ejercicios prácticos. |

## Ejecución

`App.java` constituye el único punto de entrada del proyecto.

Las clases coordinadoras (`StacksEjemplos`, `StacksDemos` y `StacksEjercicios`) ejecutan mediante `run()` los ejemplos, demostraciones y ejercicios implementados en archivos independientes, sin definir métodos `main` adicionales.

## Ejercicios resueltos (`stacks.exercises`)

- **3.01 (`StackEjercicio1`):** Registro de números enteros con control de pila vacía.
- **3.02 (`StackEjercicio2`):** Inversión de caracteres de una cadena mediante `Deque`.
- **3.03 (`StackEjercicio3`):** Extracción de los últimos `k` elementos de una pila.
- **3.05 (`StackEjercicio5`):** Conversión de números decimales no negativos a binario.
- **3.06 (`StackEjercicio6`):** Copia independiente de una pila conservando el orden LIFO original.
- **3.07 (`StackEjercicio7`):** Eliminación de todas las apariciones de un valor objetivo manteniendo el orden relativo.
- **3.08 (`StackEjercicio8`):** Diagnóstico de delimitadores retornando el índice del primer error o `-1` si es válido.

## Modelos compartidos

El paquete `modelo` contiene las clases reutilizables por las diferentes estructuras de datos.

```java
public record Persona(int id, String nombre, int edad) {}
```

## Material de referencia

- [Pilas en Java](https://pablot18.github.io/icc-mat-estructura_datos/03-data-structures/3.1.1-stacks/java/index.html)