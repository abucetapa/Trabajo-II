package es.upsa.ssbbdd2;

// Imports necesarios según tu estructura
import es.upsa.ssbbdd2.adapters.JsonAdapter;
import es.upsa.ssbbdd2.model.entities.DatosRestaurante;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class JsonPIO implements JsonIO {
    private JsonAdapter<DatosRestaurante> adapter;

    public JsonPIO(JsonAdapter<DatosRestaurante> adapter) {
        this.adapter = adapter;
    }

    @Override
    public DatosRestaurante readDatos(File file) throws AppException {
        try (FileReader fr = new FileReader(file);
             BufferedReader br = new BufferedReader(fr);
             JsonReader jr = Json.createReader(br)) {

            JsonObject root = jr.readObject();
            return adapter.fromJson(root);
        } catch (Exception e) {
            throw new AppException(e);
        }
    }
}