package modelo.Infraestructura;

import modelo.Dominio.Asignatura;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioAsignaturaTXT {

    private String nombreArchivo;

    public RepositorioAsignaturaTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Asignatura> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Asignatura> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";");

                String nivel = campos[0];
                String credito = campos[1];
                double hora_total = Double.parseDouble(campos[2]);
                String tipo_asignatura = campos[3];
                String area_formacion = campos[4];

                Asignatura asignatura = new Asignatura(
                    nivel,
                    credito,
                    hora_total,
                    tipo_asignatura,
                    area_formacion
                );

                lista.add(asignatura);
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}