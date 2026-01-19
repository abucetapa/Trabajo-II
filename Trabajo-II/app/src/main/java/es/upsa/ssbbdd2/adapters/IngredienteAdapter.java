package es.upsa.ssbbdd2.adapters; // Package correcto

import es.upsa.ssbbdd2.model.entities.Ingrediente;
import es.upsa.ssbbdd2.model.entities.Unidad;
import es.upsa.ssbbdd2.adapters.JsonAdapter;
import jakarta.json.JsonObject;

public class IngredienteAdapter implements JsonAdapter<Ingrediente> {
    @Override
    public Ingrediente fromJson(JsonObject jo) {
        return Ingrediente.builder()
                .withNombre(jo.getString("nombre"))
                .withUnidad(Unidad.valueOf(jo.getString("unidad")))
                .build();
    }
}