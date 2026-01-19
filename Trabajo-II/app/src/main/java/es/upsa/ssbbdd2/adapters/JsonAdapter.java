package es.upsa.ssbbdd2.adapters; // Fíjate en el package

import es.upsa.ssbbdd2.model.entities.Plato;
import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;
import java.util.ArrayList;
import java.util.List;

public interface JsonAdapter<T> {
    public T fromJson(JsonObject jo);

    default List<Plato> fromJson(JsonArray ja) {
        List<T> list = new ArrayList<>();
        for (JsonValue jv : ja) {
            list.add(fromJson(jv.asJsonObject()));
        }
        return list;
    }
}