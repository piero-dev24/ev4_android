package com.example.app_task_idat.ui.statistics;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.app_task_idat.data.model.ActividadDia;
import com.example.app_task_idat.data.model.EstadisticaCategoria;
import com.example.app_task_idat.data.model.EstadisticaDTO;
import com.example.app_task_idat.data.repository.EstadisticaRepository;
import com.example.app_task_idat.util.Resource;

import java.util.ArrayList;
import java.util.List;

public class StatisticsViewModel extends ViewModel {
    private EstadisticaRepository repository;
    private MutableLiveData<Resource<EstadisticaDTO>> estadisticas;

    public StatisticsViewModel() {
        repository = new EstadisticaRepository();
    }

    public LiveData<Resource<EstadisticaDTO>> getEstadisticas(String usuarioId) {

        if (estadisticas == null) {
            estadisticas = repository.obtenerEstadisticas(usuarioId);
        }

        return estadisticas;
    }

    public void recargar(String usuarioId) {
        estadisticas = repository.obtenerEstadisticas(usuarioId);
    }
}