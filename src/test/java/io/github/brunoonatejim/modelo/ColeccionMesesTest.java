package io.github.brunoonatejim.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;


public class ColeccionMesesTest {
    @Test 
    void agregarMesNull(){
        assertThrows(IllegalArgumentException.class, () -> new ColeccionMeses().agregarMes(null));
    }

    @Test 
    void agregarMesRepetido(){
        LocalDate feInMes = LocalDate.of(2026,12,1);
        Mes mes = new Mes(feInMes);
        Mes mesRep = new Mes(feInMes);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarMes(mes);
        assertThrows(IllegalArgumentException.class, () -> colMeses.agregarMes(mesRep));
    }

    @Test
    void agregarMesCorrectamente()throws MesInexistenteException{
        LocalDate feInMes = LocalDate.of(2026, 12, 1);
        Mes mes = new Mes(feInMes);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarMes(mes);
        assertEquals(mes, colMeses.buscarMes(YearMonth.from(feInMes)));
    }

    @Test 
    void buscarMesClavenull(){
        assertThrows(IllegalArgumentException.class, () -> new ColeccionMeses().buscarMes(null));
    }

    @Test 
    void buscarMesInexistente(){
        LocalDate feInMes = LocalDate.of(2026,12,1);
        LocalDate feMesBus = LocalDate.of(2026,11,1);
        Mes mes = new Mes(feInMes);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarMes(mes);
        assertThrows(MesInexistenteException.class, () -> colMeses.buscarMes(YearMonth.from(feMesBus)));
    }

    @Test 
    void buscarMesExistente()throws MesInexistenteException{
        LocalDate feInMesDic = LocalDate.of(2026,12,1);
        LocalDate feInMesNov = LocalDate.of(2026,11,1);
        Mes mesDic = new Mes(feInMesDic);
        Mes mesNov = new Mes(feInMesNov);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarMes(mesDic);
        colMeses.agregarMes(mesNov);
        Mes mes = colMeses.buscarMes(YearMonth.from(feInMesNov));
        assertEquals(mesNov, mes);
    }

    @Test
    void obtenerColDiasConSemanaCompartidaNoDuplicaDias(){
        LocalDate feInNov = LocalDate.of(2026,11,1);
        LocalDate feInDic = LocalDate.of(2026,12,1);
        LocalDate feInSemComp = LocalDate.of(2026,11,30);
        LocalDate feInSemNov = LocalDate.of(2026,11,23);
        LocalDate feInSemDic = LocalDate.of(2026,12,28);
        Semana semanaComp = new Semana(feInSemComp);
        Dia diaSemCompNov = new Dia(LocalDate.of(2026, 11, 30));
        Dia diaSemCompDic = new Dia(LocalDate.of(2026, 12,1));
        semanaComp.agregarDia(diaSemCompNov);
        semanaComp.agregarDia(diaSemCompDic);
        Semana semanaNov = new Semana(feInSemNov);
        Dia diaSemNov = new Dia(LocalDate.of(2026, 11, 23));
        semanaNov.agregarDia(diaSemNov);
        Semana semanaDic = new Semana(feInSemDic);
        Dia diaSemDic = new Dia(LocalDate.of(2026, 12, 31));
        semanaDic.agregarDia(diaSemDic);
        Mes mesNov = new Mes(feInNov);
        mesNov.agregarSemana(semanaNov);
        mesNov.agregarSemana(semanaComp);
        Mes mesDic = new Mes(feInDic);
        mesDic.agregarSemana(semanaDic);
        mesDic.agregarSemana(semanaComp);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarMes(mesNov);
        colMeses.agregarMes(mesDic);
        List<Dia> colDias = List.of(diaSemNov, diaSemCompNov, diaSemCompDic, diaSemDic);
        assertEquals(colDias, colMeses.obtenerColDias());
    }

    @Test 
    void obtenerColDiasVacia(){
        ColeccionMeses colMeses = new ColeccionMeses();
        List<Dia> colDias = List.of();
        assertEquals(colDias, colMeses.obtenerColDias());
    }

    @Test 
    void obtenerColComidasVacia(){
        ColeccionMeses colMeses = new ColeccionMeses();
        List<Comida> colComidas = List.of();
        assertEquals(colComidas, colMeses.obtenerColComidas());
    }

