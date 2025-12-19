package com.example.app_task_idat.ui.statistics;

import androidx.lifecycle.ViewModelProvider;

import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.app_task_idat.R;
import com.example.app_task_idat.data.model.ActividadDia;
import com.example.app_task_idat.data.model.EstadisticaDTO;
import com.example.app_task_idat.ui.adapter.CategoriaEstadisticaAdapter;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;
import java.util.List;
public class StatisticsFragment extends Fragment {

    private StatisticsViewModel mViewModel;
    private RecyclerView rvCategorias;
    private CategoriaEstadisticaAdapter adapter;

    private TextView tvCompletadas, tvPendientes, tvProgressText;
    private BarChart barChart;
    private ProgressBar progressBarLoading;

    private  String usuarioId;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_statistics, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {


        super.onViewCreated(view, savedInstanceState);

        mViewModel = new ViewModelProvider(this).get(StatisticsViewModel.class);
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser != null) {
            usuarioId = currentUser.getUid();
            observarDatos(usuarioId);
        } else {
            Toast.makeText(getContext(), "Usuario no autenticado", Toast.LENGTH_SHORT).show();
        }
        initViews(view);
    }

    private void initViews(View view) {
        // RecyclerView
        rvCategorias = view.findViewById(R.id.rvCategorias);
        if (rvCategorias != null) {
            rvCategorias.setLayoutManager(new LinearLayoutManager(getContext()));
            adapter = new CategoriaEstadisticaAdapter(getContext(), new ArrayList<>());
            rvCategorias.setAdapter(adapter);
        }


        tvCompletadas = view.findViewById(R.id.tvCompletadas);
        tvPendientes = view.findViewById(R.id.tvPendientes);
        tvProgressText = view.findViewById(R.id.tvProgressText);


        barChart = view.findViewById(R.id.barChart);

    }

    private void observarDatos(String usuarioId) {
        mViewModel.getEstadisticas( usuarioId).observe(getViewLifecycleOwner(), resource -> {

            if (resource == null) return;

            switch (resource.getStatus()) {

                case LOADING:
                    showLoading(true);
                    break;

                case SUCCESS:
                    showLoading(false);
                    EstadisticaDTO dto = resource.getData();
                    if (dto != null) {
                        actualizarUI(dto);
                    }
                    break;

                case ERROR:
                    showLoading(false);
                    Toast.makeText(getContext(), "Error: " + resource.getMessage(), Toast.LENGTH_SHORT).show();
                    break;
            }
        });
    }

    private void showLoading(boolean show) {
        if (progressBarLoading != null) {
            progressBarLoading.setVisibility(show ? View.VISIBLE : View.GONE);
        }
    }

    private void actualizarUI(EstadisticaDTO dto) {
        // Totales
        if (tvCompletadas != null) {
            tvCompletadas.setText(String.valueOf(dto.getCompletadas()));
        }

        if (tvPendientes != null) {
            tvPendientes.setText(String.valueOf(dto.getPendientes()));
        }

        // Texto de progreso
        if (tvProgressText != null) {
            tvProgressText.setText(dto.getCompletadas() + " de " + dto.getTotalTareas() + " tareas realizadas");
        }


        // Actualizar categorías
        if (dto.getCategorias() != null && adapter != null) {
            adapter.updateData(dto.getCategorias());
        }

        // Mostrar gráfico de actividad semanal
        if (dto.getActividadSemanal() != null && !dto.getActividadSemanal().isEmpty() && barChart != null) {
            mostrarActividadSemanal(dto.getActividadSemanal());
        }
    }

    private void mostrarActividadSemanal(List<ActividadDia> actividad) {
        // Datos para el gráfico
        ArrayList<BarEntry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();

        for (int i = 0; i < actividad.size(); i++) {
            ActividadDia dia = actividad.get(i);
            entries.add(new BarEntry(i, dia.getCompletadas()));
            labels.add(dia.getDia());
        }

        // Crear dataset
        BarDataSet dataSet = new BarDataSet(entries, "Tareas Completadas");

        // Colores del gradiente turquesa
        int startColor = Color.parseColor("#1abc9c");
        int endColor = Color.parseColor("#16a085");
        dataSet.setGradientColor(startColor, endColor);

        // Estilo de valores
        dataSet.setValueTextColor(Color.parseColor("#666666"));
        dataSet.setValueTextSize(11f);


        //formateo sin decimales
        ValueFormatter integerFormatter = new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                return String.valueOf((int) value);
            }
        };
        dataSet.setValueFormatter(integerFormatter);


        // Crear BarData
        BarData barData = new BarData(dataSet);
        barData.setBarWidth(0.7f);

        // Configurar el gráfico
        barChart.setData(barData);
        barChart.getDescription().setEnabled(false);
        barChart.getLegend().setEnabled(false);
        barChart.setDrawGridBackground(false);
        barChart.setDrawBarShadow(false);
        barChart.setFitBars(true);
        barChart.animateY(1000);
        barChart.setTouchEnabled(false);

        // Configurar eje X
        XAxis xAxis = barChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setTextColor(Color.parseColor("#666666"));
        xAxis.setTextSize(11f);

        // Configurar eje Y izquierdo
        YAxis leftAxis = barChart.getAxisLeft();
        leftAxis.setDrawGridLines(false);
        leftAxis.setGranularity(1f);
        leftAxis.setAxisMinimum(0f);
        leftAxis.setTextColor(Color.parseColor("#666666"));
        leftAxis.setTextSize(10f);

        // Deshabilitar eje Y derecho
        barChart.getAxisRight().setEnabled(false);

        // Refrescar el gráfico
        barChart.invalidate();
    }
    @Override
    public void onResume() {
        super.onResume();
        // Cada vez que vuelves a este Fragment, recarga las estadísticas
        if (usuarioId != null && mViewModel != null) {
            mViewModel.recargar(usuarioId);
        }
    }
}