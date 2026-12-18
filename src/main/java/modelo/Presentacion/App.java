
package modelo.Presentacion;

import java.util.List;
import modelo.Dominio.*;
import modelo.Infraestructura.Interface.*;
import modelo.Aplicacion.*;

public class App {

    public static void main(String[] args) {

        Configuracion config = ConfiguracionFactory.get();

        // 1. Asignatura
        AsignaturaRepositorio repoAsignatura =
            InstitutoRepositorioFactory.getAsignatura(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
        List<Asignatura> listaAsignatura = repoAsignatura.getAll();

        // 2. Asistencia
        AsistenciaRepositorio repoAsistencia =
            InstitutoRepositorioFactory.getAsistencia(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
        List<Asistencia> listaAsistencia = repoAsistencia.getAll();

        // 3. Aula
        AulaRepositorio repoAula =
            InstitutoRepositorioFactory.getAula(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
        List<Aula> listaAula = repoAula.getAll();

        // 4. Calificación
        CalificacionRepositorio repoCalificacion =
            InstitutoRepositorioFactory.getCalificacion(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
        List<Calificacion> listaCalificacion = repoCalificacion.getAll();

        // 5. Carrera
        CarreraRepositorio repoCarrera =
            InstitutoRepositorioFactory.getCarrera(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
        List<Carrera> listaCarrera = repoCarrera.getAll();

        // 6. Docente
        DocenteRepositorio repoDocente =
            InstitutoRepositorioFactory.getDocente(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
        List<Docente> listaDocente = repoDocente.getAll();

        // 7. Estudiante
        EstudianteRepositorio repoEstudiante =
            InstitutoRepositorioFactory.getEstudiante(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
        List<Estudiante> listaEstudiante = repoEstudiante.getAll();

        // 8. Horario
        HorarioRepositorio repoHorario =
            InstitutoRepositorioFactory.getHorario(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
        List<Horario> listaHorario = repoHorario.getAll();

        // 9. Matrícula
        MatriculaRepositorio repoMatricula =
            InstitutoRepositorioFactory.getMatricula(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
        List<Matricula> listaMatricula = repoMatricula.getAll();

        // 10. Periodo Académico
        PeriodoAcademicoRepositorio repoPeriodoAcademico =
            InstitutoRepositorioFactory.getPeriodoAcademico(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
        List<PeriodoAcademico> listaPeriodoAcademico =
            repoPeriodoAcademico.getAll();
	
	System.out.println(
		"Tipo de salida configurado: ["
		+ config.getTipoSalida() + "}"
	);
        // Selección del tipo de salida
        InstitutoSalida salida = InstitutoSalidaFactory.get(
            config.getTipoSalida()
        );

        // Mostrar información
        salida.showAsignatura(listaAsignatura);
        salida.showAsistencia(listaAsistencia);
        salida.showAula(listaAula);
        salida.showCalificacion(listaCalificacion);
        salida.showCarrera(listaCarrera);
        salida.showDocente(listaDocente);
        salida.showEstudiante(listaEstudiante);
        salida.showHorario(listaHorario);
        salida.showMatricula(listaMatricula);
        salida.showPeriodoAcademico(listaPeriodoAcademico);
    }
}
