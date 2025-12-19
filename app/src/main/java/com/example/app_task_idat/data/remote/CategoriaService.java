package com.example.app_task_idat.data.remote;

import com.example.app_task_idat.data.model.Categoria;


import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface CategoriaService {
    @GET("/categorias/usuario/{usuarioId}")
    Call<List<Categoria>> obtenerCategoriasPorUsuario(@Path("usuarioId") String usuarioId);
    @POST("/categorias")
    Call<Categoria> crearCategoria(@Body Categoria categoria);


}
