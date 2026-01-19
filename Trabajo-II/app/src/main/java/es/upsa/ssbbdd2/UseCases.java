package es.upsa.ssbbdd2;

import es.upsa.ssbbdd2.model.entities.Menu;
import es.upsa.ssbbdd2.model.entities.Plato;
import java.io.File;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface UseCases {
    void importarDatos(File file) throws AppException;
    Map<Menu, List<Plato>> buscarMenus(LocalDate fecha) throws AppException;
}