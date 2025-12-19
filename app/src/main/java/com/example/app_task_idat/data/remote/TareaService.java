package com.example.app_task_idat.data.remote;

import com.example.app_task_idat.data.model.Categoria;
import com.example.app_task_idat.data.model.Tarea;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface TareaService {
    @GET("/tareas/usuario/{usuarioId}")
    Call<List<Tarea>> obtenerTareas(@Path("usuarioId") String usuarioId);

    @POST("/tareas")
    Call<Tarea> crearTarea(@Body Tarea tarea);

    @PATCH("/tareas/{id}/toggle")
    Call<Tarea> toggleCompletada(@Path("id") Long id);
}
