package modelo.Infraestructura;

import modelo.Dominio.Estudiante;
import modelo.Infraestructura.Interface.EstudianteRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioEstudianteJSON implements EstudianteRepositorio {

    private String nombreArchivo;

    public RepositorioEstudianteJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Estudiante> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonObject sistema = raiz.getAsJsonObject("SistemaInstituto");
            JsonArray datos = sistema.getAsJsonArray("Estudiantes");

            List<Estudiante> lista = new ArrayList<>();

            if (datos != null) {
                for (JsonElement elemento : datos) {
                    JsonObject obj = elemento.getAsJsonObject();

                    String codigo = obj.get("codigo").getAsString();
                    String cedula = obj.get("cedula").getAsString();
                    String nombre = obj.get("nombre").getAsString();
                    String correo = obj.get("correo").getAsString();
                    String telefono = obj.get("telefono").getAsString();
                    String nivel = obj.get("nivel").getAsString();
                    String jornada = obj.get("jornada").getAsString();
                    String codigo_carrera = obj.get("codigo_carrera").getAsString();

                    Estudiante estudiante = new Estudiante(
                        codigo,
                        cedula,
                        nombre,
                        correo,
                        telefono,
                        nivel,
                        jornada,
                        codigo_carrera
                    );

                    lista.add(estudiante);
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
