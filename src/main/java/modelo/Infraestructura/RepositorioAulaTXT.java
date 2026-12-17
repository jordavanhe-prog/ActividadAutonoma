package modelo.Infraestructura;

import modelo.Dominio.Aula;
import modelo.Infraestructura.Interface.AulaRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioAulaTXT implements AulaRepositorio {

    private String nombreArchivo;

    public RepositorioAulaTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Aula> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Aula> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";", -1);

                String codigo = campos[0];
                String nombre = campos[1];
                String bloque = campos[2];
                int piso = Integer.parseInt(campos[3]);
                int capacidad = Integer.parseInt(campos[4]);
                String tipo = campos[5];
                String equipamiento = campos[6];
                String estado = campos[7];

                Aula aula = new Aula(
                    codigo,
                    nombre,
                    bloque,
                    piso,
                    capacidad,
                    tipo,
                    equipamiento,
                    estado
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
