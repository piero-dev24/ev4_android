package com.example.app_task_idat.ui.categorias;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.app_task_idat.data.model.Categoria;
import com.example.app_task_idat.data.repository.CategoriaRepository;

import java.util.List;

public class CategoriasViewModel extends ViewModel {

    private CategoriaRepository categoriaRepository;

    public LiveData<List<Categoria>> categorias;
    public LiveData<Categoria> categoriaCreada;

    public LiveData<String> error;

    public CategoriasViewModel() {
        categoriaRepository = new CategoriaRepository();
        categorias = categoriaRepository.categoriasLiveData;
        categoriaCreada = categoriaRepository.categoriaCreadaLiveData;

        error = categoriaRepository.errorLiveData;
    }

    public void cargarCategorias(String usuarioId) {
        categoriaRepository.obtenerCategorias(usuarioId);
    }

    public void crearCategoria(Categoria categoria) {
        categoriaRepository.crearCategoria(categoria);
    }


}