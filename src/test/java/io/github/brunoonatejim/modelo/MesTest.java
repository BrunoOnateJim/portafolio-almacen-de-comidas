package io.github.brunoonatejim.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MesTest {
    @Test 
    void agregarSemanaNull(){
        LocalDate feInMes = LocalDate.of(2026,12,1);
        Mes mes = new Mes(feInMes);
        assertThrows(IllegalArgumentException.class, () -> mes.agregarSemana(null));
    }

    @Test 
    void agregarSemanaRepetida(){
        LocalDate feInMes = LocalDate.of(2026,12,1);
        LocalDate feInSem = LocalDate.of(2026,11,30);
        Mes mes = new Mes(feInMes);
        Semana semana = new Semana(feInSem);
        Semana semRep = new Semana(feInSem);
        mes.agregarSemana(semana);
        assertThrows(IllegalArgumentException.class, () -> mes.agregarSemana(semRep));
    }

    @Test 
    void agregarSemanaQueNoPerteneceAlMesInicioMes(){
        LocalDate feInMes = LocalDate.of(2026,12,1);
        LocalDate feInSem = LocalDate.of(2026,11,23);
        Mes mes = new Mes(feInMes);
        Semana semana = new Semana(feInSem);
        assertThrows(IllegalArgumentException.class, () -> mes.agregarSemana(semana));
    }

    @Test   
    void agregarSemanaQueNoPerteneceAlMesFinalMes(){
        LocalDate feInMes = LocalDate.of(2026,12,1);
        LocalDate feInSem = LocalDate.of(2027,1,4);
        Mes mes = new Mes(feInMes);
        Semana semana = new Semana(feInSem);
        assertThrows(IllegalArgumentException.class, () -> mes.agregarSemana(semana));
    }

    @Test   
    void agregarSemanaQueSiPerteneceInicioDeMes(){
        LocalDate feInMes = LocalDate.of(2026,12,1);
        LocalDate feInSem = LocalDate.of(2026,11,30);
        Mes mes = new Mes(feInMes);
        Semana semana = new Semana(feInSem);
        Dia dia = new Dia(LocalDate.of(2026, 12, 1));
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        dia.agregarComida(comida1);
        semana.agregarDia(dia);
        mes.agregarSemana(semana);
        assertEquals(500, mes.calcularCaloriasTotales());
    }

    @Test   
    void agregarSemanaQueSiPerteneceFinalDeMes(){
        LocalDate feInMes = LocalDate.of(2026,12,1);
        LocalDate feInSem = LocalDate.of(2026,12,28);
        Mes mes = new Mes(feInMes);
        Semana semana = new Semana(feInSem);
        Dia dia = new Dia(LocalDate.of(2026, 12, 31));
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        dia.agregarComida(comida1);
        semana.agregarDia(dia);
        mes.agregarSemana(semana);
        assertEquals(500, mes.calcularCaloriasTotales());
    }

    @Test 
    void calcularCaloriasMesNoviembreSemanaCompartidaConDiciembre(){
        LocalDate feInMesDic = LocalDate.of(2026,12,1);
        LocalDate feInMesNov = LocalDate.of(2026,11,1);
        LocalDate feInSem = LocalDate.of(2026,11,30);
        Dia diaDic = new Dia(LocalDate.of(2026, 12, 1));
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        diaDic.agregarComida(comida1);
        Dia diaNov = new Dia(LocalDate.of(2026, 11, 30));
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        diaNov.agregarComida(comida2);
        Mes mesNov = new Mes(feInMesNov);
        Mes mesDic = new Mes(feInMesDic);
        Semana semana = new Semana(feInSem);
        semana.agregarDia(diaNov);
        semana.agregarDia(diaDic);
        mesNov.agregarSemana(semana);
        mesDic.agregarSemana(semana);
        assertEquals(300, mesNov.calcularCaloriasTotales());
    }

    @Test 
    void calcularCaloriasMesDiciembreSemanaCompartidaConNoviembre(){
        LocalDate feInMesDic = LocalDate.of(2026,12,1);
        LocalDate feInMesNov = LocalDate.of(2026,11,1);
        LocalDate feInSem = LocalDate.of(2026,11,30);
        Dia diaDic = new Dia(LocalDate.of(2026, 12, 1));
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        diaDic.agregarComida(comida1);
        Dia diaNov = new Dia(LocalDate.of(2026, 11, 30));
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        diaNov.agregarComida(comida2);
        Mes mesNov = new Mes(feInMesNov);
        Mes mesDic = new Mes(feInMesDic);
        Semana semana = new Semana(feInSem);
        semana.agregarDia(diaNov);
        semana.agregarDia(diaDic);
        mesNov.agregarSemana(semana);
        mesDic.agregarSemana(semana);
        assertEquals(500, mesDic.calcularCaloriasTotales());
    }

    @Test 
    void buscarSiSemanaExisteFechaNull(){
        Mes mes = new Mes(LocalDate.of(2026,12,1));
        assertThrows(IllegalArgumentException.class, () -> mes.buscarSiSemanaExiste(null));
    }

    @Test 
    void buscarSiSemanaExisteFechaNoExiste(){
        LocalDate feInMes = LocalDate.of(2026,12,1);
        LocalDate feInSem = LocalDate.of(2026,11,30);
        Mes mes = new Mes(feInMes);
        Semana semana = new Semana(feInSem);
        mes.agregarSemana(semana);
        assertFalse(mes.buscarSiSemanaExiste(LocalDate.of(2026,12,7)));
    }

    @Test 
    void buscarSiSemanaExisteFechaExiste(){
        LocalDate feInMes = LocalDate.of(2026,12,1);
        LocalDate feInSem = LocalDate.of(2026,11,30);
        Mes mes = new Mes(feInMes);
        Semana semana = new Semana(feInSem);
        mes.agregarSemana(semana);
        assertTrue(mes.buscarSiSemanaExiste(feInSem));
    }

    @Test
    void getSemanasDevuelveEnOrdenCronologico() {
        Mes mes = new Mes(LocalDate.of(2026, 12, 1));
        Semana semanaDic = new Semana(LocalDate.of(2026, 12, 7));
        Semana semanaNov = new Semana(LocalDate.of(2026, 11, 30));

        mes.agregarSemana(semanaDic);
        mes.agregarSemana(semanaNov);
        List<LocalDate> fechasResult = new ArrayList<>();
        for(Semana semana: mes.getSemanas()){
             fechasResult.add(semana.getFechaInicial());
        }
        assertEquals(
                List.of(LocalDate.of(2026, 11, 30), LocalDate.of(2026, 12, 7)), fechasResult);
    }
}   

