package modelo.Presentacion;

import java.util.List;
import modelo.Dominio.*;
import modelo.Infraestructura.*;
import modelo.Aplicacion.*;

public class App {
	
	public static void main(String[] args) {
		if (args.length < 2) {
                System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)");
                return;
		}

            	String nombreArchivo = args[0];
            	String tipoArchivo = args[1];
            	String filtroEntidad = (args.length >= 3) ? args[2].toLowerCase() : nombreArchivo.toLowerCase();

            	InstitutoConsola consola = new InstitutoConsola();
            	InstitutoHTML html = new InstitutoHTML();

            	// Caso 1: Archivo TXT
            	if (tipoArchivo.equalsIgnoreCase("TXT")) {
                	if (filtroEntidad.contains("asignatura")) {
                    		RepositorioAsignaturaTXT repo = new RepositorioAsignaturaTXT(nombreArchivo);
                    		List<Asignatura> lista = repo.getAll();
                    		consola.showAsignatura(lista);
                    		html.showAsignatura(lista);

                	} else if (filtroEntidad.contains("asistencia")) {
                    		RepositorioAsistenciaTXT repo = new RepositorioAsistenciaTXT(nombreArchivo);
                   		List<Asistencia> lista = repo.getAll();
                    		consola.showAsistencia(lista);
                    		html.showAsistencia(lista);

                	} else if (filtroEntidad.contains("aula")) {
                   		RepositorioAulaTXT repo = new RepositorioAulaTXT(nombreArchivo);
                    		List<Aula> lista = repo.getAll();
                    		consola.showAula(lista);
                    		html.showAula(lista);

                	} else if (filtroEntidad.contains("calificacion")) {
                    		RepositorioCalificacionTXT repo = new RepositorioCalificacionTXT(nombreArchivo);
                    		List<Calificacion> lista = repo.getAll();
                    		consola.showCalificacion(lista);
                    		html.showCalificacion(lista);

                	} else if (filtroEntidad.contains("carrera")) {
                    		RepositorioCarreraTXT repo = new RepositorioCarreraTXT(nombreArchivo);
                    		List<Carrera> lista = repo.getAll();
                    		consola.showCarrera(lista);
                    		html.showCarrera(lista);

                	} else if (filtroEntidad.contains("docente")) {
                    		RepositorioDocenteTXT repo = new RepositorioDocenteTXT(nombreArchivo);
                    		List<Docente> lista = repo.getAll();
                    		consola.showDocente(lista);
                    		html.showDocente(lista);

                	} else if (filtroEntidad.contains("estudiante")) {
                    		RepositorioEstudianteTXT repo = new RepositorioEstudianteTXT(nombreArchivo);
                    		List<Estudiante> lista = repo.getAll();
                    		consola.showEstudiante(lista);
                    		html.showEstudiante(lista);

                	} else if (filtroEntidad.contains("horario")) {
                    		RepositorioHorarioTXT repo = new RepositorioHorarioTXT(nombreArchivo);
                    		List<Horario> lista = repo.getAll();
                    		consola.showHorario(lista);
                    		html.showHorario(lista);

                	} else if (filtroEntidad.contains("matricula")) {
                    		RepositorioMatriculaTXT repo = new RepositorioMatriculaTXT(nombreArchivo);
                    		List<Matricula> lista = repo.getAll();
                    		consola.showMatricula(lista);
                   		html.showMatricula(lista);

                	} else if (filtroEntidad.contains("periodo")) {
                    		RepositorioPeriodoAcademicoTXT repo = new RepositorioPeriodoAcademicoTXT(nombreArchivo);
                    		List<PeriodoAcademico> lista = repo.getAll();
                    		consola.showPeriodoAcademico(lista);
                    		html.showPeriodoAcademico(lista);

                	} else {
                    		System.out.println("Error: El nombre del archivo debe incluir el nombre de la entidad (ej. carreras.txt).");
                }
	}
           
	// CASO: 2 Archivos JSON

        else if (tipoArchivo.equalsIgnoreCase("JSON")) {
		if (filtroEntidad.contains("asignatura")) {
                	RepositorioAsignaturaJSON repo = new RepositorioAsignaturaJSON(nombreArchivo);
                	List<Asignatura> lista = repo.getAll();
                	consola.showAsignatura(lista);
                	html.showAsignatura(lista);

            	} else if (filtroEntidad.contains("asistencia")) {
                	RepositorioAsistenciaJSON repo = new RepositorioAsistenciaJSON(nombreArchivo);
                	List<Asistencia> lista = repo.getAll();
                	consola.showAsistencia(lista);
                	html.showAsistencia(lista);

            	} else if (filtroEntidad.contains("aula")) {
                	RepositorioAulaJSON repo = new RepositorioAulaJSON(nombreArchivo);
                	List<Aula> lista = repo.getAll();
                	consola.showAula(lista);
                	html.showAula(lista);

            	} else if (filtroEntidad.contains("calificacion")) {
               		RepositorioCalificacionJSON repo = new RepositorioCalificacionJSON(nombreArchivo);
                	List<Calificacion> lista = repo.getAll();
                	consola.showCalificacion(lista);
                	html.showCalificacion(lista);

            	} else if (filtroEntidad.contains("carrera")) {
                	RepositorioCarreraJSON repo = new RepositorioCarreraJSON(nombreArchivo);
                	List<Carrera> lista = repo.getAll();
                	consola.showCarrera(lista);
                	html.showCarrera(lista);

            	} else if (filtroEntidad.contains("docente")) {
                	RepositorioDocenteJSON repo = new RepositorioDocenteJSON(nombreArchivo);
                	List<Docente> lista = repo.getAll();
                	consola.showDocente(lista);
                	html.showDocente(lista);

            	} else if (filtroEntidad.contains("estudiante")) {
                	RepositorioEstudianteJSON repo = new RepositorioEstudianteJSON(nombreArchivo);
                	List<Estudiante> lista = repo.getAll();
                	consola.showEstudiante(lista);
                	html.showEstudiante(lista);

            	} else if (filtroEntidad.contains("horario")) {
               	 	RepositorioHorarioJSON repo = new RepositorioHorarioJSON(nombreArchivo);
               		List<Horario> lista = repo.getAll();
                	consola.showHorario(lista);
                	html.showHorario(lista);

            	} else if (filtroEntidad.contains("matricula")) {
                	RepositorioMatriculaJSON repo = new RepositorioMatriculaJSON(nombreArchivo);
                	List<Matricula> lista = repo.getAll();
                	consola.showMatricula(lista);
                	html.showMatricula(lista);

            	} else if (filtroEntidad.contains("periodo")) {
                	RepositorioPeriodoAcademicoJSON repo = new RepositorioPeriodoAcademicoJSON(nombreArchivo);
                	List<PeriodoAcademico> lista = repo.getAll();
                	consola.showPeriodoAcademico(lista);
                	html.showPeriodoAcademico(lista);

            	} else {
                	System.out.println("Error: Especifique la entidad a leer del JSON (ej. Entidades.json JSON carrera).");
            	}
        } else {
            System.out.println("Error: Tipo de archivo no soportado. Use TXT o JSON.");
        }
    }
}
