package modelo.Infraestructura;

import modelo.Dominio.Calificacion;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioCalificacionTXT {

    private String nombreArchivo;

    public RepositorioCalificacionTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Calificacion> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Calificacion> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";");

                String estudiante = campos[0];
                String codigo_asignatura = campos[1];
                double nota_parcial1 = Double.parseDouble(campos[2]);
                double nota_parcial2 = Double.parseDouble(campos[3]);
                double nota_examen = Double.parseDouble(campos[4]);
                double notaFinal = Double.parseDouble(campos[5]);
                String estado = campos[6];

                Calificacion calificacion = new Calificacion(
                    estudiante,
                    codigo_asignatura,
                    nota_parcial1,
                    nota_parcial2,
                    nota_examen,
                    notaFinal,
                    estado
                );

                lista.add(calificacion);
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}