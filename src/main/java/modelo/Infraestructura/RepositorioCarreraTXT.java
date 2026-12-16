package modelo.Infraestructura;

import modelo.Dominio.Carrera;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioCarreraTXT {

    private String nombreArchivo;

    public RepositorioCarreraTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Carrera> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Carrera> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";");

                String especialidad = campos[0];
                String facultad = campos[1];
                String descripcion = campos[2];
                String titulo_otorgado = campos[3];
                int total_creditos = Integer.parseInt(campos[4]);
                String modalidad = campos[5];

                Carrera carrera = new Carrera(
                    especialidad,
                    facultad,
                    descripcion,
                    titulo_otorgado,
                    total_creditos,
                    modalidad
                );

                lista.add(carrera);
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}