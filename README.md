# Proyecto Estructura de Datos 2.0

Aplicación educativa de escritorio desarrollada en **Java Swing** para la materia de Estructura de Datos (3er Semestre). Visualiza e implementa de forma interactiva las principales estructuras de datos y algoritmos del curso.

---

## Descripción

La aplicación permite explorar conceptos de estructuras de datos a través de cuatro secciones por cada tema:

1. **Explicación** — descripción teórica del concepto
2. **Algoritmo** — pseudocódigo del algoritmo
3. **Prueba de Escritorio** — seguimiento manual paso a paso
4. **Programa Interactivo** — ejecución y visualización en tiempo real

---

## Temas Cubiertos

### Primer Parcial
| Tema | Descripción |
|------|-------------|
| **Arreglos** | Operaciones básicas: insertar, eliminar, buscar, modificar |
| **Recursividad vs Iteración** | Comparativa con ejemplos prácticos |
| **Ordenamiento** | Burbuja, Selección, Inserción, QuickSort |
| **Búsqueda** | Búsqueda Binaria, Secuencial Ordenada y Desordenada |

### Segundo Parcial
| Tema | Descripción |
|------|-------------|
| **Listas Simples** | Lista simplemente enlazada con inserción, eliminación y recorrido |
| **Listas Dobles** | Lista doblemente enlazada con visualización gráfica |
| **Listas Circulares** | Lista circular con visualización gráfica |
| **Pilas** | Implementación LIFO con operaciones push/pop |
| **Colas** | Implementación FIFO con operaciones enqueue/dequeue |
| **Árboles Binarios** | Árbol de búsqueda con recorridos preorden, inorden y postorden |

---

## Requisitos

- **Java JDK 8** o superior
- **NetBeans IDE** (recomendado para abrir y compilar el proyecto)
- **MySQL** (opcional, para el módulo de autenticación)
- Sistema operativo: Windows / Linux / macOS

---

## Instalación y Ejecución

### Con NetBeans IDE
1. Clona el repositorio:
   ```bash
   git clone <url-del-repositorio>
   ```
2. Abre NetBeans IDE.
3. Ve a **File → Open Project** y selecciona la carpeta del proyecto.
4. Haz clic en **Run Project** (F6) o el botón ▶.

### Con Ant (línea de comandos)
```bash
# Compilar
ant compile

# Compilar y ejecutar
ant run

# Generar JAR distribuible
ant jar

# Limpiar archivos compilados
ant clean
```

### Ejecutar el JAR directamente
```bash
java -jar dist/Proyecto_Estructura_de_Datos_2.0.jar
```

---

## Estructura del Proyecto

```
Proyecto Estructura de Datos 2.0/
├── src/
│   ├── Controlador/          # Clases base: Nodo, NodoDoble, Datos, Dibujo
│   ├── Implementos/          # Conexión a BD y autenticación (CConexion, CLogin)
│   ├── Inicio/               # Pantalla de login, registro y menú principal
│   ├── PrimerParcial/
│   │   ├── Arreglos/         # Módulo de arreglos
│   │   ├── Recursividad/     # Módulo de recursividad e iteración
│   │   ├── Ordenamiento/     # Módulo de algoritmos de ordenamiento
│   │   └── Busqueda/         # Módulo de algoritmos de búsqueda
│   └── SegundoParcial/
│       ├── Modelo/           # ListaSimple, ListaDoble, ListaCircular, Pila, Cola, BaseArbol
│       ├── Listas/           # Paneles UI para listas simples, dobles y circulares
│       ├── Pilas/            # Módulo de pilas
│       ├── Colas/            # Módulo de colas
│       └── Arbol/            # Módulo de árboles binarios
├── build/                    # Archivos compilados (generado automáticamente)
├── dist/                     # JAR distribuible (generado automáticamente)
├── nbproject/                # Configuración de NetBeans
├── build.xml                 # Script de construcción Ant
└── README.md
```

---

## Tecnologías Utilizadas

- **Java Swing** — interfaz gráfica de usuario
- **Apache Ant** — sistema de construcción
- **NetBeans GUI Builder** — diseño de interfaces visuales
- **MySQL** — base de datos para autenticación de usuarios

---

## Autor

Proyecto desarrollado para la materia de **Estructura de Datos — 3er Semestre**.
