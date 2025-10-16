package view;

public class EstudianteView {
    public void mostrarEstudiante(String nombre, double nota) {
        System.out.println("=== Datos del Estudiante ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Nota: " + nota);
        System.out.println("============================");
    }

    public void mostrarMejorEstudiante (String nombre) {
         System.out.println("=== Datos del Estudiante ===" + nombre + " es el mejor estudiante");
         System.out.println("============================");
       
    }
}
