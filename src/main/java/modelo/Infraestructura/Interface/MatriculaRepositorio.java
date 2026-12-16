package modelo.Infraestructura.Interface;

import java.util.List;
impor modelo.Dominio.Matricula;

public interface MatriculaRepositorio{
	public List<Matricula> getAll();
}