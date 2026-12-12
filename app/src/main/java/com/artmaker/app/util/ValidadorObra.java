package com.artmaker.app.util;

import java.util.ArrayList;
import java.util.List;

public class ValidadorObra {

    public static List<String> validar(String titulo, String precioTexto, String idGaleriaTexto) {
        List<String> errores = new ArrayList<>();

        if (titulo == null || titulo.trim().isEmpty()) {
            errores.add("El título es obligatorio");
        } else if (titulo.trim().length() > 100) {
            errores.add("El título no puede superar los 100 caracteres");
        }

        try {
            double precio = Double.parseDouble(precioTexto.trim().replace(',', '.'));
            if (precio <= 0) {
                errores.add("El precio debe ser mayor a cero");
            }
        } catch (NumberFormatException | NullPointerException e) {
            errores.add("El precio debe ser un número válido");
        }

        try {
            int idGaleria = Integer.parseInt(idGaleriaTexto.trim());
            if (idGaleria <= 0) {
                errores.add("El ID de la galería debe ser mayor a cero");
            }
        } catch (NumberFormatException | NullPointerException e) {
            errores.add("El ID de la galería debe ser un número válido");
        }

        return errores;
    }
}