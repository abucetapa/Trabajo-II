package es.upsa.ssbbdd2.model.entities;

import lombok.*;
import java.time.LocalDate;

@Data
@Builder(setterPrefix = "with")
@NoArgsConstructor
@AllArgsConstructor
@With
public class Menu {
    private String id;
    private String nombre;
    private double precio;
    private LocalDate fechaDesde;
    private LocalDate fechaHasta;
}