    @Test 
    void obtenerColComidasConSemanaCompartidaNoDuplicaComidas(){
        LocalDate feInNov = LocalDate.of(2026,11,1);
        LocalDate feInDic = LocalDate.of(2026,12,1);
        LocalDate feInSemComp = LocalDate.of(2026,11,30);
        LocalDate feInSemNov = LocalDate.of(2026,11,23);
        LocalDate feInSemDic = LocalDate.of(2026,12,28);
        Comida comidaSemCompNov = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comidaSemCompDic = new Comida("Tacos", 300, 30.0f, 10.0f, 5.0f);
        Comida comidaSemNov = new Comida("Ensalada", 200, 10.0f, 5.0f, 2.0f);
        Comida comidaSemDic = new Comida("Pizza", 800, 60.0f, 30.0f, 20.0f);
        Semana semanaComp = new Semana(feInSemComp);
        Dia diaSemCompNov = new Dia(LocalDate.of(2026, 11, 30));
        Dia diaSemCompDic = new Dia(LocalDate.of(2026, 12,1));
        diaSemCompNov.agregarComida(comidaSemCompNov);
        diaSemCompDic.agregarComida(comidaSemCompDic);
        semanaComp.agregarDia(diaSemCompNov);
        semanaComp.agregarDia(diaSemCompDic);
        Semana semanaNov = new Semana(feInSemNov);
        Dia diaSemNov = new Dia(LocalDate.of(2026, 11, 23));
        diaSemNov.agregarComida(comidaSemNov);
        semanaNov.agregarDia(diaSemNov);
        Semana semanaDic = new Semana(feInSemDic);
        Dia diaSemDic = new Dia(LocalDate.of(2026, 12, 31));
        diaSemDic.agregarComida(comidaSemDic);
        semanaDic.agregarDia(diaSemDic);
        Mes mesNov = new Mes(feInNov);
        mesNov.agregarSemana(semanaNov);
        mesNov.agregarSemana(semanaComp);
        Mes mesDic = new Mes(feInDic);
        mesDic.agregarSemana(semanaDic);
        mesDic.agregarSemana(semanaComp);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarMes(mesNov);
        colMeses.agregarMes(mesDic);
        List<Comida> colComidas = List.of(comidaSemNov, comidaSemCompNov, comidaSemCompDic, comidaSemDic);
        assertEquals(colComidas, colMeses.obtenerColComidas());
    }

    @Test 
    void agregarDiaNull(){
        assertThrows(IllegalArgumentException.class, () -> new ColeccionMeses().agregarDia(null));
    }

    @Test 
    void agregarDiaEnSemanaNuevaQueCruzaMeses(){
        LocalDate fecha = LocalDate.of(2026,12,5);
        Dia dia = new Dia(fecha);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarDia(dia);
        List<Dia> colDias = List.of(dia);
        List<LocalDate> semanas = List.of(LocalDate.of(2026, 11, 30), LocalDate.of(2026, 11, 30));
        List<LocalDate> result = new ArrayList<>();
        for(Mes mes: colMeses.getColMeses().values()){
            for(Semana sem: mes.getSemanas()){
                result.add(sem.getFechaInicial());
            }
        }
        List<LocalDate> fechaInMeses = List.of(LocalDate.of(2026,11,1), LocalDate.of(2026,12,1));
        List<LocalDate> resultFechasMeses = new ArrayList<>();
        for(Mes mes: colMeses.getColMeses().values()){
            resultFechasMeses.add(mes.getFechaInicialMes());
        }
        assertEquals(fechaInMeses, resultFechasMeses);
        List<Semana> semanasNov = colMeses.getColMeses().get(YearMonth.of(2026, 11)).getSemanas();
        List<Semana> semanasDic = colMeses.getColMeses().get(YearMonth.of(2026, 12)).getSemanas();
        assertSame(semanasNov.getFirst(), semanasDic.getFirst());
        assertEquals(semanas, result);
        assertEquals(colDias, colMeses.obtenerColDias());
    }

    @Test 
    void agregarDiaConSemanaExistente(){
        LocalDate fecha = LocalDate.of(2026,12,5);
        Dia dia = new Dia(fecha);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarDia(dia);
        LocalDate fechaDos = LocalDate.of(2026,12,6);
        Dia diaDos = new Dia(fechaDos);
        colMeses.agregarDia(diaDos);
        List<Dia> colDias = List.of(dia, diaDos);
        assertEquals(colDias, colMeses.obtenerColDias());
    }

