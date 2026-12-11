package com.artmaker.app.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.artmaker.app.R;
import com.artmaker.app.api.ApiClient;
import com.artmaker.app.model.Obra;
import com.bumptech.glide.Glide;

import java.util.List;

public class ObraAdapter extends RecyclerView.Adapter<ObraAdapter.ObraViewHolder> {

    private final List<Obra> obras;

    public ObraAdapter(List<Obra> obras) {
        this.obras = obras;
    }

    @NonNull
    @Override
    public ObraViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_obra, parent, false);
        return new ObraViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ObraViewHolder holder, int position) {
        Obra obra = obras.get(position);
        holder.titulo.setText(obra.getTitulo());
        holder.precio.setText("$" + obra.getPrecio());
        holder.estado.setText(obra.estaDisponible() ? "Disponible" : "Agotado");

        String urlImagen = ApiClient.BASE_URL + "uploads/" + obra.getImagen();
        Glide.with(holder.itemView.getContext())
                .load(urlImagen)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .into(holder.imagen);
    }

    @Override
    public int getItemCount() {
        return obras.size();
    }

    static class ObraViewHolder extends RecyclerView.ViewHolder {
        ImageView imagen;
        TextView titulo, precio, estado;

        ObraViewHolder(@NonNull View itemView) {
            super(itemView);
            imagen = itemView.findViewById(R.id.imagenObra);
            titulo = itemView.findViewById(R.id.tituloObra);
            precio = itemView.findViewById(R.id.precioObra);
            estado = itemView.findViewById(R.id.estadoObra);
        }
    }
}