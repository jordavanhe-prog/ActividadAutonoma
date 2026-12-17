package modelo.Infraestructura;

import modelo.Dominio.Horario;
import modelo.Infraestructura.Interface.HorarioRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class RepositorioHorarioJSON implements HorarioRepositorio {

    private String nombreArchivo;

    public RepositorioHorarioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Horario> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonObject sistema = raiz.getAsJsonObject("SistemaInstituto");
            JsonArray datos = sistema.getAsJsonArray("Horarios");

            List<Horario> lista = new ArrayList<>();

            if (datos != null) {
                for (JsonElement elemento : datos) {
                    JsonObject obj = elemento.getAsJsonObject();

                    String codigo = obj.get("codigo").getAsString();
                    String dia = obj.get("dia").getAsString();
                    String franjaHoraria = obj.get("franjaHoraria").getAsString();
                    String jornada = obj.get("jornada").getAsString();
                    String codigo_aula = obj.get("codigo_aula").getAsString();
                    String codigo_asignatura = obj.get("codigo_asignatura").getAsString();
                    String codigo_docente = obj.get("codigo_docente").getAsString();
                    String periodoAcademico = obj.get("periodoAcademico").getAsString();

                    Horario horario = new Horario(
                        codigo,
                        dia,
                        franjaHoraria,
                        jornada,
                        codigo_aula,
                        codigo_asignatura,
                        codigo_docente,
                        periodoAcademico
                    );

                    lista.add(horario);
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
