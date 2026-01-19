package es.upsa.ssbbdd2.adapters;

import es.upsa.ssbbdd2.model.entities.DatosRestaurante;
import es.upsa.ssbbdd2.model.entities.Ingrediente;
import es.upsa.ssbbdd2.adapters.JsonAdapter;
import es.upsa.ssbbdd2.model.entities.MenuJson;
import es.upsa.ssbbdd2.model.entities.Plato;
import jakarta.json.JsonObject;

public class RestauranteAdapter implements JsonAdapter<DatosRestaurante> {
    private JsonAdapter<Ingrediente> ingredienteAdapter;
    private JsonAdapter<Plato> platoAdapter;
    private JsonAdapter<MenuJson> menuAdapter;

    public RestauranteAdapter(JsonAdapter<Ingrediente> ia, JsonAdapter<Plato> pa, JsonAdapter<MenuJson> ma) {
        this.ingredienteAdapter = ia;
        this.platoAdapter = pa;
        this.menuAdapter = ma;
    }

    @Override
    public DatosRestaurante fromJson(JsonObject jo) {
        return DatosRestaurante.builder()
                .withIngredientes(ingredienteAdapter.fromJson(jo.getJsonArray("ingredientes")))
                .withPlatos(platoAdapter.fromJson(jo.getJsonArray("platos")))
                .withMenus(menuAdapter.fromJson(jo.getJsonArray("menus")))
                .build();
    }
}