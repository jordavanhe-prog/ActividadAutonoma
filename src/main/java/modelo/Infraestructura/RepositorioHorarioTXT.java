package modelo.Infraestructura;

import modelo.Dominio.Horario;
import modelo.Infraestructura.Interface.HorarioRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioHorarioTXT implements HorarioRepositorio {

    private String nombreArchivo;

    public RepositorioHorarioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Horario> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Horario> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";", -1);

                String codigo = campos[0];
                String dia = campos[1];
                String franjaHoraria = campos[2];
                String jornada = campos[3];
                String codigo_aula = campos[4];
                String codigo_asignatura = campos[5];
                String codigo_docente = campos[6];
                String periodoAcademico = campos[7];

                Horario horario = new Horario(
                    codigo,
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
