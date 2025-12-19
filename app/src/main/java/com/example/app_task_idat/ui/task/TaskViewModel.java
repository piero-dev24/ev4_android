package com.example.app_task_idat.ui.task;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.app_task_idat.data.model.Tarea;
import com.example.app_task_idat.data.repository.TareaRepository;

import java.util.List;


public class TaskViewModel extends ViewModel {

    private TareaRepository tareaRepository;
    public LiveData<Tarea> tareaCreada;
    public MutableLiveData<Tarea> tareaCompletada;
    public LiveData<List<Tarea>> tareas;
    public LiveData<String> error;

    public TaskViewModel() {
        tareaRepository = new TareaRepository();
        tareas = tareaRepository.tareasLiveData;
        tareaCreada = tareaRepository.tareaCreadaLiveData;
        tareaCompletada = tareaRepository.tareaCompletadaLiveData;
        error = tareaRepository.errorLiveData;
    }

    public void resetearEstadoCreacion() {
        tareaRepository.resetearEstadoCreacion();
    }

    public void crearTarea(Tarea tarea) {
        tareaRepository.crearTarea(tarea);
    }

    public void cargarTareas(String usuarioId) {
        tareaRepository.obtenerTareas(usuarioId);
    }


    public void completarTarea(Long tareaId) {
        tareaRepository.toggleCompletada(tareaId);
    }

    public void resetearEstadoCompletada() {
        tareaRepository.resetearEstadoCompletada();
    }
}