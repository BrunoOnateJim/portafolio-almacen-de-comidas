package io.github.brunoonatejim.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class DiaTest {
    
    @Test
    void constructorFechaCorrecta(){
        LocalDate fecha = LocalDate.of(2026,12,5);
        Dia dia = new Dia(fecha);
        assertEquals(fecha, dia.getFecha());
    }

    @Test 
    void constructorFechaNull(){
        assertThrows(IllegalArgumentException.class, () -> new Dia(null));
    }

    @Test 
    void calcularCaloriasTotales(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        LocalDate fecha = LocalDate.of(2026,12,5);
        Dia dia = new Dia(fecha);
        dia.agregarComida(comida1);
        dia.agregarComida(comida2);
    
        assertEquals(800, dia.calcularCaloriasTotales());
    }

     @Test 
    void calcularCaloriasTotalesConDiasSinComidas(){
        LocalDate fecha = LocalDate.of(2026,12,5);
        Dia dia = new Dia(fecha);
    
        assertEquals(0, dia.calcularCaloriasTotales());
    }

    @Test 
    void contarMacrosGrasasCasoNormal(){
        Comida comida1 = new Comida("Carne molida", 0, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 0, 50.4f, 30.7f, 15.9f);
        LocalDate fecha = LocalDate.of(2026,12,5);
        Dia dia = new Dia(fecha);
        dia.agregarComida(comida1);
        dia.agregarComida(comida2);
        assertEquals(51.0f, dia.contarMacros(CriterioSuma.GRASAS), 0.001f);
    }

     @Test 
    void contarMacrosGrasasCasoNulo(){
        Comida comida1 = new Comida("Carne molida", 0, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 0, 50.4f, 30.7f, 15.9f);
        LocalDate fecha = LocalDate.of(2026,12,5);
        Dia dia = new Dia(fecha);
        dia.agregarComida(comida1);
        dia.agregarComida(comida2);
        assertThrows(IllegalArgumentException.class, () -> dia.contarMacros(null));
    }

    @Test 
    void agregarComidaNull(){
        LocalDate fecha = LocalDate.of(2026,12,5);
        Dia dia = new Dia(fecha);
        assertThrows(IllegalArgumentException.class, () -> dia.agregarComida(null));
    }
}
