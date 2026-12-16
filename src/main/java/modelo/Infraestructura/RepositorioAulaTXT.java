package modelo.Infraestructura;

import modelo.Dominio.Aula;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioAulaTXT {

    private String nombreArchivo;

    public RepositorioAulaTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Aula> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Aula> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";");

                String nombre = campos[0];
                String bloque = campos[1];
                int piso = Integer.parseInt(campos[2]);
                int capacidad = Integer.parseInt(campos[3]);
                String tipo = campos[4];
                String equipamento = campos[5];

                Aula aula = new Aula(
                    nombre,
                    bloque,
                    piso,
                    capacidad,
                    tipo,
                    equipamento
                );

                lista.add(aula);
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}