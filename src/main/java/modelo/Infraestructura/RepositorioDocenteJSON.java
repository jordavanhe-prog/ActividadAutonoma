package modelo.Infraestructura;

import modelo.Dominio.Docente;
import modelo.Infraestructura.Interface.DocenteRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioDocenteJSON implements DocenteRepositorio {

    private String nombreArchivo;

    public RepositorioDocenteJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Docente> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonObject sistema = raiz.getAsJsonObject("SistemaInstituto");
            JsonArray datos = sistema.getAsJsonArray("Docentes");

            List<Docente> lista = new ArrayList<>();

            if (datos != null) {
                for (JsonElement elemento : datos) {
                    JsonObject obj = elemento.getAsJsonObject();

                    String codigo = obj.get("codigo").getAsString();
                    String cedula = obj.get("cedula").getAsString();
                    String nombre = obj.get("nombre").getAsString();
                    String correo = obj.get("correo").getAsString();
                    String tituloProfesional = obj.get("tituloProfesional").getAsString();
                    String especialidad = obj.get("especialidad").getAsString();
                    String tipoContrato = obj.get("tipoContrato").getAsString();
                    String facultad = obj.get("facultad").getAsString();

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
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo JSON: ", e
            );
        }
    }
}
