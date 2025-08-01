import dao.EstudianteDAO;
import dao.EstudianteDAOImpl;
import modelo.Estudiante;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EstudianteDAO dao = new EstudianteDAOImpl();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("""
                === Menú ===
                1. Agregar estudiante
                2. Listar estudiantes
                0. Salir
                """);
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Edad: ");
                    int edad = scanner.nextInt();
                    dao.agregarEstudiante(new Estudiante(nombre, edad));
                }
                case 2 -> {
                    List<Estudiante> lista = dao.listarEstudiantes();
                    lista.forEach(System.out::println);
                }
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }
}
