package modelo.Infraestructura;

import modelo.Dominio.Docente;
import modelo.Infraestructura.Interface.DocenteRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;

public class RepositorioDocenteTXT implements DocenteRepositorio {

    private String nombreArchivo;

    public RepositorioDocenteTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Docente> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Docente> lista = new ArrayList<>();

            for (String fila : datos) {
                String[] campos = fila.split(";", -1);

                String codigo = campos[0];
                String cedula = campos[1];
                String nombre = campos[2];
                String correo = campos[3];
                String tituloProfesional = campos[4];
                String especialidad = campos[5];
                String tipoContrato = campos[6];
                String facultad = campos[7];

                Docente docente = new Docente(
                    codigo,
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
