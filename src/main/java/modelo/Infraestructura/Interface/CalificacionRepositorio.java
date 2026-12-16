package modelo.Dominio.Infraestrutura.Interface;

import java.util.List;
import modelo.Dominio.Calificacion;

public interface CalificacionRepositorio{
	public List<Calificacion> GetAll();
}