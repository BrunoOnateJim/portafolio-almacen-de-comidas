package io.github.brunoonatejim.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class SemanaTest {
    
    @Test 
    void agregarDiaConDiaNull(){
        LocalDate fecha = LocalDate.of(2026,11,30);
        Semana semana =  new Semana(fecha);
        assertThrows(IllegalArgumentException.class, () -> semana.agregarDia(null));
    }

    @Test 
    void agregarDiaQueNoPertenezcaALaSemana(){
        LocalDate fechaInicial = LocalDate.of(2026,11,30);
        LocalDate fechaNoPertenece = LocalDate.of(2026, 11, 29);
        Dia dia = new Dia(fechaNoPertenece);
        Semana semana = new Semana(fechaInicial);
        assertThrows(IllegalArgumentException.class, () -> semana.agregarDia(dia));
    }

    @Test 
    void agregarDiaQueYaEsteOcupado(){
        LocalDate fechaInicial = LocalDate.of(2026,11,30);
        LocalDate fechaMiercoles = LocalDate.of(2026, 12, 2);
        Semana semana = new Semana(fechaInicial);
        Dia diaAgregado = new Dia(fechaMiercoles);
        Dia diaMiercolesSegundo = new Dia(fechaMiercoles);
        semana.agregarDia(diaAgregado);
        assertThrows(IllegalArgumentException.class,  () -> semana.agregarDia(diaMiercolesSegundo));
    }

    @Test 
    void agregarDiaCasoNormal(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        LocalDate fecha = LocalDate.of(2026,11,30);
        Dia dia = new Dia(fecha);
        dia.agregarComida(comida1);
        dia.agregarComida(comida2);
        Semana semana = new Semana(fecha);
        semana.agregarDia(dia);
        assertEquals(800, semana.calcularCaloriasTotales());
    }

    @Test 
    void agregarDiaVacio(){
        LocalDate fecha = LocalDate.of(2026,11,30);
        Dia dia = new Dia(fecha);
        Semana semana = new Semana(fecha);
        semana.agregarDia(dia);
        assertEquals(0, semana.calcularCaloriasTotales());
    }

    @Test
    void agregarDomingo(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        LocalDate fecha = LocalDate.of(2026,12,6);
        LocalDate fechaInicio = LocalDate.of(2026,11,30);
        Dia dia = new Dia(fecha);
        dia.agregarComida(comida1);
        dia.agregarComida(comida2);
        Semana semana = new Semana(fechaInicio);
        semana.agregarDia(dia);
        assertEquals(800, semana.calcularCaloriasTotales());
    }

    @Test 
    void agregarDiaLunesDeSigSemana(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        LocalDate fecha = LocalDate.of(2026,12,7);
        LocalDate fechaInicio = LocalDate.of(2026,11,30);
        Dia dia = new Dia(fecha);
        dia.agregarComida(comida1);
        dia.agregarComida(comida2);
        Semana semana = new Semana(fechaInicio);
        assertThrows(IllegalArgumentException.class, () -> semana.agregarDia(dia));
    }

}
