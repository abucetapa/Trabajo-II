package es.upsa.ssbbdd2.adapters;

import es.upsa.ssbbdd2.model.entities.MenuJson;
import jakarta.json.JsonObject;
import jakarta.json.JsonString;
import jakarta.json.JsonValue;
import java.util.ArrayList;
import java.util.List;

public class MenuAdapter implements JsonAdapter<MenuJson> {
    @Override
    public MenuJson fromJson(JsonObject jo) {
        List<String> platos = new ArrayList<>();
        // El JSON puede traer "platos": ["p1", "p2"]
        for (JsonValue jv : jo.getJsonArray("platos")) {
            platos.add(((JsonString)jv).getString());
        }
        return MenuJson.builder()
                .withNombre(jo.getString("nombre"))
                .withDiasInicio(jo.getInt("diasInicio"))
                .withDiasFin(jo.getInt("diasFin"))
                .withPlatos(platos)
                .build();
    }
}