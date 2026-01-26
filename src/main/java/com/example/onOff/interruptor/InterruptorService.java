package com.example.onOff.interruptor;

import org.springframework.stereotype.Service;

@Service
public class InterruptorService {

    private final Interruptor interruptor = new Interruptor();

    public void encender(){

        if(!interruptor.isEstado())
            interruptor.encender();
    }

    public void apagar(){

        if(interruptor.isEstado())
            interruptor.apagar();
    }

    public String getEstado(){

        if(interruptor.isEstado())
            return "Encendido";
        else
            return "Apagado";
    }


    public void alternar(){

        if(interruptor.isEstado())
            interruptor.apagar();
        else
            interruptor.encender();
    }



}