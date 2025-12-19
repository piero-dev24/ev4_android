package com.example.app_task_idat.data.remote;



import com.example.app_task_idat.data.model.Usuario;

import retrofit2.Call;
import retrofit2.http.Body;

import retrofit2.http.POST;


public interface UsuarioService{

    @POST("/usuarios")
    Call<Usuario> crearUsuario(@Body Usuario usuario);


}
