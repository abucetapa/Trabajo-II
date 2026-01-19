package es.upsa.ssbbdd2.dao.impl; // Package correcto

import es.upsa.ssbbdd2.AppException;
import es.upsa.ssbbdd2.dao.Dao;
import es.upsa.ssbbdd2.model.entities.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class DaoImpl implements Dao {
    private final Connection connection;

    public DaoImpl(String host, String port, String db, String user, String pass) throws AppException {
        try {
            // Asegúrate de tener la dependencia de PostgreSQL en el pom.xml
            connection = DriverManager.getConnection("jdbc:postgresql://%s:%s/%s".formatted(host, port, db), user, pass);
            connection.setAutoCommit(false);
        } catch (SQLException e) {
            throw new AppException(e);
        }
    }

    // Ejemplo rápido de un método para que no compile error:
    @Override
    public Ingrediente insertIngrediente(String nombre, Unidad unidad) throws AppException {
        try (PreparedStatement ps = connection.prepareStatement("INSERT INTO ingredientes (nombre, unidad) VALUES (?, ?) RETURNING id")) {
            ps.setString(1, nombre);
            ps.setString(2, unidad.name());
            ps.execute();
            connection.commit();
            try (ResultSet rs = ps.getResultSet()) {
                rs.next();
                return Ingrediente.builder().withId(String.valueOf(rs.getLong(1))).withNombre(nombre).withUnidad(unidad).build();
            }
        } catch (SQLException e) { try{connection.rollback();}catch(Exception ex){} throw new AppException(e); }
    }

    // Añade el resto de métodos (findIngredienteByNombre, insertPlato, etc.) igual que antes
    // ...

    @Override
    public void close() throws Exception {
        connection.close();
    }

    // Métodos vacíos (stub) para que compile si no los has copiado del mensaje anterior:
    public java.util.Optional<Ingrediente> findIngredienteByNombre(String nombre) throws AppException { return java.util.Optional.empty(); }
    public Plato insertPlato(Plato plato) throws AppException { return plato; }
    public void insertPlatoIngrediente(String p, String i, int c) throws AppException {}
    public java.util.Optional<Plato> findPlatoByNombre(String nombre) throws AppException { return java.util.Optional.empty(); }
    public Menu insertMenu(Menu menu) throws AppException { return menu; }
    public void insertMenuPlato(String m, String p) throws AppException {}
    public Map<Menu, List<Plato>> findMenusWithPlatosByFecha(LocalDate f) throws AppException { return new HashMap<>(); }
}