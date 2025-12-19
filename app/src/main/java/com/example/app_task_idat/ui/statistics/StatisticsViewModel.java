package com.example.app_task_idat.ui.statistics;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.app_task_idat.data.model.EstadisticaDTO;
import com.example.app_task_idat.data.repository.EstadisticaRepository;
import com.example.app_task_idat.util.Resource;

public class StatisticsViewModel extends ViewModel {
    private EstadisticaRepository repository;
    private MutableLiveData<Resource<EstadisticaDTO>> estadisticas;
    private String currentUsuarioId;

    public StatisticsViewModel() {
        repository = new EstadisticaRepository();
        estadisticas = new MutableLiveData<>();
    }

    public LiveData<Resource<EstadisticaDTO>> getEstadisticas(String usuarioId) {
        currentUsuarioId = usuarioId;
        cargarEstadisticas(usuarioId);
        return estadisticas;
    }

    public void recargar(String usuarioId) {
        currentUsuarioId = usuarioId;
        cargarEstadisticas(usuarioId);
    }

    private void cargarEstadisticas(String usuarioId) {
        // Indicar que está cargando
        estadisticas.setValue(Resource.loading(null));

        // Obtener las estadísticas del repositorio
        LiveData<Resource<EstadisticaDTO>> nuevoLiveData = repository.obtenerEstadisticas(usuarioId);

        // Observar el resultado y actualizarlo en nuestro MutableLiveData
        nuevoLiveData.observeForever(resource -> {
            estadisticas.postValue(resource);
        });
    }
}