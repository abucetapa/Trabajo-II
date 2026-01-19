package es.upsa.ssbbdd2.model.entities;

import lombok.*;
import java.util.List;

@Data
@Builder(setterPrefix = "with")
@NoArgsConstructor
@AllArgsConstructor
public class MenuJson {
    private String nombre;
    private int diasInicio;
    private int diasFin;
    private List<String> platos;
}