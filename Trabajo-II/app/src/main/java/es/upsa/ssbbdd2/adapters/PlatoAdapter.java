package es.upsa.ssbbdd2.adapters;

import es.upsa.ssbbdd2.model.entities.CantidadIngrediente;
import es.upsa.ssbbdd2.model.entities.Plato;
import es.upsa.ssbbdd2.model.entities.Tipo;
import es.upsa.ssbbdd2.adapters.JsonAdapter;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;
import java.util.ArrayList;
import java.util.List;

public class PlatoAdapter implements JsonAdapter<Plato> {
    @Override
    public Plato fromJson(JsonObject jo) {
        List<CantidadIngrediente> ings = new ArrayList<>();
        for (JsonValue jv : jo.getJsonArray("ingredientes")) {
            JsonObject joi = jv.asJsonObject();
            ings.add(CantidadIngrediente.builder()
                    .withNombre(joi.getString("nombre"))
                    .withCantidad(joi.getInt("cantidad"))
                    .build());
        }

        return Plato.builder()
                .withNombre(jo.getString("nombre"))
                .withDescripcion(jo.getString("descripcion"))
                .withPrecio(jo.getJsonNumber("precio").doubleValue())
                .withTipo(Tipo.valueOf(jo.getString("tipo")))
                .withIngredientesRaw(ings)
                .build();
    }
}