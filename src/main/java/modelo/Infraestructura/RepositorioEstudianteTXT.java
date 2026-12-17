package modelo.Infraestructura;

import modelo.Dominio.Estudiante;
import modelo.Infraestructura.Interface.EstudianteRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioEstudianteTXT implements EstudianteRepositorio {

    private String nombreArchivo;

    public RepositorioEstudianteTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Estudiante> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Estudiante> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";", -1);

                String codigo = campos[0];
                String cedula = campos[1];
                String nombre = campos[2];
                String correo = campos[3];
                String telefono = campos[4];
                String nivel = campos[5];
                String jornada = campos[6];
                String codigo_carrera = campos[7];

                Estudiante estudiante = new Estudiante(
                    codigo,
                    cedula,
                    nombre,
                    correo,
                    telefono,
                    nivel,
                    jornada,
                    codigo_carrera
                );

                lista.add(estudiante);
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}
