package es.upsa.ssbbdd2;

import es.upsa.ssbbdd2.Dao;
import es.upsa.ssbbdd2.model.entities.*;
import java.io.File;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class UseCasesImpl implements UseCases {
    private Dao dao;
    private JsonIO jsonIO;

    // Constructor manual o Lombok, como prefieras. Aquí pongo manual para asegurar.
    public UseCasesImpl(Dao dao, JsonIO jsonIO) {
        this.dao = dao;
        this.jsonIO = jsonIO;
    }

    // Builder manual si lo usas en el Main
    public static class UseCasesImplBuilder {
        private Dao dao;
        private JsonIO jsonIO;
        public UseCasesImplBuilder withDao(Dao dao) { this.dao = dao; return this; }
        public UseCasesImplBuilder withJsonIO(JsonIO jsonIO) { this.jsonIO = jsonIO; return this; }
        public UseCasesImpl build() { return new UseCasesImpl(dao, jsonIO); }
    }
    public static UseCasesImplBuilder builder() { return new UseCasesImplBuilder(); }

    @Override
    public void importarDatos(File file) throws AppException {
        DatosRestaurante datos = jsonIO.readDatos(file);

        // Ingredientes
        for (Ingrediente i : datos.getIngredientes()) {
            if (dao.findIngredienteByNombre(i.getNombre()).isEmpty()) {
                dao.insertIngrediente(i.getNombre(), i.getUnidad());
            }
        }

        // Platos
        for (Plato p : datos.getPlatos()) {
            if (dao.findPlatoByNombre(p.getNombre()).isEmpty()) {
                Plato nuevo = dao.insertPlato(p);
                if (p.getIngredientesRaw() != null) {
                    for (CantidadIngrediente ci : p.getIngredientesRaw()) {
                        Ingrediente ing = dao.findIngredienteByNombre(ci.getNombre())
                                .orElseThrow(() -> new AppException("Ingrediente no encontrado: " + ci.getNombre()));
                        dao.insertPlatoIngrediente(nuevo.getId(), ing.getId(), ci.getCantidad());
                    }
                }
            }
        }

        // Menús
        LocalDate hoy = LocalDate.now();
        for (MenuJson mj : datos.getMenus()) {
            double precioTotal = 0;
            for (String np : mj.getPlatos()) {
                Plato p = dao.findPlatoByNombre(np).orElseThrow(() -> new AppException("Plato no existe: " + np));
                precioTotal += p.getPrecio();
            }
            // Lógica de precio -25%
            double precioMenu = Math.round(precioTotal * 0.75 * 100.0) / 100.0;

            Menu menu = Menu.builder()
                    .withNombre(mj.getNombre())
                    .withPrecio(precioMenu)
                    .withFechaDesde(hoy.plusDays(mj.getDiasInicio()))
                    .withFechaHasta(hoy.plusDays(mj.getDiasFin()))
                    .build();

            Menu creado = dao.insertMenu(menu);

            for (String np : mj.getPlatos()) {
                Plato p = dao.findPlatoByNombre(np).get();
                dao.insertMenuPlato(creado.getId(), p.getId());
            }
        }
    }

    @Override
    public Map<Menu, List<Plato>> buscarMenus(LocalDate fecha) throws AppException {
        return dao.findMenusWithPlatosByFecha(fecha);
    }
}