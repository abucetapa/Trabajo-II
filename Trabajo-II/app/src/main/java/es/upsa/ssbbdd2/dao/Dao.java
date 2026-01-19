package es.upsa.ssbbdd2.dao; // Ojo al package

import es.upsa.ssbbdd2.AppException; // Importa desde raíz
import es.upsa.ssbbdd2.model.entities.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface Dao extends AutoCloseable {
    Ingrediente insertIngrediente(String nombre, Unidad unidad) throws AppException;
    Optional<Ingrediente> findIngredienteByNombre(String nombre) throws AppException;

    Plato insertPlato(Plato plato) throws AppException;
    void insertPlatoIngrediente(String idPlato, String idIngrediente, int cantidad) throws AppException;
    Optional<Plato> findPlatoByNombre(String nombre) throws AppException;

    Menu insertMenu(Menu menu) throws AppException;
    void insertMenuPlato(String idMenu, String idPlato) throws AppException;
    Map<Menu, List<Plato>> findMenusWithPlatosByFecha(LocalDate fecha) throws AppException;
}