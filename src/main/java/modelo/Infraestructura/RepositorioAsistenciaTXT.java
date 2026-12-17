package modelo.Infraestructura;

import modelo.Dominio.Asistencia;
import modelo.Infraestructura.Interface.AsistenciaRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioAsistenciaTXT implements AsistenciaRepositorio {

    private String nombreArchivo;

    public RepositorioAsistenciaTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Asistencia> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Asistencia> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";", -1);

                String codigo = campos[0];
                String fecha = campos[1];
                String hora_registro = campos[2];
                String codigo_estudiante = campos[3];
                String codigo_asignatura = campos[4];
                String codigo_docente = campos[5];
                String estado = campos[6];
                String observacion = campos[7];

                Asistencia asistencia = new Asistencia(
                    codigo,
                    fecha,
                    hora_registro,
                    codigo_estudiante,
                    codigo_asignatura,
                    codigo_docente,
                    estado,
                    observacion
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
