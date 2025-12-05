package com.example.app_task_idat.data.model;

public class ActividadDia {

    private String dia;
    private String fecha; // En Android usamos String para recibir la fecha
    private Long completadas;

    public ActividadDia(String dia, String fecha, Long completadas) {
        this.dia = dia;
        this.fecha = fecha;
        this.completadas = completadas;
    }

    public ActividadDia() {
    }

    // Getters y Setters
    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Long getCompletadas() {
        return completadas;
    }

    public void setCompletadas(Long completadas) {
        this.completadas = completadas;
    }
}
