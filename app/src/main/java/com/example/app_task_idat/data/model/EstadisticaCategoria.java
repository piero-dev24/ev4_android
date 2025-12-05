package com.example.app_task_idat.data.model;

public class EstadisticaCategoria {
    private String nombre;
    private String color;
    private Integer total;
    private Long completadas;

    public EstadisticaCategoria() {
    }

    public EstadisticaCategoria(String nombre, String color, Integer total, Long completadas) {
        this.nombre = nombre;
        this.color = color;
        this.total = total;
        this.completadas = completadas;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Long getCompletadas() {
        return completadas;
    }

    public void setCompletadas(Long completadas) {
        this.completadas = completadas;
    }
}
