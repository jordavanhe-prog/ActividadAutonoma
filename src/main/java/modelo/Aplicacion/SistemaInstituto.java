package modelo.Aplicacion;

import modelo.Dominio.Carrera;
import modelo.Dominio.Asignatura;
import modelo.Dominio.Estudiante;
import modelo.Dominio.Matricula;
import modelo.Dominio.Docente;
import modelo.Dominio.Aula;
import modelo.Dominio.Horario;
import modelo.Dominio.Calificacion;
import modelo.Dominio.Asistencia;
import modelo.Dominio.PeriodoAcademico;

import java.util.ArrayList;
import java.util.List;

public class SistemaInstituto {

    // Listas para almacenar las entidades del sistema
    private List<Carrera> Carreras = new ArrayList<>();
    private List<Asignatura> Asignaturas = new ArrayList<>();
    private List<Estudiante> Estudiantes = new ArrayList<>();
    private List<Matricula> Matriculas = new ArrayList<>();
    private List<Docente> Docentes = new ArrayList<>();
    private List<Aula> Aulas = new ArrayList<>();
    private List<Horario> Horarios = new ArrayList<>();
    private List<Calificacion> Calificaciones = new ArrayList<>();
    private List<Asistencia> Asistencias = new ArrayList<>();
    private List<PeriodoAcademico> PeriodosAcademicos = new ArrayList<>();

    // Getters de las listas

    public List<Carrera> getCarreras() {
        return Carreras;
    }

    public List<Asignatura> getAsignaturas() {
        return Asignaturas;
    }

    public List<Estudiante> getEstudiantes() {
        return Estudiantes;
    }

    public List<Matricula> getMatriculas() {
        return Matriculas;
    }

    public List<Docente> getDocentes() {
        return Docentes;
    }

    public List<Aula> getAulas() {
        return Aulas;
    }

    public List<Horario> getHorarios() {
        return Horarios;
    }

    public List<Calificacion> getCalificaciones() {
        return Calificaciones;
    }

    public List<Asistencia> getAsistencias() {
        return Asistencias;
    }

    public List<PeriodoAcademico> getPeriodosAcademicos() {
        return PeriodosAcademicos;
    }
}