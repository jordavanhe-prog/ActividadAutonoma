package modelo.Infraestructura;

import modelo.Dominio.Calificacion;
import modelo.Infraestructura.Interface.CalificacionRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioCalificacionJSON implements CalificacionRepositorio {

    private String nombreArchivo;

    public RepositorioCalificacionJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Calificacion> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonObject sistema = raiz.getAsJsonObject("SistemaInstituto");
            JsonArray datos = sistema.getAsJsonArray("Calificaciones");

            List<Calificacion> lista = new ArrayList<>();

            if (datos != null) {
                for (JsonElement elemento : datos) {
                    JsonObject obj = elemento.getAsJsonObject();

                    String codigo = obj.get("codigo").getAsString();
                    String estudiante = obj.get("estudiante").getAsString();
                    String codigo_asignatura = obj.get("codigo_asignatura").getAsString();
                    double nota_parcial1 = obj.get("nota_parcial1").getAsDouble();
                    double nota_parcial2 = obj.get("nota_parcial2").getAsDouble();
                    double nota_examen = obj.get("nota_examen").getAsDouble();
                    double notaFinal = obj.get("notaFinal").getAsDouble();
                    String estado = obj.get("estado").getAsString();

                    Calificacion calificacion = new Calificacion(
                        codigo,
                        estudiante,
                        codigo_asignatura,
                        nota_parcial1,
                        nota_parcial2,
                        nota_examen,
                        notaFinal,
                        estado
                    );

                    lista.add(calificacion);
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
