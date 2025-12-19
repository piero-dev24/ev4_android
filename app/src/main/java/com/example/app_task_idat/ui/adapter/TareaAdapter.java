package com.example.app_task_idat.ui.adapter;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.app_task_idat.R;
import com.example.app_task_idat.data.model.Tarea;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.ViewHolder> {

    private List<Tarea> tareas = new ArrayList<>();
    private Context context;
    private OnTareaClickListener listener;
    private OnCompleteClickListener completeListener;  // NUEVO


    public interface OnTareaClickListener {
        void onTareaClick(Tarea tarea);
    }

    // NUEVO: Interface para el botón completar
    public interface OnCompleteClickListener {
        void onCompleteClick(Tarea tarea);
    }

    // Constructor actualizado
    public TareaAdapter(Context context, OnTareaClickListener listener, OnCompleteClickListener completeListener) {
        this.context = context;
        this.listener = listener;
        this.completeListener = completeListener;
    }

    public void setTareas(List<Tarea> tareas) {
        this.tareas = tareas != null ? tareas : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tarea, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Tarea tarea = tareas.get(position);
        holder.bind(tarea);
    }

    @Override
    public int getItemCount() {
        return tareas.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitulo, txtDescripcion, txtFechaVencimiento, txtFechaCreacion, badgeCompletada;
        MaterialButton btnCompletar;  // NUEVO

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
            txtDescripcion = itemView.findViewById(R.id.txtDescripcion);
            txtFechaVencimiento = itemView.findViewById(R.id.txtFechaVencimiento);
            txtFechaCreacion = itemView.findViewById(R.id.txtFechaCreacion);
            badgeCompletada = itemView.findViewById(R.id.badgeCompletada);
            btnCompletar = itemView.findViewById(R.id.btnCompletar);  // NUEVO
        }

        public void bind(Tarea tarea) {
            // Título
            txtTitulo.setText(tarea.getTitulo());

            // Descripción
            if (tarea.getDescripcion() != null && !tarea.getDescripcion().isEmpty()) {
                txtDescripcion.setVisibility(View.VISIBLE);
                txtDescripcion.setText(tarea.getDescripcion());
            } else {
                txtDescripcion.setVisibility(View.GONE);
            }

            // Fecha de vencimiento
            if (tarea.getFechaVencimiento() != null) {
                txtFechaVencimiento.setText("📅 Vence: " + formatearFechaVencimiento(tarea.getFechaVencimiento()));
            } else {
                txtFechaVencimiento.setText("📅 Sin fecha");
            }

            // Fecha de creación
            if (tarea.getFechaCreacion() != null) {
                txtFechaCreacion.setText("Creada: " + formatearFechaCreacion(tarea.getFechaCreacion()));
            } else {
                txtFechaCreacion.setVisibility(View.GONE);
            }

            // NUEVO: Lógica para mostrar/ocultar botón y badge según estado
            if (tarea.getCompletada() != null && tarea.getCompletada()) {
                // Si está completada: mostrar badge, ocultar botón
                badgeCompletada.setVisibility(View.VISIBLE);
                btnCompletar.setVisibility(View.GONE);

                // Tachar texto si está completada
                txtTitulo.setPaintFlags(txtTitulo.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
                txtDescripcion.setPaintFlags(txtDescripcion.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            } else {
                // Si NO está completada: mostrar botón, ocultar badge
                badgeCompletada.setVisibility(View.GONE);
                btnCompletar.setVisibility(View.VISIBLE);

                // Quitar tachado
                txtTitulo.setPaintFlags(txtTitulo.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
                txtDescripcion.setPaintFlags(txtDescripcion.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);

                // NUEVO: Configurar click del botón completar
                btnCompletar.setOnClickListener(v -> {
                    if (completeListener != null) {
                        completeListener.onCompleteClick(tarea);
                    }
                });
            }

            // Click en toda la tarjeta
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTareaClick(tarea);
                }
            });
        }

        // Formatear fecha de vencimiento (formato: yyyy-MM-dd)
        private String formatearFechaVencimiento(String fecha) {
            try {
                SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                Date date = inputFormat.parse(fecha);
                return outputFormat.format(date);
            } catch (Exception e) {
                return fecha;
            }
        }

        // Formatear fecha de creación (formato: yyyy-MM-ddTHH:mm:ss.SSSSSS)
        private String formatearFechaCreacion(String fecha) {
            try {
                // Intentar parsear el formato ISO con milisegundos
                SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
                SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

                // Cortar los microsegundos si existen
                String fechaLimpia = fecha.contains(".") ? fecha.substring(0, fecha.indexOf(".")) : fecha;

                Date date = inputFormat.parse(fechaLimpia);
                return outputFormat.format(date);
            } catch (Exception e) {
                // Si falla, intentar otro formato
                try {
                    SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    Date date = inputFormat.parse(fecha);
                    return outputFormat.format(date);
                } catch (Exception ex) {
                    return fecha;
                }
            }
        }
    }
}