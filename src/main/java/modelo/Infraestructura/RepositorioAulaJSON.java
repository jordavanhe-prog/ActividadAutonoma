package modelo.Infraestructura;

import modelo.Dominio.Aula;
import modelo.Infraestructura.Interface.AulaRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioAulaJSON implements AulaRepositorio {

    private String nombreArchivo;

    public RepositorioAulaJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Aula> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonObject sistema = raiz.getAsJsonObject("SistemaInstituto");
            JsonArray datos = sistema.getAsJsonArray("Aulas");

            List<Aula> lista = new ArrayList<>();

            if (datos != null) {
                for (JsonElement elemento : datos) {
                    JsonObject obj = elemento.getAsJsonObject();

                    String codigo = obj.get("codigo").getAsString();
                    String nombre = obj.get("nombre").getAsString();
                    String bloque = obj.get("bloque").getAsString();
                    int piso = obj.get("piso").getAsInt();
                    int capacidad = obj.get("capacidad").getAsInt();
                    String tipo = obj.get("tipo").getAsString();
                    String equipamiento = obj.get("equipamiento").getAsString();
                    String estado = obj.get("estado").getAsString();

                    Aula aula = new Aula(
                        codigo,
                        nombre,
                        bloque,
                        piso,
                        capacidad,
                        tipo,
                        equipamiento,
                        estado
                    );

                    lista.add(aula);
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
