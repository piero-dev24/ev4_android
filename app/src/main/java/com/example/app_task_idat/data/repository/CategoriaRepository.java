package com.example.app_task_idat.data.repository;



import androidx.lifecycle.MutableLiveData;

import com.example.app_task_idat.data.model.Categoria;
import com.example.app_task_idat.data.remote.CategoriaService;
import com.example.app_task_idat.data.remote.RetrofitClient;

import java.util.List;
import retrofit2.Callback;

import retrofit2.Call;
import retrofit2.Response;

public class CategoriaRepository {

    private CategoriaService apiService = RetrofitClient.getClient().create(CategoriaService.class);
    public MutableLiveData<Categoria> categoriaCreadaLiveData = new MutableLiveData<>();

    public MutableLiveData<List<Categoria>> categoriasLiveData = new MutableLiveData<>();
    public MutableLiveData<String> errorLiveData = new MutableLiveData<>();

    public void obtenerCategorias(String usuarioId) {
        apiService.obtenerCategoriasPorUsuario(usuarioId)
                .enqueue(new Callback<List<Categoria>>() {
                    @Override
                    public void onResponse(Call<List<Categoria>> call, Response<List<Categoria>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            categoriasLiveData.setValue(response.body());
                        } else {
                            errorLiveData.setValue("Error al obtener categorías: " + response.message());
                        }
                    }

                    @Override
                    public void onFailure(Call<List<Categoria>> call, Throwable t) {
                        errorLiveData.setValue("Error de conexión: " + t.getMessage());
                    }
                });
    }
    // Crear categoría
    public void crearCategoria(Categoria categoria) {
        apiService.crearCategoria(categoria)
                .enqueue(new Callback<Categoria>() {
                    @Override
                    public void onResponse(Call<Categoria> call, Response<Categoria> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            categoriaCreadaLiveData.setValue(response.body());
                        } else {
                            errorLiveData.setValue("Error al crear categoría: " + response.message());
                        }
                    }

                    @Override
                    public void onFailure(Call<Categoria> call, Throwable t) {
                        errorLiveData.setValue("Error de conexión: " + t.getMessage());
                    }
                });
    }
}
