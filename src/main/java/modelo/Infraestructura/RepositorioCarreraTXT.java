package modelo.Infraestructura;

import modelo.Dominio.Carrera;
import modelo.Infraestructura.Interface.CarreraRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioCarreraTXT implements CarreraRepositorio {

    private String nombreArchivo;

    public RepositorioCarreraTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Carrera> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Carrera> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";", -1);

                String codigo = campos[0];
                String especialidad = campos[1];
                String facultad = campos[2];
                String descripcion = campos[3];
                String titulo_otorgado = campos[4];
                String total_creditos = campos[5];
                String modalidad = campos[6];

                Carrera carrera = new Carrera(
                    codigo,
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
