package modelo.Infraestructura.Interface;

import java.util.List;
import modelo.Dominio.Matricula;

public interface MatriculaRepositorio {
    public List<Matricula> getAll();
}
