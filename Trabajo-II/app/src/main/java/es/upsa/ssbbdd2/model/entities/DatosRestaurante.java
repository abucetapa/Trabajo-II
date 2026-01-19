package es.upsa.ssbbdd2.model.entities;

import lombok.*;
import java.util.List;

@Data
@Builder(setterPrefix = "with")
@NoArgsConstructor
@AllArgsConstructor
public class DatosRestaurante {
    private List<Ingrediente> ingredientes;
    private List<Plato> platos;

    private List<MenuJson> menus;
}