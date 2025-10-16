# 🧩 Ejemplo de Arquitectura MVC en Java

Este proyecto es un ejemplo básico de cómo implementar el patrón **MVC (Modelo - Vista - Controlador)** en Java.  
El ejemplo simula un registro simple de notas de estudiantes, mostrando cómo separar la lógica de datos, la interfaz y el control.

---

## 📂 Estructura del Proyecto


mvc-ejemplo/
├── model/
│ └── Estudiante.java
├── view/
│ └── EstudianteView.java
├── controller/
│ └── EstudianteController.java
└── Main.java


### 🧠 Modelo (`model/Estudiante.java`)
Contiene la estructura de datos y la lógica del negocio.  
Define los atributos del estudiante (`nombre`, `nota`) y sus métodos `get` y `set`.

### 🎨 Vista (`view/EstudianteView.java`)
Muestra la información al usuario.  
En este ejemplo, la salida se realiza en **consola**.

### ⚙️ Controlador (`controller/EstudianteController.java`)
Conecta el modelo con la vista.  
Recibe los cambios del usuario y actualiza el modelo, luego ordena a la vista que muestre la información.

### 🚀 Clase Principal (`Main.java`)
Crea las instancias del modelo, vista y controlador, y simula la interacción entre ellos.

---

## 💻 Requisitos Previos

- **Java 17** o superior instalado  
  Verifica con:
  ```bash
  java --version


