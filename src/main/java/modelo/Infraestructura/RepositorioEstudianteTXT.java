package modelo.Infraestructura;

import modelo.Dominio.Estudiante;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioEstudianteTXT {

    private String nombreArchivo;

    public RepositorioEstudianteTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Estudiante> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Estudiante> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";");

                String cedula = campos[0];
                String nombre = campos[1];
                String correo = campos[2];
                String telefono = campos[3];
                String nivel = campos[4];
                String jornada = campos[5];
                String codigo_carrera = campos[6];

                Estudiante estudiante = new Estudiante(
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