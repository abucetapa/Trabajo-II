package es.upsa.ssbbdd2.model.entities;

import lombok.*;
import java.util.List;

@Data
@Builder(setterPrefix = "with")
@NoArgsConstructor
@AllArgsConstructor
@With
public class Plato {
    private String id;
    private String nombre;
    private String descripcion;
    private double precio;
    private Tipo tipo;
    private List<CantidadIngrediente> ingredientesRaw;
}