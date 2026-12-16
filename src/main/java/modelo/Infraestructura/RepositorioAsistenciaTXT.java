package modelo.Infraestructura;

import modelo.Dominio.Asistencia;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioAsistenciaTXT {

    private String nombreArchivo;

    public RepositorioAsistenciaTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Asistencia> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Asistencia> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";", -1);

                String fecha = campos[0];
                double hora_registro = Double.parseDouble(campos[1]);
                String codigo_estudiante = campos[2];
                String codigo_asignatura = campos[3];
                String codigo_docente = campos[4];
                String estado = campos[5];
                String observación = campos[6];

                Asistencia asistencia = new Asistencia(
                    fecha,
                    hora_registro,
                    codigo_estudiante,
                    codigo_asignatura,
                    codigo_docente,
                    estado,
                    observación
                );

                lista.add(asistencia);
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}