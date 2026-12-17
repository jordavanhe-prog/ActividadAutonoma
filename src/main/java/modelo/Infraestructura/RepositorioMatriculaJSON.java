package modelo.Infraestructura;

import modelo.Dominio.Matricula;
import modelo.Infraestructura.Interface.MatriculaRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioMatriculaJSON implements MatriculaRepositorio {

    private String nombreArchivo;

    public RepositorioMatriculaJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Matricula> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonObject sistema = raiz.getAsJsonObject("SistemaInstituto");
            JsonArray datos = sistema.getAsJsonArray("Matriculas");

            List<Matricula> lista = new ArrayList<>();

            if (datos != null) {
                for (JsonElement elemento : datos) {
                    JsonObject obj = elemento.getAsJsonObject();

                    String codigo = obj.get("codigo").getAsString();
                    String periodoAcademico = obj.get("periodoAcademico").getAsString();
                    String estudiante = obj.get("estudiante").getAsString();
                    String codigo_carrera = obj.get("codigo_carrera").getAsString();
                    String nivel = obj.get("nivel").getAsString();
                    String fecha_matricula = obj.get("fecha_matricula").getAsString();
                    String tipo_matricula = obj.get("tipo_matricula").getAsString();
                    String estado = obj.get("estado").getAsString();

                    Matricula matricula = new Matricula(
                        codigo,
                        periodoAcademico,
                        estudiante,
                        codigo_carrera,
                        nivel,
                        fecha_matricula,
                        tipo_matricula,
                        estado
                    );

                    lista.add(matricula);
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
