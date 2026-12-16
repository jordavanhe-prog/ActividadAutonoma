package modelo.Infraestructura;

import modelo.Dominio.PeriodoAcademico;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioPeriodoAcademicoTXT {

    private String nombreArchivo;

    public RepositorioPeriodoAcademicoTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<PeriodoAcademico> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<PeriodoAcademico> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";");

                String nombre = campos[0];
                String fechaInicio = campos[1];
                String fechaFin = campos[2];
                int duracion_semanas = Integer.parseInt(campos[3]);
                String modalidad = campos[4];
                String estado = campos[5];
                String anio_lectivo = campos[6];

                PeriodoAcademico periodoacademico = new PeriodoAcademico(
                    nombre,
                    fechaInicio,
                    fechaFin,
                    duracion_semanas,
                    modalidad,
                    estado,
                    anio_lectivo
                );

                lista.add(periodoacademico);
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}