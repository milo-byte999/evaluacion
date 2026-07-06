import controllers.Estudiante1Controller;
import controllers.EstudianteController;
import controllers.ProductoController;
import java.util.ArrayList;
import java.util.List;
import models.Estudiante;
import models.Estudiante1;
import models.Producto;

public class App {
    public static void main(String[] args) throws Exception {
        runProductoController();
        runEstudianteController();
        runEstudiante1Controller();
    }

    private static void runProductoController() {
        ProductoController controller = new ProductoController();
        List<Producto> productos = new ArrayList<>();

        productos.add(new Producto("Manzana", "Fruta", 0.5));
        productos.add(new Producto("Leche", "Lácteo", 1.2));
        productos.add(new Producto("Pera", "Fruta", 0.6));
        productos.add(new Producto("Queso", "Lácteo", 3.5));
        productos.add(new Producto("Banana", "Fruta", 0.4));

        controller.filtrarYOrdenar(productos, 0.5);
        controller.agruparPorCategoria(productos);
    }

    private static void runEstudianteController() {
        EstudianteController controller = new EstudianteController();
        List<Estudiante> estudiantees = new ArrayList<>();
        estudiantees.add(new Estudiante("Juan", 8.5));
        estudiantees.add(new Estudiante("María", 9.2));
        estudiantees.add(new Estudiante("Pedro", 6.8));
        estudiantees.add(new Estudiante("Ana", 7.5));
        estudiantees.add(new Estudiante("Juan", 9.6));

        controller.filtrarYOrdenar(estudiantees, 7.0);
        controller.agruparPorNotas(estudiantees);
        
    }

        private static void runEstudiante1Controller() {
        Estudiante1Controller controller = new Estudiante1Controller();
        List<Estudiante1> estudiantes1 = new ArrayList<>();
        estudiantes1.add(new Estudiante1("Juan", 8.5));
        estudiantes1.add(new Estudiante1("María", 9.2));
        estudiantes1.add(new Estudiante1("Pedro", 6.8));
        estudiantes1.add(new Estudiante1("Ana", 7.5));

        controller.ordenarPorNota(estudiantes1);
        controller.agruparAprobados(estudiantes1);


        
    }
}
