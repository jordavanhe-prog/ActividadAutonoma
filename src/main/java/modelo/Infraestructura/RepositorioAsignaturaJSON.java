package modelo.Infraestructura;

import modelo.Dominio.Asignatura;
import modelo.Infraestructura.Interface.AsignaturaRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioAsignaturaJSON implements AsignaturaRepositorio {

    private String nombreArchivo;

    public RepositorioAsignaturaJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Asignatura> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonObject sistema = raiz.getAsJsonObject("SistemaInstituto");
            JsonArray datos = sistema.getAsJsonArray("Asignaturas");

            List<Asignatura> lista = new ArrayList<>();

            if (datos != null) {
                for (JsonElement elemento : datos) {
                    JsonObject obj = elemento.getAsJsonObject();

                    String codigo = obj.get("codigo").getAsString();
                    String nivel = obj.get("nivel").getAsString();
                    String credito = obj.get("credito").getAsString();
                    double hora_total = obj.get("hora_total").getAsDouble();
                    String tipo_asignatura = obj.get("tipo_asignatura").getAsString();
                    String area_formacion = obj.get("area_formacion").getAsString();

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
            }

            return lista;

        } catch (Exception e) {
            throw new RuntimeException(
                "Error en la lectura del archivo JSON: ", e
            );
        }
    }
}
