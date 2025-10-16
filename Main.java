import model.Estudiante;
import view.EstudianteView;
import controller.EstudianteController;

public class Main {
    public static void main(String[] args) {
        
        Estudiante modelo = new Estudiante("Mariana", 4.5);

        EstudianteView vista = new EstudianteView();

        EstudianteController controlador = new EstudianteController(modelo, vista);

        // mostrart mejor estudiante 
        controlador.mostrarMejorEstudiante();
        
        // Mostrar datos iniciales
        controlador.actualizarVista();

        // Modificar los datos
        controlador.setNombreEstudiante("Dawin");
        controlador.setNotaEstudiante(3.8);

        // Mostrar datos actualizados
        controlador.actualizarVista();
    }
}
