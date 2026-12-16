package modelo.Infraestructura;

import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioEntidadesJSON {

    private String nombreArchivo;

    public RepositorioEntidadesJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<JsonObject> getAll() {
        try {

            String contenido = Files.readString(
                Path.of(nombreArchivo)
            );

            JsonObject raiz = JsonParser
                .parseString(contenido)
                .getAsJsonObject();

            JsonObject sistema = raiz
                .getAsJsonObject("SistemaInstituto");

            List<JsonObject> lista = new ArrayList<>();

            String[] entidades = {
                "Carreras",
                "Asignaturas",
                "Estudiantes",
                "Matriculas",
                "Docentes",
                "Aulas",
                "Horarios",
                "Calificaciones",
                "Asistencias",
                "PeriodosAcademicos"
            };

            for (String entidad : entidades) {

                JsonArray datos = sistema.getAsJsonArray(entidad);

                if (datos != null) {

                    for (JsonElement elemento : datos) {

                        JsonObject registro = elemento.getAsJsonObject();

                        lista.add(registro);
                    }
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