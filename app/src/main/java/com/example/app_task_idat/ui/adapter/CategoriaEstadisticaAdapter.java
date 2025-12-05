package com.example.app_task_idat.ui.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.app_task_idat.R;
import com.example.app_task_idat.data.model.EstadisticaCategoria;

import java.util.List;

public class CategoriaEstadisticaAdapter extends RecyclerView.Adapter<CategoriaEstadisticaAdapter.ViewHolder>{
    private List<EstadisticaCategoria> categorias;
    private Context context;


    public CategoriaEstadisticaAdapter(Context context, List<EstadisticaCategoria> categorias) {
        this.context = context;
        this.categorias = categorias;
    }
    public void updateData(List<EstadisticaCategoria> nuevasCategorias) {
        categorias.clear();
        categorias.addAll(nuevasCategorias);
        notifyDataSetChanged();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_categoria_estadistica, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        EstadisticaCategoria categoria = categorias.get(position);

        holder.tvNombre.setText(categoria.getNombre());
        holder.tvContador.setText(categoria.getCompletadas() + "/" + categoria.getTotal());

        int porcentaje = 0;
        if (categoria.getTotal() > 0) {
            porcentaje = (int) ((categoria.getCompletadas() * 100.0) / categoria.getTotal());
        }
        holder.tvPorcentaje.setText(porcentaje + "%");

        try {
            int color = Color.parseColor(categoria.getColor());
            GradientDrawable drawable = (GradientDrawable) holder.viewColor.getBackground();
            drawable.setColor(color);
        } catch (Exception e) {
            GradientDrawable drawable = (GradientDrawable) holder.viewColor.getBackground();
            drawable.setColor(Color.GRAY);
        }
    }

    @Override
    public int getItemCount() {
        return categorias.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvContador, tvPorcentaje;
        View viewColor;

        public ViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreCategoria);
            tvContador = itemView.findViewById(R.id.tvContadorCategoria);
            tvPorcentaje = itemView.findViewById(R.id.tvPorcentajeCategoria);
            viewColor = itemView.findViewById(R.id.viewColorCategoria);
        }
    }


}
