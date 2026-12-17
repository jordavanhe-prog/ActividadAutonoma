package modelo.Infraestructura;

import modelo.Dominio.PeriodoAcademico;
import modelo.Infraestructura.Interface.PeriodoAcademicoRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioPeriodoAcademicoJSON implements PeriodoAcademicoRepositorio {

    private String nombreArchivo;

    public RepositorioPeriodoAcademicoJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<PeriodoAcademico> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonObject sistema = raiz.getAsJsonObject("SistemaInstituto");
            JsonArray datos = sistema.getAsJsonArray("PeriodosAcademicos");

            List<PeriodoAcademico> lista = new ArrayList<>();

            if (datos != null) {
                for (JsonElement elemento : datos) {
                    JsonObject obj = elemento.getAsJsonObject();

                    String codigo = obj.get("codigo").getAsString();
                    String nombre = obj.get("nombre").getAsString();
                    String fechaInicio = obj.get("fechaInicio").getAsString();
                    String fechaFin = obj.get("fechaFin").getAsString();
                    int duracion_semanas = obj.get("duracion_semanas").getAsInt();
                    String modalidad = obj.get("modalidad").getAsString();
                    String estado = obj.get("estado").getAsString();
                    String anio_lectivo = obj.get("anio_lectivo").getAsString();

                    PeriodoAcademico periodo = new PeriodoAcademico(
                        codigo,
                        nombre,
                        fechaInicio,
                        fechaFin,
                        duracion_semanas,
                        modalidad,
                        estado,
                        anio_lectivo
                    );

                    lista.add(periodo);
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
