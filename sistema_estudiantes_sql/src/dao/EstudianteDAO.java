package dao;

import modelo.Estudiante;
import java.util.List;

public interface EstudianteDAO {
    void agregarEstudiante(Estudiante estudiante);
    List<Estudiante> listarEstudiantes();
}
