package modelo.Infraestructura;

import modelo.Dominio.PeriodoAcademico;
import modelo.Infraestructura.Interface.PeriodoAcademicoRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioPeriodoAcademicoTXT implements PeriodoAcademicoRepositorio {

    private String nombreArchivo;

    public RepositorioPeriodoAcademicoTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<PeriodoAcademico> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<PeriodoAcademico> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";", -1);

                String codigo = campos[0];
                String nombre = campos[1];
                String fechaInicio = campos[2];
                String fechaFin = campos[3];
                int duracion_semanas = Integer.parseInt(campos[4]);
                String modalidad = campos[5];
                String estado = campos[6];
                String anio_lectivo = campos[7];

                PeriodoAcademico periodoacademico = new PeriodoAcademico(
                    codigo,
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
