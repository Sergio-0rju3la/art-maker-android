package com.artmaker.app.model;

public class NuevaObra {
    private final String titulo;
    private final String imagenObra;
    private final String descripcion;
    private final double precio;
    private final int estado;
    private final int idGaleria;

    public NuevaObra(String titulo, String imagenObra, String descripcion,
                     double precio, int estado, int idGaleria) {
        this.titulo = titulo;
        this.imagenObra = imagenObra;
        this.descripcion = descripcion;
        this.precio = precio;
        this.estado = estado;
        this.idGaleria = idGaleria;
    }
}