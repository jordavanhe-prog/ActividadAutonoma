package modelo.Presentacion;

import java.util.List;
import modelo.Dominio.Asignatura;
import modelo.Dominio.Asistencia;
import modelo.Dominio.Aula;
import modelo.Dominio.Calificacion;
import modelo.Dominio.Carrera;
import modelo.Dominio.Docente;
import modelo.Dominio.Estudiante;
import modelo.Dominio.Horario;
import modelo.Dominio.Matricula;
import modelo.Dominio.PeriodoAcademico;


public interface InstitutoSalida {
    	public void showAsignatura(List<Asignatura> lista);
    	public void showAsistencia(List<Asistencia> lista);
    	public void showAula(List<Aula> lista);
    	public void showCalificacion(List<Calificacion> lista);
    	public void showCarrera(List<Carrera> lista);
    	public void showDocente(List<Docente> lista);
    	public void showEstudiante(List<Estudiante> lista);
    	public void showHorario(List<Horario> lista);
    	public void showMatricula(List<Matricula> lista); 
    	public void showPeriodoAcademico(List<PeriodoAcademico> lista);  
}
	