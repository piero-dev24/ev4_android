package com.example.app_task_idat.data.repository;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.app_task_idat.data.model.EstadisticaDTO;
import com.example.app_task_idat.data.remote.RetrofitClient;
import com.example.app_task_idat.util.Resource;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EstadisticaRepository {
    private static final String TAG = "EstadisticaRepository";

    // CAMBIO 1: Mantener una única instancia del LiveData
    private MutableLiveData<Resource<EstadisticaDTO>> estadisticasLiveData;

    public LiveData<Resource<EstadisticaDTO>> obtenerEstadisticas(String usuarioId) {
        // CAMBIO 2: Crear el LiveData solo una vez
        if (estadisticasLiveData == null) {
            estadisticasLiveData = new MutableLiveData<>();
        }

        // CAMBIO 3: Siempre cargar datos frescos
        cargarEstadisticas(usuarioId);

        return estadisticasLiveData;
    }

    // CAMBIO 4: Método separado para hacer la llamada
    private void cargarEstadisticas(String usuarioId) {
        estadisticasLiveData.setValue(Resource.loading(null));

        Call<EstadisticaDTO> call = RetrofitClient.getApiService().obtenerEstadisticas(usuarioId);

        call.enqueue(new Callback<EstadisticaDTO>() {
            @Override
            public void onResponse(Call<EstadisticaDTO> call, Response<EstadisticaDTO> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.d(TAG, "Estadísticas obtenidas exitosamente");
                    estadisticasLiveData.postValue(Resource.success(response.body()));
                } else {
                    Log.e(TAG, "Error en respuesta: " + response.code());
                    estadisticasLiveData.postValue(Resource.error("Error al cargar estadísticas", null));
                }
            }

            @Override
            public void onFailure(Call<EstadisticaDTO> call, Throwable t) {
                Log.e(TAG, "Error de red: " + t.getMessage());
                estadisticasLiveData.postValue(Resource.error("Error de conexión: " + t.getMessage(), null));
            }
        });
    }
}