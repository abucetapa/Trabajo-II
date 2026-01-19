package es.upsa.ssbbdd2;

import es.upsa.ssbbdd2.model.entities.DatosRestaurante;
import java.io.File;

public interface JsonIO {
    DatosRestaurante readDatos(File file) throws AppException;
}