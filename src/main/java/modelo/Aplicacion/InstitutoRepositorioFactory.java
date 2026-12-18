package modelo.Aplicacion;

import modelo.Infraestructura.RepositorioAsignaturaTXT;
import modelo.Infraestructura.RepositorioAsignaturaJSON;
import modelo.Infraestructura.RepositorioAsistenciaTXT;
import modelo.Infraestructura.RepositorioAsistenciaJSON;
import modelo.Infraestructura.RepositorioAulaTXT;
import modelo.Infraestructura.RepositorioAulaJSON;
import modelo.Infraestructura.RepositorioCalificacionTXT;
import modelo.Infraestructura.RepositorioCalificacionJSON;
import modelo.Infraestructura.RepositorioCarreraTXT;
import modelo.Infraestructura.RepositorioCarreraJSON;
import modelo.Infraestructura.RepositorioDocenteTXT;
import modelo.Infraestructura.RepositorioDocenteJSON;
import modelo.Infraestructura.RepositorioEstudianteTXT;
import modelo.Infraestructura.RepositorioEstudianteJSON;
import modelo.Infraestructura.RepositorioHorarioTXT;
import modelo.Infraestructura.RepositorioHorarioJSON;
import modelo.Infraestructura.RepositorioMatriculaTXT;
import modelo.Infraestructura.RepositorioMatriculaJSON;
import modelo.Infraestructura.RepositorioPeriodoAcademicoTXT;
import modelo.Infraestructura.RepositorioPeriodoAcademicoJSON;
import modelo.Infraestructura.Interface.*;

public class InstitutoRepositorioFactory{

	public static AsignaturaRepositorio getAsignatura(String tipo, String nombreArchivo) {
        	switch (tipo.toUpperCase()) {
            		case "TXT" -> { return new RepositorioAsignaturaTXT(nombreArchivo); }
            		case "JSON" -> { return new RepositorioAsignaturaJSON(nombreArchivo); }
            		default -> { throw new RuntimeException("Error al crear repositorio"); }
        	}
    	}

    	public static AsistenciaRepositorio getAsistencia(String tipo, String nombreArchivo) {
        	switch (tipo.toUpperCase()) {
            		case "TXT" -> { return new RepositorioAsistenciaTXT(nombreArchivo); }
            		case "JSON" -> { return new RepositorioAsistenciaJSON(nombreArchivo); }
            		default -> { throw new RuntimeException("Error al crear repositorio"); }
        	}
    	}

    	public static AulaRepositorio getAula(String tipo, String nombreArchivo) {
        	switch (tipo.toUpperCase()) {
            		case "TXT" -> { return new RepositorioAulaTXT(nombreArchivo); }
            		case "JSON" -> { return new RepositorioAulaJSON(nombreArchivo); }
            		default -> { throw new RuntimeException("Error al crear repositorio"); }
        	}
    	}

    	public static CalificacionRepositorio getCalificacion(String tipo, String nombreArchivo) {
        	switch (tipo.toUpperCase()) {
            		case "TXT" -> { return new RepositorioCalificacionTXT(nombreArchivo); }
            		case "JSON" -> { return new RepositorioCalificacionJSON(nombreArchivo); }
            		default -> { throw new RuntimeException("Error al crear repositorio"); }
        	}
    	}

    	public static CarreraRepositorio getCarrera(String tipo, String nombreArchivo) {
        	switch (tipo.toUpperCase()) {
            		case "TXT" -> { return new RepositorioCarreraTXT(nombreArchivo); }
            		case "JSON" -> { return new RepositorioCarreraJSON(nombreArchivo); }
            		default -> { throw new RuntimeException("Error al crear repositorio"); }
       	 	}
    	}

    	public static DocenteRepositorio getDocente(String tipo, String nombreArchivo) {
        	switch (tipo.toUpperCase()) {
            		case "TXT" -> { return new RepositorioDocenteTXT(nombreArchivo); }
            		case "JSON" -> { return new RepositorioDocenteJSON(nombreArchivo); }
            		default -> { throw new RuntimeException("Error al crear repositorio"); }
        	}
    	}

    	public static EstudianteRepositorio getEstudiante(String tipo, String nombreArchivo) {
        	switch (tipo.toUpperCase()) {
            		case "TXT" -> { return new RepositorioEstudianteTXT(nombreArchivo); }
            		case "JSON" -> { return new RepositorioEstudianteJSON(nombreArchivo); }
            		default -> { throw new RuntimeException("Error al crear repositorio"); }
        	}
    	}

    	public static HorarioRepositorio getHorario(String tipo, String nombreArchivo) {
        	switch (tipo.toUpperCase()) {
            		case "TXT" -> { return new RepositorioHorarioTXT(nombreArchivo); }
            		case "JSON" -> { return new RepositorioHorarioJSON(nombreArchivo); }
            		default -> { throw new RuntimeException("Error al crear repositorio"); }
        	}
    	}

    	public static MatriculaRepositorio getMatricula(String tipo, String nombreArchivo) {
        	switch (tipo.toUpperCase()) {
            		case "TXT" -> { return new RepositorioMatriculaTXT(nombreArchivo); }
            		case "JSON" -> { return new RepositorioMatriculaJSON(nombreArchivo); }
            		default -> { throw new RuntimeException("Error al crear repositorio"); }
        	}
    	}

    	public static PeriodoAcademicoRepositorio getPeriodoAcademico(String tipo, String nombreArchivo) {
        	switch (tipo.toUpperCase()) {
            		case "TXT" -> { return new RepositorioPeriodoAcademicoTXT(nombreArchivo); }
            		case "JSON" -> { return new RepositorioPeriodoAcademicoJSON(nombreArchivo); }
            		default -> { throw new RuntimeException("Error al crear repositorio"); }
        }
    }
}