package com.example.app_task_idat.data.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.app_task_idat.data.model.Tarea;
import com.example.app_task_idat.data.remote.RetrofitClient;
import com.example.app_task_idat.data.remote.TareaService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TareaRepository {

    private TareaService apiService = RetrofitClient.getClient().create(TareaService.class);

    public MutableLiveData<List<Tarea>> tareasLiveData = new MutableLiveData<>();
    public MutableLiveData<Tarea> tareaCreadaLiveData = new MutableLiveData<>();
    public MutableLiveData<Tarea> tareaCompletadaLiveData = new MutableLiveData<>(); // NUEVO
    public MutableLiveData<String> errorLiveData = new MutableLiveData<>();

    public void obtenerTareas(String usuarioId) {
        apiService.obtenerTareas(usuarioId)
                .enqueue(new Callback<List<Tarea>>() {
                    @Override
                    public void onResponse(Call<List<Tarea>> call, Response<List<Tarea>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            tareasLiveData.setValue(response.body());
                        } else {
                            errorLiveData.setValue("Error al obtener tareas: " + response.message());
                        }
                    }

                    @Override
                    public void onFailure(Call<List<Tarea>> call, Throwable t) {
                        errorLiveData.setValue("Error de conexión: " + t.getMessage());
                    }
                });
    }

    public void crearTarea(Tarea tarea) {
        apiService.crearTarea(tarea)
                .enqueue(new Callback<Tarea>() {
                    @Override
                    public void onResponse(Call<Tarea> call, Response<Tarea> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            tareaCreadaLiveData.setValue(response.body());
                        } else {
                            errorLiveData.setValue("Error al crear tarea: " + response.message());
                        }
                    }

                    @Override
                    public void onFailure(Call<Tarea> call, Throwable t) {
                        errorLiveData.setValue("Error de conexión: " + t.getMessage());
                    }
                });
    }

    public void toggleCompletada(Long tareaId) {
        apiService.toggleCompletada(tareaId)
                .enqueue(new Callback<Tarea>() {
                    @Override
                    public void onResponse(Call<Tarea> call, Response<Tarea> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            tareaCompletadaLiveData.setValue(response.body());
                        } else {
                            errorLiveData.setValue("Error al completar tarea: " + response.message());
                        }
                    }

                    @Override
                    public void onFailure(Call<Tarea> call, Throwable t) {
                        errorLiveData.setValue("Error de conexión: " + t.getMessage());
                    }
                });
    }

    public void resetearEstadoCreacion() {
        tareaCreadaLiveData.setValue(null);
    }


    public void resetearEstadoCompletada() {
        tareaCompletadaLiveData.setValue(null);
    }
}