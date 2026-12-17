package modelo.Infraestructura;

import modelo.Dominio.Asistencia;
import modelo.Infraestructura.Interface.AsistenciaRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioAsistenciaJSON implements AsistenciaRepositorio {

    private String nombreArchivo;

    public RepositorioAsistenciaJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Asistencia> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonObject sistema = raiz.getAsJsonObject("SistemaInstituto");
            JsonArray datos = sistema.getAsJsonArray("Asistencias");

            List<Asistencia> lista = new ArrayList<>();

            if (datos != null) {
                for (JsonElement elemento : datos) {
                    JsonObject obj = elemento.getAsJsonObject();

                    String codigo = obj.get("codigo").getAsString();
                    String fecha = obj.get("fecha").getAsString();
                    String hora_registro = obj.get("hora_registro").getAsString();
                    String codigo_estudiante = obj.get("codigo_estudiante").getAsString();
                    String codigo_asignatura = obj.get("codigo_asignatura").getAsString();
                    String codigo_docente = obj.get("codigo_docente").getAsString();
                    String estado = obj.get("estado").getAsString();
                    String observacion = obj.get("observacion").getAsString();

                    Asistencia asistencia = new Asistencia(
                        codigo,
                        fecha,
                        hora_registro,
                        codigo_estudiante,
                        codigo_asignatura,
                        codigo_docente,
                        estado,
                        observacion
                    );

                    lista.add(asistencia);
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
