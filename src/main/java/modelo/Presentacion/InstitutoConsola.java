package modelo.Presentacion;

import java.util.List;
import java.util.Scanner;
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

public class InstitutoConsola implements InstitutoSalida {
    // Atributos
    private Scanner sc;

    // Constructor
    public InstitutoConsola() {
        this.sc = new Scanner(System.in);
    }

    // Métodos
    @Override
    public void showAsignatura(List<Asignatura> lista) {
        int contador = 0;
        for (Asignatura asignatura : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                asignatura.getNivel() + ": " +
                asignatura.getCredito() + " " +
                asignatura.getHora_total() + " " +
                asignatura.getTipo_asignatura() + " " +
                asignatura.getArea_formacion());
        }
    }

    public void showAsistencia(List<Asistencia> lista) {
        int contador = 0;
        for (Asistencia asistencia : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                asistencia.getFecha() + ": " +
                asistencia.getHora_registro() + ": " +
                asistencia.getCodigo_estudiante() + ": " +
                asistencia.getCodigo_asignatura() + ": " +
                asistencia.getCodigo_docente() + ": " +
                asistencia.getEstado() + ": " +
                asistencia.getObservacion());
        }
    }

    public void showAula(List<Aula> lista) {
        int contador = 0;
        for (Aula aula : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                aula.getNombre() + ": " +
                aula.getBloque() + ": " +
                aula.getPiso() + ": " +
                aula.getCapacidad() + ": " +
                aula.getTipo() + ": " +
                aula.getEquipamiento() + ": " +
                aula.getEstado());
        }
    }

    public void showCalificacion(List<Calificacion> lista) {
        int contador = 0;
        for (Calificacion calificacion : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                calificacion.getEstudiante() + ": " +
                calificacion.getCodigo_asignatura() + ": " +
                calificacion.getNota_parcial1() + ": " +
                calificacion.getNota_parcial2() + ": " +
                calificacion.getNota_examen() + ": " +
                calificacion.getNotaFinal() + ": " +
                calificacion.getEstado());
        }
    }

    public void showCarrera(List<Carrera> lista) {
        int contador = 0;
        for (Carrera carrera : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                carrera.getEspecialidad() + ": " +
                carrera.getFacultad() + ": " +
                carrera.getDescripcion() + ": " +
                carrera.getTitulo_otorgado() + ": " +
                carrera.getTotal_creditos() + ": " +
                carrera.getModalidad());
        }
    }

    public void showDocente(List<Docente> lista) {
        int contador = 0;
        for (Docente docente : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                docente.getCedula() + ": " +
                docente.getNombre() + ": " +
                docente.getCorreo() + ": " +
                docente.getTituloProfesional() + ": " +
                docente.getEspecialidad() + ": " +
                docente.getFacultad());
        }
    }

    public void showEstudiante(List<Estudiante> lista) {
        int contador = 0;
        for (Estudiante estudiante : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                estudiante.getCedula() + ": " +
                estudiante.getNombre() + ": " +
                estudiante.getCorreo() + ": " +
                estudiante.getTelefono() + ": " +
                estudiante.getNivel() + ": " +
                estudiante.getJornada() + ": " +
                estudiante.getCodigo_carrera());
        }
    }

    public void showHorario(List<Horario> lista) {
        int contador = 0;
        for (Horario horario : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                horario.getDia() + ": " +
                horario.getFranjaHoraria() + ": " +
                horario.getJornada() + ": " +
                horario.getCodigo_aula() + ": " +
                horario.getCodigo_asignatura() + ": " +
                horario.getCodigo_docente() + ": " +
                horario.getPeriodoAcademico());
        }
    }

    public void showMatricula(List<Matricula> lista) {
        int contador = 0;
        for (Matricula matricula : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                matricula.getPeriodoAcademico() + ": " +
                matricula.getEstudiante() + ": " +
                matricula.getCodigo_carrera() + ": " +
                matricula.getNivel() + ": " +
                matricula.getFecha_matricula() + ": " +
                matricula.getTipo_matricula() + ": " +
                matricula.getEstado());
        }
    }

    public void showPeriodoAcademico(List<PeriodoAcademico> lista) {
        int contador = 0;
        for (PeriodoAcademico periodoacademico : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                periodoacademico.getNombre() + ": " +
                periodoacademico.getFechaInicio() + ": " +
                periodoacademico.getFechaFin() + ": " +
                periodoacademico.getDuracion_semanas() + ": " +
                periodoacademico.getModalidad() + ": " +
                periodoacademico.getEstado() + ": " +
                periodoacademico.getAnio_lectivo());
        }
    }
}
