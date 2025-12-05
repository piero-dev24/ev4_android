package com.example.app_task_idat.data.model;

import java.util.List;

public class EstadisticaDTO {
    private Integer totalTareas;
    private Long completadas;
    private Long pendientes;
    private List<EstadisticaCategoria> categorias;
    private List<ActividadDia> actividadSemanal;

    // Constructor vacío (necesario para Gson/Jackson)
    public EstadisticaDTO() {
    }

    // Getters y Setters
    public Integer getTotalTareas() {
        return totalTareas;
    }

    public void setTotalTareas(Integer totalTareas) {
        this.totalTareas = totalTareas;
    }

    public Long getCompletadas() {
        return completadas;
    }

    public void setCompletadas(Long completadas) {
        this.completadas = completadas;
    }

    public Long getPendientes() {
        return pendientes;
    }

    public void setPendientes(Long pendientes) {
        this.pendientes = pendientes;
    }

    public List<EstadisticaCategoria> getCategorias() {
        return categorias;
    }

    public void setCategorias(List<EstadisticaCategoria> categorias) {
        this.categorias = categorias;
    }

    public List<ActividadDia> getActividadSemanal() {
        return actividadSemanal;
    }

    public void setActividadSemanal(List<ActividadDia> actividadSemanal) {
        this.actividadSemanal = actividadSemanal;
    }


}
