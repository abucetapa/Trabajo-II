package es.upsa.ssbbdd2.model.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(setterPrefix = "with")
@NoArgsConstructor
@AllArgsConstructor
public class Compuesto {

    private Ingrediente ingrediente;
    private int cantidad;
}