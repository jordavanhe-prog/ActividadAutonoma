package modelo.Infraestructura;

import modelo.Dominio.Carrera;
import modelo.Infraestructura.Interface.CarreraRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioCarreraJSON implements CarreraRepositorio {

    private String nombreArchivo;

    public RepositorioCarreraJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Carrera> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonObject sistema = raiz.getAsJsonObject("SistemaInstituto");
            JsonArray datos = sistema.getAsJsonArray("Carreras");

            List<Carrera> lista = new ArrayList<>();

            if (datos != null) {
                for (JsonElement elemento : datos) {
                    JsonObject obj = elemento.getAsJsonObject();

                    String codigo = obj.get("codigo").getAsString();
                    String especialidad = obj.get("especialidad").getAsString();
                    String facultad = obj.get("facultad").getAsString();
                    String descripcion = obj.get("descripcion").getAsString();
                    String titulo_otorgado = obj.get("titulo_otorgado").getAsString();
                    String total_creditos = obj.get("total_creditos").getAsString();
                    String modalidad = obj.get("modalidad").getAsString();

                    Carrera carrera = new Carrera(
                        codigo,
                        especialidad,
                        facultad,
                        descripcion,
                        titulo_otorgado,
                        total_creditos,
                        modalidad
                    );

                    lista.add(carrera);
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
