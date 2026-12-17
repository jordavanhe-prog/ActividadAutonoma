package modelo.Presentacion;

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

import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class InstitutoHTML implements InstitutoSalida{

	@Override
	public void showAsignatura(List<Asignatura> lista) {
		String tabla = "<table border='1'>";
		tabla += "<tr><th>Nivel</th><th>Crédito</th><th>Hora Total</th><th>Tipo Asignatura</th><th>Área Formación</th></tr>";

		for(Asignatura asignatura: lista){
			String fila 		= "<tr>";
			String nivel 		= asignatura.getNivel();
			String credito 		= asignatura.getCredito();
			double hora_total 	= asignatura.getHora_total();
			String tipo_asignatura 	= asignatura.getTipo_asignatura();
			String area_formacion 	= asignatura.getArea_formacion();
			fila += "<td>" + nivel + "</td>";
			fila += "<td>" + credito + "</td>";
			fila += "<td>" + hora_total + "</td>";
			fila += "<td>" + tipo_asignatura + "</td>";
			fila += "<td>" + area_formacion + "</td>";
			fila += "</tr>";
			tabla += fila;
			
		}
		tabla += "</table>";
		try {
			String plantilla = Files.readString(Path.of("PlantillaHTML.TXT"));
			plantilla = plantilla.replace("</ListaAsignatura>", tabla);
			Files.writeString(Path.of("salidaHTML"), plantilla);
		} catch(Exception e) {
			String mensaje = "Error al generar archivos de salida HTML";
			throw new RuntimeException(mensaje, e);
		}
		
	}

	@Override
	public void showAsistencia(List<Asistencia> lista) {
		String tabla = "<table border='2'>";
		for(Asistencia asistencia: lista) {
			String fila = "<tr>";
			String fecha = asistencia.getFecha();
			String hora_registro = asistencia.getHora_registro();
			String codigo_estudiante = asistencia.getCodigo_estudiante();
			String codigo_asignatura = asistencia.getCodigo_asignatura();
			String codigo_docente = asistencia.getCodigo_docente();
			String estado = asistencia.getEstado();
			String observacion = asistencia.getObservacion();
			fila += "<td>" + fecha + "</td>";
			fila += "<td>" + hora_registro + "</td>";
			fila += "<td>" + codigo_estudiante + "</td>";
			fila += "<td>" + codigo_asignatura + "</td>";
			fila += "<td>" + codigo_docente + "</td>";
			fila += "<td>" + estado + "</td>";
			fila += "<td>" + observacion + "</td>";
			fila += "</tr>";
			tabla += fila;
		}
		tabla += "</table>";
		try {
			String plantilla = Files.readString(Path.of("PlantillaHTML.txt"));
			plantilla = plantilla.replace("</ListaAsistencia>", tabla);
			Files.writeString(Path.of("salidaHTML.html"), plantilla);
		} catch(Exception e) {
			String mensaje = "Error al generar archivos de salida HTML";
			throw new RuntimeException(mensaje, e);
		}
	}

	@Override
	public void showAula(List<Aula> lista) {
		String tabla = "<table bourder='3'>";
		for(Aula aula: lista) {
			String fila = "<tr>";
			String nombre = aula.getNombre();
			String bloque = aula.getBloque();
			int piso = aula.getPiso();
			int capacidad = aula.getCapacidad();
			String tipo = aula.getTipo();
			String equipamiento = aula.getEquipamiento();
			String estado = aula.getEstado();
			fila += "<td>" + nombre + "</td>";
			fila += "<td>" + bloque + "</td>";
			fila += "<td>" + piso   + "</td>";
			fila += "<td>" + capacidad + "</td>";
			fila += "<td>" + tipo + "</td>";
			fila += "<td>" + equipamiento + "</td>";
			fila += "<td>" + estado + "</td>";
			fila += "</tr>";
			tabla += fila;
		}
		tabla += "</table>";
		try {
			String plantilla = Files.readString(Path.of("PlantillaHTML.txt"));
			plantilla = plantilla.replace("</ListaAula>", tabla);
			Files.writeString(Path.of("salidaHTML.html"), plantilla);
		} catch(Exception e) {
			String mensaje = "Error al generar archivos de salida HTML";
			throw new RuntimeException(mensaje, e);
		}
	}

	@Override
	public void showCalificacion(List<Calificacion> lista) {
		String tabla = "<table bourder='3'>";
		for(Calificacion calificacion: lista) {
			String fila = "<tr>";
			String estudiante 	= calificacion.getEstudiante();
			String codigo_asignatura= calificacion.getCodigo_asignatura();
			double nota_parcial1 	= calificacion.getNota_parcial1();
			double nota_parcial2 	= calificacion.getNota_parcial2();
			double nota_examen 	= calificacion.getNota_examen();
			double notaFinal 	= calificacion.getNotaFinal();
			String estado 		= calificacion.getEstado();
			fila += "<td>"		+ estudiante 		+ "</td>";
			fila += "<td>" 		+ codigo_asignatura	+ "</td>";
			fila += "<td>" 		+ nota_parcial1   	+ "</td>";
			fila += "<td>" 		+ nota_parcial2 	+ "</td>";
			fila += "<td>" 		+ nota_examen 		+ "</td>";
			fila += "<td>" 		+ notaFinal 		+ "</td>";
			fila += "<td>" 		+ estado 		+ "</td>";
			fila += "</tr>";
			tabla += fila;
		}
		tabla += "</table>";
		try {
			String plantilla = Files.readString(Path.of("PlantillaHTML.txt"));
			plantilla = plantilla.replace("</ListaAula>", tabla);
			Files.writeString(Path.of("salidaHTML.html"), plantilla);
		} catch(Exception e) {
			String mensaje = "Error al generar archivos de salida HTML";
			throw new RuntimeException(mensaje, e);
		}
	}

	@Override
	public void showPeriodoAcademico(List<PeriodoAcademico> lista) {
		String tabla = "<table bourder='3'>";
		for(PeriodoAcademico periodoacademico: lista) {
			String fila = "<tr>";
			String nombre 		= periodoacademico.getNombre();
			String fechaInicio	= periodoacademico.getFechaInicio();
			String fechaFin 	= periodoacademico.getFechaFin();
			int duracion_semanas 	= periodoacademico.getDuracion_semanas();
			String modalidad	= periodoacademico.getModalidad();
			String estado 		= periodoacademico.getEstado();
			String anio_lectivo 	= periodoacademico.getAnio_lectivo();
			fila += "<td>" 		+ nombre		+ "</td>";
			fila += "<td>" 		+ fechaInicio   	+ "</td>";
			fila += "<td>" 		+ fechaFin	 	+ "</td>";
			fila += "<td>" 		+ duracion_semanas 	+ "</td>";
			fila += "<td>" 		+ modalidad 		+ "</td>";
			fila += "<td>" 		+ estado 		+ "</td>";
			fila += "<td>"		+ anio_lectivo		+ "</td>";
			fila += "</tr>";
			tabla += fila;
		}
		tabla += "</table>";
		try {
			String plantilla = Files.readString(Path.of("PlantillaHTML.txt"));
			plantilla = plantilla.replace("</ListaAula>", tabla);
			Files.writeString(Path.of("salidaHTML.html"), plantilla);
		} catch(Exception e) {
			String mensaje = "Error al generar archivos de salida HTML";
			throw new RuntimeException(mensaje, e);
		}
	}

	@Override
	public void showMatricula(List<Matricula> lista) {
		String tabla = "<table bourder='3'>";
		for(Matricula matricula: lista) {
			String fila = "<tr>";
			String periodoAcademcio	= matricula.getPeriodoAcademico();
			String estudiante	= matricula.getEstudiante();
			String codigo_carrera 	= matricula.getCodigo_carrera();
			String nivel	 	= matricula.getNivel();
			String fecha_matricula	= matricula.getFecha_matricula();
			String tipo_matricula	= matricula.getTipo_matricula();
			String estado	 	= matricula.getEstado();
			fila += "<td>" 		+ periodoAcademcio	+ "</td>";
			fila += "<td>" 		+ estudiante	   	+ "</td>";
			fila += "<td>" 		+ codigo_carrera 	+ "</td>";
			fila += "<td>" 		+ nivel			+ "</td>";
			fila += "<td>" 		+ fecha_matricula	+ "</td>";
			fila += "<td>" 		+ tipo_matricula	+ "</td>";
			fila += "<td>"		+ estado		+ "</td>";
			fila += "</tr>";
			tabla += fila;
		}
		tabla += "</table>";
		try {
			String plantilla = Files.readString(Path.of("PlantillaHTML.txt"));
			plantilla = plantilla.replace("</ListaAula>", tabla);
			Files.writeString(Path.of("salidaHTML.html"), plantilla);
		} catch(Exception e) {
			String mensaje = "Error al generar archivos de salida HTML";
			throw new RuntimeException(mensaje, e);
		}
	}

	@Override
	public void showHorario(List<Horario> lista) {
		String tabla = "<table bourder='3'>";
		for(Horario horario: lista) {
			String fila = "<tr>";
			String dia		= horario.getDia();
			String franjaHoraria	= horario.getFranjaHoraria();
			String jornada	 	= horario.getJornada();
			String codigo_aula	= horario.getCodigo_aula();
			String codigo_asignatura= horario.getCodigo_asignatura();
			String codigo_docente	= horario.getCodigo_docente();
			String periodoAcademico= horario.getPeriodoAcademico();
			fila += "<td>" 		+ dia			+ "</td>";
			fila += "<td>" 		+ franjaHoraria	   	+ "</td>";
			fila += "<td>" 		+ jornada	 	+ "</td>";
			fila += "<td>" 		+ codigo_aula		+ "</td>";
			fila += "<td>" 		+ codigo_asignatura	+ "</td>";
			fila += "<td>" 		+ codigo_docente	+ "</td>";
			fila += "<td>"		+ periodoAcademico	+ "</td>";
			fila += "</tr>";
			tabla += fila;
		}
		tabla += "</table>";
		try {
			String plantilla = Files.readString(Path.of("PlantillaHTML.txt"));
			plantilla = plantilla.replace("</ListaAula>", tabla);
			Files.writeString(Path.of("salidaHTML.html"), plantilla);
		} catch(Exception e) {
			String mensaje = "Error al generar archivos de salida HTML";
			throw new RuntimeException(mensaje, e);
		}
	}

	@Override
	public void showEstudiante(List<Estudiante> lista) {
		String tabla = "<table bourder='3'>";
		for(Estudiante estudiante: lista) {
			String fila = "<tr>";
			String cedula		= estudiante.getCedula();
			String nombre		= estudiante.getNombre();
			String correo	 	= estudiante.getCorreo();
			String telefono		= estudiante.getTelefono();
			String nivel		= estudiante.getNivel();
			String jornada		= estudiante.getJornada();
			String codigo_carrera	= estudiante.getCodigo_carrera();
			fila += "<td>" 		+ cedula		+ "</td>";
			fila += "<td>" 		+ nombre	   	+ "</td>";
			fila += "<td>" 		+ correo	 	+ "</td>";
			fila += "<td>" 		+ telefono		+ "</td>";
			fila += "<td>" 		+ nivel			+ "</td>";
			fila += "<td>" 		+ jornada		+ "</td>";
			fila += "<td>"		+ codigo_carrera	+ "</td>";
			fila += "</tr>";
			tabla += fila;
		}
		tabla += "</table>";
		try {
			String plantilla = Files.readString(Path.of("PlantillaHTML.txt"));
			plantilla = plantilla.replace("</ListaAula>", tabla);
			Files.writeString(Path.of("salidaHTML.html"), plantilla);
		} catch(Exception e) {
			String mensaje = "Error al generar archivos de salida HTML";
			throw new RuntimeException(mensaje, e);
		}
	}

	@Override
	public void showDocente(List<Docente> lista) {
		String tabla = "<table bourder='3'>";
		for(Docente docente: lista) {
			String fila = "<tr>";
			String cedula			= docente.getCedula();
			String nombre			= docente.getNombre();
			String correo	 		= docente.getCorreo();
			String tituloProfesional	= docente.getTituloProfesional();
			String especialidad		= docente.getEspecialidad();
			String tipoContrato		= docente.getTipoContrato();
			String facultad			= docente.getFacultad();
			fila += "<td>" 			+ cedula		+ "</td>";
			fila += "<td>" 			+ nombre	   	+ "</td>";
			fila += "<td>" 			+ correo	 	+ "</td>";
			fila += "<td>" 			+ tituloProfesional	+ "</td>";
			fila += "<td>" 			+ especialidad		+ "</td>";
			fila += "<td>" 			+ tipoContrato		+ "</td>";
			fila += "<td>"			+ facultad		+ "</td>";
			fila += "</tr>";
			tabla += fila;
		}
		tabla += "</table>";
		try {
			String plantilla = Files.readString(Path.of("PlantillaHTML.txt"));
			plantilla = plantilla.replace("</ListaAula>", tabla);
			Files.writeString(Path.of("salidaHTML.html"), plantilla);
		} catch(Exception e) {
			String mensaje = "Error al generar archivos de salida HTML";
			throw new RuntimeException(mensaje, e);
		}
	}

	
	@Override
	public void showCarrera(List<Carrera> lista) {
		String tabla = "<table bourder='3'>";
		for(Carrera carrera: lista) {
			String fila = "<tr>";
			String especialidad		= carrera.getEspecialidad();
			String facultad			= carrera.getFacultad();
			String descripcion	 	= carrera.getDescripcion();
			String titulo_otorgado		= carrera.getTitulo_otorgado();
			String total_creditos		= carrera.getTotal_creditos();
			String modalidad		= carrera.getModalidad();
			fila += "<td>" 			+ especialidad		+ "</td>";
			fila += "<td>" 			+ facultad	   	+ "</td>";
			fila += "<td>" 			+ descripcion	 	+ "</td>";
			fila += "<td>" 			+ titulo_otorgado	+ "</td>";
			fila += "<td>" 			+ total_creditos	+ "</td>";
			fila += "<td>" 			+ modalidad		+ "</td>";
			fila += "</tr>";
			tabla += fila;
		}
		tabla += "</table>";
		try {
			String plantilla = Files.readString(Path.of("PlantillaHTML.txt"));
			plantilla = plantilla.replace("</ListaAula>", tabla);
			Files.writeString(Path.of("salidaHTML.html"), plantilla);
		} catch(Exception e) {
			String mensaje = "Error al generar archivos de salida HTML";
			throw new RuntimeException(mensaje, e);
		}
	}

		

}