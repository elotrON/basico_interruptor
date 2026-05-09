package com.example.onOff.interruptor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InterruptorController {

    private final InterruptorService interruptorService;

    public InterruptorController(InterruptorService interruptorService){
        this.interruptorService = interruptorService;
    }


    @GetMapping("/estado")
    public Interruptor leerEstado(){
        return(interruptorService.getEstado());
    }

    @PostMapping("/encender")
    public void encender(){
        interruptorService.encender();
    }


    @PostMapping("/apagar")
    public void apagar(){
        interruptorService.apagar();
    }

    @PostMapping("/alt")
    public void alternarValor(){
        interruptorService.alternar();
    }



}
