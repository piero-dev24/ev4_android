package com.example.app_task_idat.ui.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.app_task_idat.R;
import com.example.app_task_idat.data.model.Tarea;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.ViewHolder> {

    private List<Tarea> tareas;
    private Context context;
    private OnTareaClickListener listener;

    public interface OnTareaClickListener {
        void onTareaClick(Tarea tarea);
        void onCheckboxClick(Tarea tarea, boolean isChecked);
        void onOpcionesClick(Tarea tarea, View view);
    }

    public TareaAdapter(Context context, List<Tarea> tareas, OnTareaClickListener listener) {
        this.context = context;
        this.tareas = tareas;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tarea, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Tarea tarea = tareas.get(position);

        // Título
        holder.tvTitulo.setText(tarea.getTitulo());

        // Descripción
        if (tarea.getDescripcion() != null && !tarea.getDescripcion().isEmpty()) {
            holder.tvDescripcion.setVisibility(View.VISIBLE);
            holder.tvDescripcion.setText(tarea.getDescripcion());
        } else {
            holder.tvDescripcion.setVisibility(View.GONE);
        }

        // Checkbox
        holder.cbCompletada.setChecked(tarea.getCompletada());

        // Categoría
        if (tarea.getCategoria() != null) {
            holder.tvCategoria.setText(tarea.getCategoria().getNombre());

            // Color de la categoría
            try {
                int color = Color.parseColor(tarea.getCategoria().getColor());
                GradientDrawable circulo = (GradientDrawable) holder.viewColorCategoria.getBackground();
                circulo.setColor(color);

                // Color de la barra lateral
                holder.viewBarraLateral.setBackgroundColor(color);
            } catch (Exception e) {
                holder.viewColorCategoria.setBackgroundColor(Color.GRAY);
                holder.viewBarraLateral.setBackgroundColor(Color.GRAY);
            }
        }

        // Fecha de vencimiento
        if (tarea.getFechaVencimiento() != null) {
            holder.tvFechaVencimiento.setText(formatearFecha(tarea.getFechaVencimiento()));
        }

        // Click en el checkbox
        holder.cbCompletada.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCheckboxClick(tarea, holder.cbCompletada.isChecked());
            }
        });

        // Click en toda la tarjeta
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTareaClick(tarea);
            }
        });

        // Click en opciones
        holder.btnOpciones.setOnClickListener(v -> {
            if (listener != null) {
                listener.onOpcionesClick(tarea, v);
            }
        });
    }

    @Override
    public int getItemCount() {
        return tareas.size();
    }

    private String formatearFecha(String fecha) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM", new Locale("es", "ES"));
            Date date = inputFormat.parse(fecha);
            return outputFormat.format(date);
        } catch (Exception e) {
            return fecha;
        }
    }

    public void actualizarTareas(List<Tarea> nuevasTareas) {
        this.tareas = nuevasTareas;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CheckBox cbCompletada;
        TextView tvTitulo, tvDescripcion, tvCategoria, tvFechaVencimiento;
        View viewColorCategoria, viewBarraLateral;
        ImageButton btnOpciones;

        public ViewHolder(View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvFechaVencimiento = itemView.findViewById(R.id.tvFechaVencimiento);
            viewColorCategoria = itemView.findViewById(R.id.viewColorCategoria);
            viewBarraLateral = itemView.findViewById(R.id.viewBarraLateral);
        }
    }
}