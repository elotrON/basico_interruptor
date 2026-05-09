package com.example.onOff.interruptor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TesterInterruptor {

    @Test
    void interruptorEmpiezaApagado() {
        Interruptor interruptor = new Interruptor();
        assertFalse(interruptor.isEstado());
    }


    @Test
    void encenderCambiaEstadoAEncendido() {
        Interruptor interruptor = new Interruptor();
        interruptor.encender();
        assertTrue(interruptor.isEstado());
    }

    @Test
    void apagarCambiaEstadoAApagado() {
        Interruptor interruptor = new Interruptor();
        interruptor.encender();
        interruptor.apagar();
        assertFalse(interruptor.isEstado());
    }

    @Test
    void alternarDosVecesVuelveAlEstadoInicial() {
        Interruptor interruptor = new Interruptor();
        interruptor.encender();
        interruptor.apagar();
        assertFalse(interruptor.isEstado());
    }


}
