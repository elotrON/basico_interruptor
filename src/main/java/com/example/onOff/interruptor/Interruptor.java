package com.example.onOff.interruptor;

public class Interruptor {
    private boolean estado;
    private int orden = 4;
    String descripcion = "Esto es un interruptor";

    public boolean isEstado() {
        return estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void encender() {
        estado = true;
    }

    public void apagar() {
        estado = false;
    }

    public int getOrden() {
        return orden;
    }
}