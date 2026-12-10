package io.github.brunoonatejim.modelo;

import org.junit.jupiter.api.Test;

import io.github.brunoonatejim.modelo.Buscador.AscendenteDescendente;
import io.github.brunoonatejim.modelo.Buscador.CriterioBusqueda;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BuscadorTest {

    @Test 
    void buscarPorNombreNombreNull(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2);
        assertThrows(IllegalArgumentException.class, () -> Buscador.buscarPorNombre(colComidas, null));
    }

    @Test 
    void buscarPorNombreNombreVacio(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2);
        assertThrows(IllegalArgumentException.class, () -> Buscador.buscarPorNombre(colComidas, ""));
    }

    @Test 
    void buscarPorNombreListaNull(){
        assertThrows(IllegalArgumentException.class, ()->Buscador.buscarPorNombre(null, "Hola"));
    }

    @Test 
    void buscarPorNombreNombreConEnieYAcento(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida cón piña", 300, 50.4f, 20.3f, 15.9f);
        Comida comida3 = new Comida("tacos dorados", 500, 50.4f, 20.3f, 15.9f);
        Comida comida4 = new Comida("gelatína de PIÑA", 300, 50.4f, 20.3f, 15.9f);
        Comida comida5 = new Comida("arrachera", 500, 50.4f, 20.3f, 15.9f);
        Comida comida6 = new Comida("Salsa con píña", 300, 50.4f, 20.3f, 15.9f);
        Comida comida7 = new Comida("Carne ", 500, 50.4f, 20.3f, 15.9f);
        Comida comida8 = new Comida("sopa de tortilla", 300, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4,comida5,comida6, comida7, comida8);
        List<Comida> resultado = List.of(comida2,comida4, comida6);
        assertEquals(resultado, Buscador.buscarPorNombre(colComidas, "piña"));
    }

    @Test 
    void buscarPorNombreBuscarComidasConEnieUsandoEne(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida cón piña", 300, 50.4f, 20.3f, 15.9f);
        Comida comida3 = new Comida("tacos dorados", 500, 50.4f, 20.3f, 15.9f);
        Comida comida4 = new Comida("gelatína de PIÑA", 300, 50.4f, 20.3f, 15.9f);
        Comida comida5 = new Comida("arrachera", 500, 50.4f, 20.3f, 15.9f);
        Comida comida6 = new Comida("Salsa con píña", 300, 50.4f, 20.3f, 15.9f);
        Comida comida7 = new Comida("PINA colada ", 500, 50.4f, 20.3f, 15.9f);
        Comida comida8 = new Comida("sopa de tortilla", 300, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4,comida5,comida6, comida7, comida8);
        List<Comida> resultado = List.of(comida7);
        assertEquals(resultado, Buscador.buscarPorNombre(colComidas, "pina"));
    }

    @Test 
    void buscarPorNombreNombreQueNoCoincidaConNada(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2);
        List<Comida> resultado = new ArrayList<>();
        assertEquals(resultado, Buscador.buscarPorNombre(colComidas, "pina"));
    }

    @Test 
    void buscarPorNombreNombreConSoloEspacios(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2);
        assertThrows(IllegalArgumentException.class, () -> Buscador.buscarPorNombre(colComidas, "    "));
    }

    @Test 
    void buscarPorValorValorNegativo(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2);
        assertThrows(IllegalArgumentException.class, () ->Buscador.buscarPorValor(colComidas, -5, CriterioBusqueda.PROTEINAS));
    }

    @Test 
    void buscarPorValorListaNull(){
        assertThrows(IllegalArgumentException.class, () ->Buscador.buscarPorValor(null, 5, CriterioBusqueda.PROTEINAS));
    }

     @Test 
    void buscarPorValorCriterioNull(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2);
        assertThrows(IllegalArgumentException.class, () ->Buscador.buscarPorValor(colComidas, 5, null));
    }

    @Test 
    void buscarPorValorListaOrdenadaInt(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 50.4f, 20.3f, 15.9f);
        Comida comida3 = new Comida("tacos dorados", 2150, 50.4f, 20.3f, 15.9f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 50.4f, 20.3f, 15.9f);
        Comida comida5 = new Comida("arrachera", 1700, 50.4f, 20.3f, 15.9f);
        Comida comida6 = new Comida("Salsa con píña", 300, 50.4f, 20.3f, 15.9f);
        Comida comida7 = new Comida("Carne ", 4000, 50.4f, 20.3f, 15.9f);
        Comida comida8 = new Comida("sopa de tortilla", 140, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4,comida5,comida6, comida7, comida8);
        List<Comida> resultado = List.of(comida4,comida3, comida5);
        assertEquals(resultado, Buscador.buscarPorValor(colComidas, 2000, CriterioBusqueda.CALORIAS));
    }

    @Test
    void buscarPorValorListaOrdenadaJustoFueraDelLimite(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 50.4f, 20.3f, 15.9f);
        Comida comida3 = new Comida("tacos dorados", 2150, 50.4f, 20.3f, 15.9f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 50.4f, 20.3f, 15.9f);
        Comida comida5 = new Comida("arrachera", 1700, 50.4f, 20.3f, 15.9f);
        Comida comida6 = new Comida("Salsa con píña", 300, 50.4f, 20.3f, 15.9f);
        Comida comida7 = new Comida("Carne ", 1699, 50.4f, 20.3f, 15.9f);
        Comida comida8 = new Comida("sopa de tortilla", 2301, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4,comida5,comida6, comida7, comida8);
        List<Comida> resultado = List.of(comida4,comida3, comida5);
        assertEquals(resultado, Buscador.buscarPorValor(colComidas, 2000, CriterioBusqueda.CALORIAS));
    }

    @Test
    void buscarPorValorListaSinCOmidas(){
        List<Comida> colComidas = new ArrayList<>();  
        List<Comida> resultado = new ArrayList<>();
        assertEquals(resultado, Buscador.buscarPorValor(colComidas, 2000, CriterioBusqueda.CALORIAS));
    }

    @Test   
    void buscarPorValorListaOrdenadaFloat(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 100.6f, 20.3f, 15.9f);
        Comida comida3 = new Comida("tacos dorados", 2150, 80.1f, 20.3f, 15.9f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 10.1f, 20.3f, 15.9f);
        Comida comida5 = new Comida("arrachera", 1700, 30.9f, 20.3f, 15.9f);
        Comida comida6 = new Comida("Salsa con píña", 300, 60.7f, 20.3f, 15.9f);
        Comida comida7 = new Comida("Carne ", 4000, 17.8f, 20.3f, 15.9f);
        Comida comida8 = new Comida("sopa de tortilla", 140, 11.9f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4,comida5,comida6, comida7, comida8);
        List<Comida> resultado = List.of(comida5,comida1,comida7);
        assertEquals(resultado, Buscador.buscarPorValor(colComidas, 35.5f, CriterioBusqueda.PROTEINAS));
    }

    @Test   
    void buscarPorValorListaOrdenadaGrasas(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20f, 15.9f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 100.6f, 90f, 15.9f);
        Comida comida3 = new Comida("tacos dorados", 2150, 80.1f, 70f, 15.9f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 10.1f, 51f, 15.9f);
        Comida comida5 = new Comida("arrachera", 1700, 30.9f, 49f, 15.9f);
        Comida comida6 = new Comida("Salsa con píña", 300, 60.7f, 91f, 15.9f);
        Comida comida7 = new Comida("Carne ", 4000, 17.8f, 60f, 15.9f);
        Comida comida8 = new Comida("sopa de tortilla", 140, 11.9f, 100, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4,comida5,comida6, comida7, comida8);
        List<Comida> resultado = List.of(comida3,comida7,comida4,comida2);
        assertEquals(resultado, Buscador.buscarPorValor(colComidas, 70f, CriterioBusqueda.GRASAS));
    }

    @Test   
    void buscarPorValorListaOrdenadaCarbohidratos(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20f, 19f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 100.6f, 90f, 40f);
        Comida comida3 = new Comida("tacos dorados", 2150, 80.1f, 70f, 30f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 10.1f, 51f, 100f);
        Comida comida5 = new Comida("arrachera", 1700, 30.9f, 49f, 60f);
        Comida comida6 = new Comida("Salsa con píña", 300, 60.7f, 91f, 35f);
        Comida comida7 = new Comida("Carne ", 4000, 17.8f, 60f, 21);
        Comida comida8 = new Comida("sopa de tortilla", 140, 11.9f, 100, 61f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4,comida5,comida6, comida7, comida8);
        List<Comida> resultado = List.of(comida2,comida6,comida3,comida7,comida5);
        assertEquals(resultado, Buscador.buscarPorValor(colComidas, 40f, CriterioBusqueda.CARBOHIDRATOS));
    }

    @Test 
    void ordenarPorCriterioListaNull(){
        assertThrows(IllegalArgumentException.class, () -> Buscador.ordenarPorCriterio(null, AscendenteDescendente.ASCENDENTE, CriterioBusqueda.CALORIAS));
    }

    @Test 
    void ordenarPorCriterioTipoNull(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2);
        assertThrows(IllegalArgumentException.class, () -> Buscador.ordenarPorCriterio(colComidas, null, CriterioBusqueda.CALORIAS));
    }

    @Test 
    void ordenarPorCriterioCriterioNull(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida", 300, 50.4f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2);
        assertThrows(IllegalArgumentException.class, () -> Buscador.ordenarPorCriterio(colComidas, AscendenteDescendente.ASCENDENTE, null));
    }

    @Test 
    void ordenarPorCriterioCaloriasAscendente(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 100.6f, 20.3f, 15.9f);
        Comida comida3 = new Comida("tacos dorados", 2150, 80.1f, 20.3f, 15.9f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 10.1f, 20.3f, 15.9f);
        Comida comida5 = new Comida("arrachera", 1700, 30.9f, 20.3f, 15.9f);
        Comida comida6 = new Comida("Salsa con píña", 300, 60.7f, 20.3f, 15.9f);
        Comida comida7 = new Comida("Carne ", 4000, 17.8f, 20.3f, 15.9f);
        Comida comida8 = new Comida("sopa de tortilla", 140, 11.9f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4,comida5,comida6, comida7, comida8);
        List<Comida> resultado = List.of(comida8,comida6,comida1,comida2,comida5,comida4,comida3,comida7);   
        assertEquals(resultado, Buscador.ordenarPorCriterio(colComidas, AscendenteDescendente.ASCENDENTE, CriterioBusqueda.CALORIAS));
    }

    @Test 
    void ordenarPorCriterioCaloriasDescendente(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 100.6f, 20.3f, 15.9f);
        Comida comida3 = new Comida("tacos dorados", 2150, 80.1f, 20.3f, 15.9f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 10.1f, 20.3f, 15.9f);
        Comida comida5 = new Comida("arrachera", 1700, 30.9f, 20.3f, 15.9f);
        Comida comida6 = new Comida("Salsa con píña", 300, 60.7f, 20.3f, 15.9f);
        Comida comida7 = new Comida("Carne ", 4000, 17.8f, 20.3f, 15.9f);
        Comida comida8 = new Comida("sopa de tortilla", 140, 11.9f, 20.3f, 15.9f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4,comida5,comida6, comida7, comida8);  
        List<Comida> resultado = List.of(comida7,comida3,comida4,comida5,comida2,comida1,comida6,comida8);
        assertEquals(resultado, Buscador.ordenarPorCriterio(colComidas, AscendenteDescendente.DESCENDENTE, CriterioBusqueda.CALORIAS));
    }
    
    @Test 
    void ordenarPorCriterioCaloriasListaSinComidas(){
        List<Comida> colComidas = new ArrayList<>();  
        List<Comida> resultado = new ArrayList<>();
        assertEquals(resultado, Buscador.ordenarPorCriterio(colComidas, AscendenteDescendente.DESCENDENTE, CriterioBusqueda.CALORIAS));
    }

    @Test 
    void ordenarPorCriterioAscendenteGrasas(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20f, 19f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 100.6f, 90f, 40f);
        Comida comida3 = new Comida("tacos dorados", 2150, 80.1f, 70f, 30f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 10.1f, 51f, 100f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4);
        List<Comida> resultado = List.of(comida1,comida4,comida3,comida2);
        assertEquals(resultado, Buscador.ordenarPorCriterio(colComidas, AscendenteDescendente.ASCENDENTE, CriterioBusqueda.GRASAS));
    }

    @Test 
    void ordenarPorCriterioDescendenteGrasas(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20f, 19f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 100.6f, 90f, 40f);
        Comida comida3 = new Comida("tacos dorados", 2150, 80.1f, 70f, 30f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 10.1f, 51f, 100f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4);
        List<Comida> resultado = List.of(comida2,comida3,comida4,comida1);
        assertEquals(resultado, Buscador.ordenarPorCriterio(colComidas, AscendenteDescendente.DESCENDENTE, CriterioBusqueda.GRASAS));
    }

    @Test 
    void ordenarPorCriterioAscendenteCarbohidratos(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20f, 19f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 100.6f, 90f, 40f);
        Comida comida3 = new Comida("tacos dorados", 2150, 80.1f, 70f, 30f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 10.1f, 51f, 100f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4);
        List<Comida> resultado = List.of(comida1,comida3,comida2,comida4);
        assertEquals(resultado, Buscador.ordenarPorCriterio(colComidas, AscendenteDescendente.ASCENDENTE, CriterioBusqueda.CARBOHIDRATOS));
    }    

    @Test 
    void ordenarPorCriterioDescendenteCarbohidratos(){
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20f, 19f);
        Comida comida2 = new Comida("Carne molida cón piña", 1000, 100.6f, 90f, 40f);
        Comida comida3 = new Comida("tacos dorados", 2150, 80.1f, 70f, 30f);
        Comida comida4 = new Comida("gelatína de PIÑA", 2000, 10.1f, 51f, 100f);
        List<Comida> colComidas = List.of(comida1,comida2,comida3, comida4);
        List<Comida> resultado = List.of(comida4,comida2,comida3,comida1);
        assertEquals(resultado, Buscador.ordenarPorCriterio(colComidas, AscendenteDescendente.DESCENDENTE, CriterioBusqueda.CARBOHIDRATOS));
    }    

    @Test
    void buscarDiaPorFechaFechaNula() {
        Dia dia = new Dia(LocalDate.of(2026, 12, 10));
        assertThrows(IllegalArgumentException.class, () -> Buscador.buscarDiaPorFecha(List.of(dia), null));
    }

    @Test
    void buscarDiaPorFechaListaNula() {
        assertThrows(IllegalArgumentException.class, () -> Buscador.buscarDiaPorFecha(null, LocalDate.of(2026, 12, 10)));
    }

    @Test
    void buscarDiaPorFechaListaVacia() {
        assertNull(Buscador.buscarDiaPorFecha(List.of(), LocalDate.of(2026, 12, 10)));
    }

    @Test
    void buscarDiaPorFechaFechaNoEncontradaDevuelveNull() {
        Dia dia1 = new Dia(LocalDate.of(2026, 12, 7));
        Dia dia2 = new Dia(LocalDate.of(2026, 12, 8));
        Dia dia3 = new Dia(LocalDate.of(2026, 12, 9));
        List<Dia> colDias = List.of(dia1, dia2, dia3);


        assertNull(Buscador.buscarDiaPorFecha(colDias, LocalDate.of(2026, 12, 10)));
    }
    
    @Test
    void buscarDiaPorFechaCuandoExisteDevuelveElDia() {
        Dia dia1 = new Dia(LocalDate.of(2026, 12, 7));
        Dia dia2 = new Dia(LocalDate.of(2026, 12, 8));
        Dia dia3 = new Dia(LocalDate.of(2026, 12, 9));
        List<Dia> colDias = List.of(dia1, dia2, dia3);

        Dia encontrado = Buscador.buscarDiaPorFecha(colDias, LocalDate.of(2026, 12, 8));
        assertSame(dia2, encontrado);
    }

    @Test
    void buscarSemanaPorFechaDelLunesFechaNula() {
        Semana semana = new Semana(LocalDate.of(2026, 12, 7));
        assertThrows(IllegalArgumentException.class, () -> Buscador.buscarSemanaPorFechaDelLunes(List.of(semana), null));
    }

    @Test
    void buscarSemanaPorFechaDelLunesListaNula() {
        assertThrows(IllegalArgumentException.class, () -> Buscador.buscarSemanaPorFechaDelLunes(null, LocalDate.of(2026, 12, 7)));
    }

    @Test
    void buscarSemanaPorFechaDelLunesListaVacia() {
        assertNull(Buscador.buscarSemanaPorFechaDelLunes(List.of(), LocalDate.of(2026, 12, 7)));
    }

    @Test
    void buscarSemanaPorFechaDelLunesFechaNoEncontradaDevuelveNull() {
        Semana semana1 = new Semana(LocalDate.of(2026, 12, 7));
        Semana semana2 = new Semana(LocalDate.of(2026, 12, 14));
        List<Semana> colSemanas = List.of(semana1, semana2);

        assertNull(Buscador.buscarSemanaPorFechaDelLunes(colSemanas, LocalDate.of(2026, 12, 21)));
    }

    @Test
    void buscarSemanaPorFechaDelLunesCuandoExisteDevuelveLaSemana() {
        Semana semana1 = new Semana(LocalDate.of(2026, 12, 7));
        Semana semana2 = new Semana(LocalDate.of(2026, 12, 14));
        List<Semana> colSemanas = List.of(semana1, semana2);

        Semana encontrada = Buscador.buscarSemanaPorFechaDelLunes(colSemanas, LocalDate.of(2026, 12, 14));
        assertSame(semana2, encontrada);
    }

    @Test
    void buscarSemanaPorFechaDelLunesFechaQueNoEsLunesEnSemanaRegistradaDevuelveNull() {
        Semana semana = new Semana(LocalDate.of(2026, 12, 7));
        List<Semana> colSemanas = List.of(semana);

        assertSame(semana, Buscador.buscarSemanaPorFechaDelLunes(colSemanas, LocalDate.of(2026, 12, 7)));
        assertNull(Buscador.buscarSemanaPorFechaDelLunes(colSemanas, LocalDate.of(2026, 12, 9)));
    }
}
