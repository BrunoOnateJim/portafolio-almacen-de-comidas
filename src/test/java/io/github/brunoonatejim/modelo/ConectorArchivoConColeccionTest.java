package io.github.brunoonatejim.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.nio.file.Files;

public class ConectorArchivoConColeccionTest {
    
    @Test 
    void obtenerColMesesDesdeCSVRutaNull(){
        assertThrows(IllegalArgumentException.class, () -> ConectorArchivoConColeccion.obtenerColMesesDesdeCSV(null));
    }

    @Test 
    void obtenerColMesesDesdeCSVArchivoInexistente(@TempDir Path carpeta) throws ErrorDeArchivoException{
        Path ruta = carpeta.resolve("archivoInexistente.csv");
        ColeccionMeses colMeses = ConectorArchivoConColeccion.obtenerColMesesDesdeCSV(ruta);
        assertEquals(0, colMeses.getColMeses().size());
    }

    private void creadorDeArchivoCSV(Path carpeta) throws ErrorDeArchivoException, IOException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<Dia> colDias = new ArrayList<>();
        LocalDate feD1 = LocalDate.of(2026,12,5);
        Dia dia1 = new Dia(feD1);
        Comida comida1 = new Comida("Carne, \"molida\"", 500, 50.4f, 20.3f, 15.9f);
        dia1.agregarComida(comida1);
        colDias.add(dia1);
        LocalDate feD2 = LocalDate.of(2026,2,1);
        Dia dia2 = new Dia(feD2);
        Comida comida2 = new Comida("Pollo", 300, 30.4f, 10.3f, 5.9f);
        dia2.agregarComida(comida2);
        colDias.add(dia2);
        LectorEscritorCSV.guardarDiasEnCSV(colDias, ruta);
    }

    @Test
    void obtenerColMesesDesdeCSVArchivoExistente(@TempDir Path carpeta)throws ErrorDeArchivoException, IOException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<Dia> colDias = new ArrayList<>();
        LocalDate feD1 = LocalDate.of(2026,12,5);
        Dia dia1 = new Dia(feD1);
        Comida comida1 = new Comida("Carne, \"molida\"", 500, 50.4f, 20.3f, 15.9f);
        dia1.agregarComida(comida1);
        colDias.add(dia1);
        LocalDate feD2 = LocalDate.of(2026,2,1);
        Dia dia2 = new Dia(feD2);
        Comida comida2 = new Comida("Pollo", 300, 30.4f, 10.3f, 5.9f);
        dia2.agregarComida(comida2);
        colDias.add(dia2);
        LectorEscritorCSV.guardarDiasEnCSV(colDias, ruta);

        ColeccionMeses colMeses = ConectorArchivoConColeccion.obtenerColMesesDesdeCSV(ruta);
        List<LocalDate> fechaResult = new ArrayList<>();
        for(Mes mes: colMeses.getColMeses().values()){
            for(Semana semana: mes.getSemanas()){
                for(Dia dia:semana.getDias()){
                    if(dia != null){
                        fechaResult.add(dia.getFecha());
                    }
                }
            }
        }        
        List<LocalDate> fechaEsperada = List.of(feD2,feD2,feD1,feD1);
        assertEquals(fechaEsperada, fechaResult);

        List<String> nombreResult = new ArrayList<>();
        for(Comida comida: colMeses.obtenerColComidas()){
            nombreResult.add(comida.getNombre());
        }
        List<String> nombreEsperado = List.of("Pollo","Carne, \"molida\"");
        assertEquals(nombreEsperado, nombreResult);
    }

    @Test 
    void obtenerColMesesDesdeCSVArchivoDaniado(@TempDir Path carpeta)throws ErrorDeArchivoException, IOException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<Dia> colDias = new ArrayList<>();
        LocalDate feD1 = LocalDate.of(2026,12,5);
        Dia dia1 = new Dia(feD1);
        Comida comida1 = new Comida("Carne, \"molida\"", 500, 50.4f, 20.3f, 15.9f);
        dia1.agregarComida(comida1);
        colDias.add(dia1);
        LocalDate feD2 = LocalDate.of(2026,2,1);
        Dia dia2 = new Dia(feD2);
        Comida comida2 = new Comida("Pollo", 300, 30.4f, 10.3f, 5.9f);
        dia2.agregarComida(comida2);
        colDias.add(dia2);
        LectorEscritorCSV.guardarDiasEnCSV(colDias, ruta);

        List<String> lineas = Files.readAllLines(ruta);
        lineas.set(2, "2026-02-01,Pollo,300,30.4,10.3,cinco"); 
        Files.write(ruta, lineas);

        assertThrows(ErrorDeArchivoException.class, () -> ConectorArchivoConColeccion.obtenerColMesesDesdeCSV(ruta));
    }

    @Test 
    void guardarColMesesEnCSVRutaNull(){
        ColeccionMeses colMeses = new ColeccionMeses();
        assertThrows(IllegalArgumentException.class, ()-> ConectorArchivoConColeccion.guardarColMesesEnCSV(null, colMeses));
    }

    @Test 
    void guardarColMesesEnCSVColMesesNull(@TempDir Path carpeta){
        ColeccionMeses colMeses = null;
        Path ruta = carpeta.resolve("archivo.csv");
        assertThrows(IllegalArgumentException.class, ()-> ConectorArchivoConColeccion.guardarColMesesEnCSV(ruta, colMeses));
    }

    @Test
    void guardarColMesesEnCSVCorrectamente(@TempDir Path carpeta) throws ErrorDeArchivoException {
        Path ruta = carpeta.resolve("sub1/sub2/coleccion.csv");
        ColeccionMeses colMeses = new ColeccionMeses();

        LocalDate fecha1 = LocalDate.of(2026, 1, 31);
        Dia dia1 = new Dia(fecha1);
        dia1.agregarComida(new Comida("Avena", 250, 12.0f, 40.0f, 5.0f));

        LocalDate fecha2 = LocalDate.of(2026, 2, 1);
        Dia dia2 = new Dia(fecha2);
        dia2.agregarComida(new Comida("Huevo", 200, 18.0f, 2.0f, 14.0f));

        LocalDate fecha3 = LocalDate.of(2026, 5, 15);
        Dia dia3 = new Dia(fecha3);
        dia3.agregarComida(new Comida("Salmon", 450, 35.0f, 0.0f, 30.0f));

        colMeses.agregarDias(List.of(dia1, dia2, dia3));
        ConectorArchivoConColeccion.guardarColMesesEnCSV(ruta, colMeses);

        ColeccionMeses cargada = ConectorArchivoConColeccion.obtenerColMesesDesdeCSV(ruta);
        List<LocalDate> fechaResult = new ArrayList<>();
        for (Mes mes : cargada.getColMeses().values()) {
            for (Semana semana : mes.getSemanas()) {
                for (Dia dia : semana.getDias()) {
                    if (dia != null) {
                        fechaResult.add(dia.getFecha());
                    }
                }
            }
        }

        List<LocalDate> fechaEsperada = List.of(fecha1, fecha2, fecha1, fecha2, fecha3);
        assertEquals(fechaEsperada, fechaResult);
    }

    @Test
    void guardarColMesesEnCSVErrorAlCrearCarpetas(@TempDir Path carpeta) throws IOException {
        Path archivoBloqueo = carpeta.resolve("bloqueo");
        Files.createFile(archivoBloqueo);
        Path ruta = archivoBloqueo.resolve("subcarpeta/coleccion.csv");
        ColeccionMeses colMeses = new ColeccionMeses();

        assertThrows(ErrorDeArchivoException.class, () -> ConectorArchivoConColeccion.guardarColMesesEnCSV(ruta, colMeses));
    }
}
