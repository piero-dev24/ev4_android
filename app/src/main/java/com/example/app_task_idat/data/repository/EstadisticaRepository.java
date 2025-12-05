package com.example.app_task_idat.data.repository;

import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.example.app_task_idat.data.model.EstadisticaDTO;
import com.example.app_task_idat.data.remote.RetrofitClient;
import com.example.app_task_idat.util.Resource;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EstadisticaRepository {
    private static final String TAG = "EstadisticaRepository";

    public MutableLiveData<Resource<EstadisticaDTO>> obtenerEstadisticas(String usuarioId) {
        MutableLiveData<Resource<EstadisticaDTO>> data = new MutableLiveData<>();

        data.setValue(Resource.loading(null));

        Call<EstadisticaDTO> call = RetrofitClient.getApiService().obtenerEstadisticas(usuarioId);

        call.enqueue(new Callback<EstadisticaDTO>() {
            @Override
            public void onResponse(Call<EstadisticaDTO> call, Response<EstadisticaDTO> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.d(TAG, "Estadísticas obtenidas exitosamente");
                    data.setValue(Resource.success(response.body()));
                } else {
                    Log.e(TAG, "Error en respuesta: " + response.code());
                    data.setValue(Resource.error("Error al cargar estadísticas", null));
                }
            }

            @Override
            public void onFailure(Call<EstadisticaDTO> call, Throwable t) {
                Log.e(TAG, "Error de red: " + t.getMessage());
                data.setValue(Resource.error("Error de conexión: " + t.getMessage(), null));
            }
        });

        return data;
    }
}
