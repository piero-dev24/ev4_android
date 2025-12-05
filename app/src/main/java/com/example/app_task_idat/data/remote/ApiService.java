package com.example.app_task_idat.data.remote;

import com.example.app_task_idat.data.model.EstadisticaDTO;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiService {
    @GET("/estadisticas/usuario/{usuarioId}")
    Call<EstadisticaDTO> obtenerEstadisticas(@Path("usuarioId") String usuarioId);
}
