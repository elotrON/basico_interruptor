package com.example.onOff.interruptor;

public class Interruptor {
    private boolean estado;

    public boolean isEstado() {
        return estado;
    }

    public void encender() {
        estado = true;
    }

    public void apagar() {
        estado = false;
    }

}