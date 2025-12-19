package com.example.app_task_idat.ui.task;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.app_task_idat.data.model.Categoria;
import com.example.app_task_idat.data.repository.CategoriaRepository;

import java.util.List;


public class AddTaskButtonViewModel extends ViewModel {

    private CategoriaRepository categoriaRepository;
    private MutableLiveData<List<Categoria>> categorias = new MutableLiveData<>();
    private MutableLiveData<String> error = new MutableLiveData<>();

    public AddTaskButtonViewModel() {
        categoriaRepository = new CategoriaRepository();
    }

    public LiveData<List<Categoria>> getCategorias() {
        return categoriaRepository.categoriasLiveData;
    }

    public LiveData<String> getError() {
        return error;
    }

    // Llamar al repositorio para obtener las categorías por usuario
    public void cargarCategorias(String usuarioId) {
        categoriaRepository.obtenerCategorias(usuarioId);
    }



}