package com.example.app_task_idat.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.app_task_idat.R;
import com.example.app_task_idat.data.model.Categoria;

import java.util.ArrayList;
import java.util.List;

public class CategoriaAdapter extends RecyclerView.Adapter<CategoriaAdapter.CategoriaViewHolder> {

    private Context context;
    private List<Categoria> categorias;
    private OnCategoriaClickListener clickListener;


    public interface OnCategoriaClickListener {
        void onCategoriaClick(Categoria categoria);
    }


    public CategoriaAdapter(Context context, OnCategoriaClickListener clickListener) {
        this.context = context;
        this.categorias = new ArrayList<>();
        this.clickListener = clickListener;

    }

    @NonNull
    @Override
    public CategoriaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_categoria, parent, false);
        return new CategoriaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoriaViewHolder holder, int position) {
        Categoria categoria = categorias.get(position);

        holder.tvNombre.setText(categoria.getNombre());

        holder.tvCantidadTareas.setText("0 tareas");

        // Click en toda la tarjeta
        holder.cardCategoria.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onCategoriaClick(categoria);
            }
        });

    }

    @Override
    public int getItemCount() {
        return categorias.size();
    }

    public void setCategorias(List<Categoria> categorias) {
        this.categorias = categorias != null ? categorias : new ArrayList<>();
        notifyDataSetChanged();
    }

    public void addCategoria(Categoria categoria) {
        categorias.add(0, categoria); // Agregar al inicio
        notifyItemInserted(0);
    }

    static class CategoriaViewHolder extends RecyclerView.ViewHolder {
        CardView cardCategoria;
        ImageView ivIcono;
        TextView tvNombre;
        TextView tvCantidadTareas;

        public CategoriaViewHolder(@NonNull View itemView) {
            super(itemView);
            cardCategoria = itemView.findViewById(R.id.cardCategoria);
            ivIcono = itemView.findViewById(R.id.ivIconoCategoria);
            tvNombre = itemView.findViewById(R.id.tvNombreCategoria);
            tvCantidadTareas = itemView.findViewById(R.id.tvCantidadTareas);

        }
    }
}