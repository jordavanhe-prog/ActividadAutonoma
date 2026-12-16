package modelo.Infraestructura;

import modelo.Dominio.Matricula;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioMatriculaTXT {

    private String nombreArchivo;

    public RepositorioMatriculaTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Matricula> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Matricula> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";");

                String periodoAcademico = campos[0];
                String estudiante = campos[1];
                double nivel = Double.parseDouble(campos[2]);
                String fecha_matricula = campos[3];
                String tipo_matricula = campos[4];
                String estado = campos[5];

                Matricula matricula = new Matricula(
                    periodoAcademico,
                    estudiante,
                    nivel,
                    fecha_matricula,
                    tipo_matricula,
                    estado
                );

                lista.add(matricula);
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}