    @Test 
    void agregarDiaConSemanaInexistenteSoloUnMes() throws MesInexistenteException{
        LocalDate fecha = LocalDate.of(2026,11,12);
        Dia dia = new Dia(fecha);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarDia(dia);
        Mes mesResult = colMeses.buscarMes(YearMonth.from(fecha));
        List<LocalDate> semanas = List.of(LocalDate.of(2026, 11, 9));
        List<LocalDate> fechasSemanas = new ArrayList<>();
        for(Semana sem: mesResult.getSemanas()){
            fechasSemanas.add(sem.getFechaInicial());
        }
        assertEquals(semanas, fechasSemanas);
        assertEquals(1,colMeses.getColMeses().size());
    }

    @Test 
    void agregarDiaConDiaRepetido(){
        LocalDate fecha = LocalDate.of(2026,11,12);
        Dia dia = new Dia(fecha);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarDia(dia);
        Dia diaRep = new Dia(fecha);
        List<Dia> colDias = List.of(dia);
        assertThrows(IllegalArgumentException.class, () -> colMeses.agregarDia(diaRep));
        assertEquals(colDias, colMeses.obtenerColDias());
    }

    @Test 
    void agregarDiasListaNull(){
        assertThrows(IllegalArgumentException.class, () -> new ColeccionMeses().agregarDias(null));
    }

    @Test 
    void agregarDiasListaConDiaNull(){
        List<Dia> colDias = new ArrayList<>();
        colDias.add(null);
        assertThrows(IllegalArgumentException.class, () -> new ColeccionMeses().agregarDias(colDias));
    }

    @Test 
    void agregarDiasListaConDiaRepetido(){
        LocalDate fecha = LocalDate.of(2026,11,12);
        Dia dia = new Dia(fecha);
        Dia diaRep = new Dia(fecha);
        List<Dia> colDias = new ArrayList<>();
        colDias.add(dia);
        colDias.add(diaRep);
        assertThrows(IllegalArgumentException.class, () -> new ColeccionMeses().agregarDias(colDias));
    }

    @Test 
    void agregarDiasListaCorrectamente(){
        LocalDate fecha1 = LocalDate.of(2026,11,12);
        Dia dia1 = new Dia(fecha1);
        LocalDate fecha2 = LocalDate.of(2026,11,30);
        Dia dia2 = new Dia(fecha2);
        Dia dia3 = new Dia(LocalDate.of(2026,2,1)); 
        List<Dia> colDiasOrdenada = new ArrayList<>();
        colDiasOrdenada.add(dia3);
        colDiasOrdenada.add(dia1);
        colDiasOrdenada.add(dia2);
        List<Dia> colDiasDesordenada = new ArrayList<>();
        colDiasDesordenada.add(dia2);
        colDiasDesordenada.add(dia1);
        colDiasDesordenada.add(dia3);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarDias(colDiasDesordenada);
        assertEquals(colDiasOrdenada, colMeses.obtenerColDias());
        assertEquals(4, colMeses.getColMeses().size());
    }

    @Test 
    void agregarDiasListaVacia(){
        List<Dia> colDias = new ArrayList<>();
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarDias(colDias);
        assertEquals(colDias, colMeses.obtenerColDias());
        assertEquals(0, colMeses.getColMeses().size());
    }

    @Test 
    void buscarDiaFechaNull(){
        ColeccionMeses colMeses = new ColeccionMeses();
        assertThrows(IllegalArgumentException.class, ()->colMeses.buscarDia(null));
    }

    @Test 
    void buscarDiaExistente(){
        LocalDate fecha = LocalDate.of(2026,11,5);
        Dia dia = new Dia(fecha);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarDia(dia);
        Dia dia2 = new Dia(LocalDate.of(2026,1,3));
        Dia dia3 = new Dia(LocalDate.of(2026,10,28));
        colMeses.agregarDia(dia3);
        colMeses.agregarDia(dia2);
        Dia result = colMeses.buscarDia(fecha);
        assertSame(dia, result);    
    }

