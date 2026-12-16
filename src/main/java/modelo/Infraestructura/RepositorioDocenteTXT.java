package modelo.Infraestructura;

import modelo.Dominio.Docente;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioDocenteTXT {

    private String nombreArchivo;

    public RepositorioDocenteTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Docente> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Docente> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";");

                String cedula = campos[0];
                String nombre = campos[1];
                String correo = campos[2];
                String tituloProfesional = campos[3];
                String especialidad = campos[4];
                String tipoContrato = campos[5];
                String facultad = campos[6];

                Docente docente = new Docente(
                    cedula,
                    nombre,
                    correo,
                    tituloProfesional,
                    especialidad,
                    tipoContrato,
                    facultad
                );

                lista.add(docente);
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo TXT: ", e
            );
        }
    }
}