package modelo.Infraestructura;


import modelo.Dominio.EntidadBase;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class EntidadBaseTXT {

    private String nombreArchivo;

    public EntidadBaseTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<EntidadBase> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<EntidadBase> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";");

                int id = Integer.parseInt(campos[0]);
                String codigo = campos[1];

                EntidadBase entidadbase = new EntidadBase(
                    id,
                    codigo
                );

                lista.add(entidadbase);
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}