package modelo.Presentacion;

import modelo.Dominio.*;
import java.util.List;
import javax.swing.*;

public class InstitutoVentana implements InstitutoSalida {

    	private JFrame ventana;
    	private JTextArea areaTexto;

    	public InstitutoVentana(String titulo, int ancho, int alto) {
        	ventana = new JFrame(titulo);
        	ventana.setSize(ancho, alto);
        	ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        	areaTexto = new JTextArea();
        	areaTexto.setEditable(false);

        	JScrollPane scroll = new JScrollPane(areaTexto);
        	ventana.add(scroll);
        	ventana.setVisible(true);
    	}

    	@Override
    	public void showAsignatura(List<Asignatura> lista) {
        	areaTexto.append("=== ASIGNATURAS ===\n");
        	for (Asignatura a : lista) {
            		areaTexto.append(a.getNivel() + " | " + a.getCredito() + " | " + a.getHora_total() + " | " + a.getTipo_asignatura() + " | " + a.getArea_formacion() + "\n");
        	}
       	 	areaTexto.append("\n");
    	}

    @Override
    public void showAsistencia(List<Asistencia> lista) {
        areaTexto.append("=== ASISTENCIAS ===\n");
        for (Asistencia a : lista) {
            areaTexto.append(a.getFecha() + " | " + a.getHora_registro() + " | " + a.getCodigo_estudiante() + " | " + a.getCodigo_asignatura() + " | " + a.getEstado() + "\n");
        }
        areaTexto.append("\n");
    }

    @Override
    public void showAula(List<Aula> lista) {
        areaTexto.append("=== AULAS ===\n");
        for (Aula a : lista) {
            areaTexto.append(a.getNombre() + " | " + a.getBloque() + " | Piso: " + a.getPiso() + " | Cap: " + a.getCapacidad() + " | " + a.getEstado() + "\n");
        }
        areaTexto.append("\n");
    }

    @Override
    public void showCalificacion(List<Calificacion> lista) {
        areaTexto.append("=== CALIFICACIONES ===\n");
        for (Calificacion c : lista) {
            areaTexto.append(c.getEstudiante() + " | " + c.getCodigo_asignatura() + " | Final: " + c.getNotaFinal() + " | " + c.getEstado() + "\n");
        }
        areaTexto.append("\n");
    }

    @Override
    public void showCarrera(List<Carrera> lista) {
        areaTexto.append("=== CARRERAS ===\n");
        for (Carrera c : lista) {
            areaTexto.append(c.getEspecialidad() + " | " + c.getFacultad() + " | " + c.getTitulo_otorgado() + " | Créditos: " + c.getTotal_creditos() + " | " + c.getModalidad() + "\n");
        }
        areaTexto.append("\n");
    }

    @Override
    public void showDocente(List<Docente> lista) {
        areaTexto.append("=== DOCENTES ===\n");
        for (Docente d : lista) {
            areaTexto.append(d.getCedula() + " | " + d.getNombre() + " | " + d.getTituloProfesional() + " | " + d.getEspecialidad() + "\n");
        }
        areaTexto.append("\n");
    }

    @Override
    public void showEstudiante(List<Estudiante> lista) {
        areaTexto.append("=== ESTUDIANTES ===\n");
        for (Estudiante e : lista) {
            areaTexto.append(e.getCedula() + " | " + e.getNombre() + " | " + e.getCorreo() + " | " + e.getNivel() + " | " + e.getJornada() + "\n");
        }
        areaTexto.append("\n");
    }

    @Override
    public void showHorario(List<Horario> lista) {
        areaTexto.append("=== HORARIOS ===\n");
        for (Horario h : lista) {
            areaTexto.append(h.getDia() + " | " + h.getFranjaHoraria() + " | Aula: " + h.getCodigo_aula() + " | Asig: " + h.getCodigo_asignatura() + "\n");
        }
        areaTexto.append("\n");
    }

    @Override
    public void showMatricula(List<Matricula> lista) {
        areaTexto.append("=== MATRÍCULAS ===\n");
        for (Matricula m : lista) {
            areaTexto.append(m.getPeriodoAcademico() + " | Est: " + m.getEstudiante() + " | Carrera: " + m.getCodigo_carrera() + " | " + m.getEstado() + "\n");
        }
        areaTexto.append("\n");
    }

    @Override
    public void showPeriodoAcademico(List<PeriodoAcademico> lista) {
        areaTexto.append("=== PERÍODO ACADÉMICO ===\n");
        for (PeriodoAcademico p : lista) {
            areaTexto.append(p.getNombre() + " | " + p.getFechaInicio() + " al " + p.getFechaFin() + " | " + p.getEstado() + "\n");
        }
        areaTexto.append("\n");
    }
}
