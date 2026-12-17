package modelo.Infraestructura;

import modelo.Dominio.Calificacion;
import modelo.Infraestructura.Interface.CalificacionRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioCalificacionTXT implements CalificacionRepositorio {

    private String nombreArchivo;

    public RepositorioCalificacionTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Calificacion> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Calificacion> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";", -1);

                String codigo = campos[0];
                String estudiante = campos[1];
                String codigo_asignatura = campos[2];
                double nota_parcial1 = Double.parseDouble(campos[3]);
                double nota_parcial2 = Double.parseDouble(campos[4]);
                double nota_examen = Double.parseDouble(campos[5]);
                double notaFinal = Double.parseDouble(campos[6]);
                String estado = campos[7];

                Calificacion calificacion = new Calificacion(
                    codigo,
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
