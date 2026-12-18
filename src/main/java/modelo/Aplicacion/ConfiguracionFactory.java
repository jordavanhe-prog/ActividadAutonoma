package modelo.Aplicacion;

import modelo.Dominio.Configuracion;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

public class ConfiguracionFactory{
	public static Configuracion get() {
		Configuracion config = new Configuracion();
		try {
			String contenido = Files.readString(Path.of("config.json"));
			JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
			for (JsonElement elemento : datos) {
				JsonObject campos = elemento.getAsJsonObject();
				config = new Configuracion(
						campos.get("tipoArchivo").getAsString(),
						campos.get("nombreArchivo").getAsString(),
						campos.get("tipoSalida").getAsString(),
						campos.get("nombreArchivoHTML").getAsString(),
						campos.get("nombrePlantillaHTML").getAsString()
					);
					return config;			
		}
	
		throw new RuntimeException("El archivo config.jason esta vacío");	
		} catch (Exception e) {
		throw new RuntimeException("Error al leer config.jason", e);
		}
	}
}