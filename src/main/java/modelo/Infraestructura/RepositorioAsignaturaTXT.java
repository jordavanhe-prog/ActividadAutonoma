
package modelo.Infraestructura;

import modelo.Dominio.Asignatura;
import modelo.Infraestructura.Interface.AsignaturaRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioAsignaturaTXT implements AsignaturaRepositorio {

    private String nombreArchivo;

    public RepositorioAsignaturaTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Asignatura> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Asignatura> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";");

                String codigo = campos[0];
                String nivel = campos[1];
                String credito = campos[2];
                double hora_total = Double.parseDouble(campos[3]);
                String tipo_asignatura = campos[4];
                String area_formacion = campos[5];

                Asignatura asignatura = new Asignatura(
                    codigo,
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
