package modelo.Infraestructura.Interface;

import java.util.List;
import modelo.Dominio.Estudiante;

public interface EstudianteRepositorio {
    public List<Estudiante> getAll();
}
