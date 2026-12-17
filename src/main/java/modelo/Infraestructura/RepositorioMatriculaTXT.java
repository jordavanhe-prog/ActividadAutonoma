package modelo.Infraestructura;

import modelo.Dominio.Matricula;
import modelo.Infraestructura.Interface.MatriculaRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioMatriculaTXT implements MatriculaRepositorio {

    private String nombreArchivo;

    public RepositorioMatriculaTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Matricula> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Matricula> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";", -1);

                String codigo = campos[0];
                String periodoAcademico = campos[1];
                String estudiante = campos[2];
                String codigo_carrera = campos[3];
                String nivel = campos[4];
                String fecha_matricula = campos[5];
                String tipo_matricula = campos[6];
                String estado = campos[7];

                Matricula matricula = new Matricula(
                    codigo,
                    periodoAcademico,
                    estudiante,
                    codigo_carrera,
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
