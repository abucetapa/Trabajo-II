package es.upsa.ssbbdd2;

import es.upsa.ssbbdd2.adapters.*;
import es.upsa.ssbbdd2.adapters.JsonAdapter.JsonAdapter;
import es.upsa.ssbbdd2.dao.impl.DaoImpl;
import es.upsa.ssbbdd2.Dao;
import es.upsa.ssbbdd2.model.entities.DatosRestaurante;
import es.upsa.ssbbdd2.model.entities.Plato;
import es.upsa.ssbbdd2.model.entities.Tipo;

import java.io.File;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        try (Dao dao = new DaoImpl("localhost", "5432", "upsa", "system", "manager")) {

            JsonAdapter<DatosRestaurante> adapter = new RestauranteAdapter(
                    new IngredienteAdapter(),
                    new PlatoAdapter(),
                    new MenuAdapter()
            );
            JsonIO jsonIO = new JsonPIO(adapter);

            UseCases useCases = UseCasesImpl.builder()
                    .withDao(dao)
                    .withJsonIO(jsonIO)
                    .build();

            // Carga el fichero
            String path = Main.class.getClassLoader().getResource("datos.json").getFile();
            useCases.importarDatos(new File(path));

            // Muestra resultados
            System.out.println("\n--- MENÚS DISPONIBLES HOY ---");
            var resultados = useCases.buscarMenus(LocalDate.now());

            for (var entry : resultados.entrySet()) {
                System.out.println("Menú: " + entry.getKey().getNombre() + " | Precio: " + entry.getKey().getPrecio());
                Map<Tipo, List<Plato>> porTipo = entry.getValue().stream().collect(Collectors.groupingBy(Plato::getTipo));

                porTipo.forEach((t, l) -> {
                    System.out.println("  " + t + ":");
                    l.forEach(p -> System.out.println("    - " + p.getNombre()));
                });
                System.out.println("-------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}