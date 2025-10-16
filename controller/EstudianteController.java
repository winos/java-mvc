package controller;

import model.Estudiante;
import view.EstudianteView;

public class EstudianteController {
    private Estudiante modelo;
    private EstudianteView vista;

    public EstudianteController(Estudiante modelo, EstudianteView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void setNombreEstudiante(String nombre) {
        modelo.setNombre(nombre);
    }

    public String getNombreEstudiante() {
        return modelo.getNombre();
    }

    public void setNotaEstudiante(double nota) {
        modelo.setNota(nota);
    }

    public double getNotaEstudiante() {
        return modelo.getNota();
    }

    public void actualizarVista() {
        vista.mostrarEstudiante(modelo.getNombre(), modelo.getNota());
    }

    public void mostrarMejorEstudiante() {
        if (modelo.getNota() >= 4.0) {
            vista.mostrarMejorEstudiante(modelo.getNombre());
        }
    }
}