    @Test 
    void buscarDiaInexistente(){
        LocalDate fecha = LocalDate.of(2026,11,5);
        Dia dia = new Dia(fecha);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarDia(dia);
        Dia dia2 = new Dia(LocalDate.of(2026,1,3));
        Dia dia3 = new Dia(LocalDate.of(2026,10,28));
        colMeses.agregarDia(dia3);
        colMeses.agregarDia(dia2);
        assertNull(colMeses.buscarDia(LocalDate.of(2027,10,1)));
    }

    @Test 
    void buscarDiaInexistenteFechasMismaSemana(){
        LocalDate fecha = LocalDate.of(2026,11,5);
        Dia dia = new Dia(fecha);
        ColeccionMeses colMeses = new ColeccionMeses();
        colMeses.agregarDia(dia);
        Dia dia2 = new Dia(LocalDate.of(2026,1,3));
        Dia dia3 = new Dia(LocalDate.of(2026,10,28));
        colMeses.agregarDia(dia3);
        colMeses.agregarDia(dia2);
        assertNull(colMeses.buscarDia(LocalDate.of(2026,10,26   )));
    }

    @Test
    void obtenerSemanasUnicasColeccionVacia() {
        ColeccionMeses coleccion = new ColeccionMeses();

        Map<LocalDate, Semana> resultado = coleccion.obtenerSemanasUnicas();

        assertTrue(resultado.isEmpty());
    }

    @Test
    void obtenerSemanasUnicasSemanaEntreDosMesesApareceUnaSolaVez() {
        ColeccionMeses coleccion = new ColeccionMeses();
        LocalDate fechaEnMesUno = LocalDate.of(2026, 1, 31);
        LocalDate fechaEnMesDos = LocalDate.of(2026, 2, 1);
        LocalDate lunesEsperado = LocalDate.of(2026, 1, 26);

        coleccion.agregarDia(new Dia(fechaEnMesUno));
        coleccion.agregarDia(new Dia(fechaEnMesDos));

        Map<LocalDate, Semana> resultado = coleccion.obtenerSemanasUnicas();

        assertEquals(1, resultado.size());
        assertTrue(resultado.containsKey(lunesEsperado));
        assertNotNull(resultado.get(lunesEsperado));
    }

    @Test
    void obtenerSemanasUnicasOrdenadasCronologicamenteConVariasSemanas() {
        ColeccionMeses coleccion = new ColeccionMeses();
        coleccion.agregarDia(new Dia(LocalDate.of(2026, 12, 9)));
        coleccion.agregarDia(new Dia(LocalDate.of(2026, 8, 20)));
        coleccion.agregarDia(new Dia(LocalDate.of(2026, 11, 10)));
        coleccion.agregarDia(new Dia(LocalDate.of(2026, 9, 16)));
        coleccion.agregarDia(new Dia(LocalDate.of(2026, 10, 5)));

        List<LocalDate> llavesOrdenadas = new ArrayList<>(coleccion.obtenerSemanasUnicas().keySet());

        List<LocalDate> esperadas = List.of(
                LocalDate.of(2026, 8, 17),
                LocalDate.of(2026, 9, 14),
                LocalDate.of(2026, 10, 5),
                LocalDate.of(2026, 11, 9),
                LocalDate.of(2026, 12, 7)
        );
        assertEquals(esperadas, llavesOrdenadas);
    }

    @Test
    void obtenerSemanasUnicasGetConFechaQueNoEsLunesDevuelveNull() {
        ColeccionMeses coleccion = new ColeccionMeses();
        LocalDate lunesRegistrado = LocalDate.of(2026, 12, 7);
        LocalDate miercolesRegistrado = LocalDate.of(2026, 12, 9);
        coleccion.agregarDia(new Dia(miercolesRegistrado));

        Map<LocalDate, Semana> resultado = coleccion.obtenerSemanasUnicas();

        assertNotNull(resultado.get(lunesRegistrado));
        assertNull(resultado.get(miercolesRegistrado));
    }

    @Test
    void obtenerSemanasUnicasGetConLunesNoRegistradoDevuelveNull() {
        ColeccionMeses coleccion = new ColeccionMeses();
        LocalDate lunesRegistrado = LocalDate.of(2026, 12, 7);
        coleccion.agregarDia(new Dia(LocalDate.of(2026, 12, 9)));

        Map<LocalDate, Semana> resultado = coleccion.obtenerSemanasUnicas();

        assertNotNull(resultado.get(lunesRegistrado));
        assertNull(resultado.get(LocalDate.of(2026, 11, 2)));
    }
}
