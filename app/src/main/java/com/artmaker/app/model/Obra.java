package com.artmaker.app.model;

import com.google.gson.annotations.SerializedName;

public class Obra {
    @SerializedName("idObra")
    private int id;
    @SerializedName("Titulo")
    private String titulo;
    @SerializedName("ImagenObra")
    private String imagen;
    @SerializedName("Descripcion")
    private String descripcion;
    @SerializedName("Precio")
    private String precio;
    @SerializedName("Estado")
    private int estado;

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getImagen() { return imagen; }
    public String getDescripcion() { return descripcion; }
    public String getPrecio() { return precio; }
    public int getEstado() { return estado; }
    public boolean estaDisponible() { return estado == 0; }
}