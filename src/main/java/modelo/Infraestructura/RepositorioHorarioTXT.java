package modelo.Infraestructura;

import modelo.Dominio.Horario;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioHorarioTXT {

    private String nombreArchivo;

    public RepositorioHorarioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Horario> getAll() {

        try {

            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));

            List<Horario> lista = new ArrayList<>();

            for (String fila : datos) {

                String[] campos = fila.split(";");

                String dia = campos[0];
                String franjaHoraria = campos[1];
                String jornada = campos[2];
                String codigo_aula = campos[3];
                String codigo_asignatura = campos[4];
                String codigo_docente = campos[5];
                String periodoAcademico = campos[6];

                Horario horario = new Horario(
                    dia,
                    franjaHoraria,
                    jornada,
                    codigo_aula,
                    codigo_asignatura,
                    codigo_docente,
                    periodoAcademico
                );

                lista.add(horario);
            }

            return lista;

        } catch (Exception e) {

            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}