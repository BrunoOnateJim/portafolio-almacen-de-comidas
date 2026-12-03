package io.github.brunoonatejim.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.io.IOException; 

public class LectorEscritorCSVTest {
    @Test 
    void guardarDiasEnCSVListaNull(@TempDir Path carpeta) throws ErrorDeArchivoException{
        Path ruta = carpeta.resolve("archivo.csv");
        assertThrows(IllegalArgumentException.class,() -> LectorEscritorCSV.guardarDiasEnCSV(null, ruta));
    }

    @Test 
    void guardarDiasEnCSVRutaNull() throws ErrorDeArchivoException{
        List<Dia> colDias = new ArrayList<>();
        assertThrows(IllegalArgumentException.class,() -> LectorEscritorCSV.guardarDiasEnCSV(colDias, null));
    }

    @Test 
    void guardarDiasEnCSVDiaNull(@TempDir Path carpeta) throws ErrorDeArchivoException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<Dia> colDias = new ArrayList<>();
        colDias.add(null);
        assertThrows(IllegalArgumentException.class,() -> LectorEscritorCSV.guardarDiasEnCSV(colDias, ruta));
    }

    @Test 
    void guardarDiasEnCSVCorrectamente(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<Dia> colDias = new ArrayList<>();
        LocalDate feD1 = LocalDate.of(2026,12,5);
        Dia dia1 = new Dia(feD1);
        Comida comida1 = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
        dia1.agregarComida(comida1);
        colDias.add(dia1);
        LocalDate feD2 = LocalDate.of(2026,12,6);
        Dia dia2 = new Dia(feD2);
        Comida comida2 = new Comida("Pollo", 300, 30.4f, 10.3f, 5.9f);
        dia2.agregarComida(comida2);
        colDias.add(dia2);
        LectorEscritorCSV.guardarDiasEnCSV(colDias, ruta);
        List<String> result = List.of("Fecha,Nombre,Calorias,Proteinas,Grasas,Carbohidratos",
            "2026-12-05,Carne molida,500,50.4,20.3,15.9",
            "2026-12-06,Pollo,300,30.4,10.3,5.9");
        assertEquals(result, Files.readAllLines(ruta));
    }

    @Test 
    void leerDiasDeCSVRutaNull(){
        assertThrows(IllegalArgumentException.class,() -> LectorEscritorCSV.leerDiasDeCSV(null));
    }

    @Test 
    void leerDiasDeCSVArchivoInexistente(@TempDir Path carpeta){
        Path ruta = carpeta.resolve("archivo.csv");
        assertThrows(ErrorDeArchivoException.class,() -> LectorEscritorCSV.leerDiasDeCSV(ruta));
    }

    private List<Dia> guardarYLeerColDias(Path carpeta) throws ErrorDeArchivoException, IOException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<Dia> colDias = new ArrayList<>();
        LocalDate feD1 = LocalDate.of(2026,12,5);
        Dia dia1 = new Dia(feD1);
        Comida comida1 = new Comida("Carne, \"molida\"", 500, 50.4f, 20.3f, 15.9f);
        dia1.agregarComida(comida1);
        colDias.add(dia1);
        LocalDate feD2 = LocalDate.of(2026,12,6);
        Dia dia2 = new Dia(feD2);
        Comida comida2 = new Comida("Pollo", 300, 30.4f, 10.3f, 5.9f);
        dia2.agregarComida(comida2);
        colDias.add(dia2);
        LectorEscritorCSV.guardarDiasEnCSV(colDias, ruta);
        List<Dia> resultado = LectorEscritorCSV.leerDiasDeCSV(ruta);
        return resultado;
    }

    @Test 
    void leerDiasDeCSVCorrectamenteComprobarNombres(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        List<Dia> resultado = guardarYLeerColDias(carpeta);
        List<String> esperado = List.of("Carne, \"molida\"", "Pollo");
        List<String> nombresComidas = new ArrayList<>();
        for(Dia dia: resultado){
            for(Comida comida: dia.getComidas()){
                nombresComidas.add(comida.getNombre());
            }
        }
        assertEquals(esperado, nombresComidas);
    }

    @Test 
    void leerDiasDeCSVCorrectamenteComprobarCalorias(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        List<Dia> resultado = guardarYLeerColDias(carpeta);
        List<Integer> esperado = List.of(500, 300);
        List<Integer> caloriasComidas = new ArrayList<>();
        for(Dia dia: resultado){
            for(Comida comida: dia.getComidas()){
                caloriasComidas.add(comida.getCalorias());
            }
        }
        assertEquals(esperado, caloriasComidas);
    }

    @Test 
    void leerDiasDeCSVCorrectamenteComprobarProteinas(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        List<Dia> resultado = guardarYLeerColDias(carpeta);
        List<Float> esperado = List.of(50.4f, 30.4f);
        List<Float> proteinasComidas = new ArrayList<>();
        for(Dia dia: resultado){
            for(Comida comida: dia.getComidas()){
                proteinasComidas.add(comida.getProteinas());
            }
        }
        assertEquals(esperado, proteinasComidas);
    }

    @Test 
    void leerDiasDeCSVCorrectamenteComprobarGrasas(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        List<Dia> resultado = guardarYLeerColDias(carpeta);
        List<Float> esperado = List.of(20.3f, 10.3f);
        List<Float> grasasComidas = new ArrayList<>();
        for(Dia dia: resultado){
            for(Comida comida: dia.getComidas()){
                grasasComidas.add(comida.getGrasas());
            }
        }
        assertEquals(esperado, grasasComidas);
    }

    @Test 
    void leerDiasDeCSVCorrectamenteComprobarCarbohidratos(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        List<Dia> resultado = guardarYLeerColDias(carpeta);
        List<Float> esperado = List.of(15.9f, 5.9f);
        List<Float> carbohidratosComidas = new ArrayList<>();
        for(Dia dia: resultado){
            for(Comida comida: dia.getComidas()){
                carbohidratosComidas.add(comida.getCarbohidratos());
            }
        }
        assertEquals(esperado, carbohidratosComidas);
    }

    @Test 
    void leerDiasDeCSVCorrectamenteComprobarFechas(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        List<Dia> resultado = guardarYLeerColDias(carpeta);
        List<LocalDate> esperado = List.of(LocalDate.of(2026,12,5), LocalDate.of(2026,12,6));
        List<LocalDate> fechasDias = new ArrayList<>();
        for(Dia dia: resultado){
            fechasDias.add(dia.getFecha());
        }
        assertEquals(esperado, fechasDias);
    }

    @Test 
    void leerDiasDeCSVCorrectamenteComprobarCantidadDias(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        List<Dia> resultado = guardarYLeerColDias(carpeta);
        assertEquals(2, resultado.size());
    }

    @Test 
    void leerDiasDeCSVArchivoCaracterConSaltoDeLinea(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<String> lineas = List.of("Fecha,Nombre,Calorias,Proteinas,Grasas,Carbohidratos",
            "2026-12-05,Carne \n molida,500,50.4,20.3,30.4");
        Files.write(ruta, lineas);
        assertThrows(ErrorDeArchivoException.class,() -> LectorEscritorCSV.leerDiasDeCSV(ruta));
    }

    @Test 
    void leerDiasDeCSVArchivoIncompleto(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<String> lineas = List.of("Fecha,Nombre,Calorias,Proteinas,Grasas,Carbohidratos",
            "2026-12-05,Carne molida,500,50.4,20.3");
        Files.write(ruta, lineas);
        assertThrows(ErrorDeArchivoException.class,() -> LectorEscritorCSV.leerDiasDeCSV(ruta));
    }
    @Test 
    void leerDiasDeCSVArchivoConLetraEnLugarDeNumero(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<String> lineas = List.of("Fecha,Nombre,Calorias,Proteinas,Grasas,Carbohidratos",
            "2026-12-05,Carne molida,500,50.4,20.3,cinco");
        Files.write(ruta, lineas);
        assertThrows(ErrorDeArchivoException.class,() -> LectorEscritorCSV.leerDiasDeCSV(ruta));
    }

    @Test 
    void leerDiasDeCSVArchivoConFechaInvalida(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<String> lineas = List.of("Fecha,Nombre,Calorias,Proteinas,Grasas,Carbohidratos",
            "2026-12-38,Carne molida,500,50.4,20.3,5.9");
        Files.write(ruta, lineas);
        assertThrows(ErrorDeArchivoException.class,() -> LectorEscritorCSV.leerDiasDeCSV(ruta));
    }

    @Test 
    void leerDiasDeCSVArchivoConCaloriasNegativas(@TempDir Path carpeta) throws ErrorDeArchivoException, IOException{
        Path ruta = carpeta.resolve("archivo.csv");
        List<String> lineas = List.of("Fecha,Nombre,Calorias,Proteinas,Grasas,Carbohidratos",
            "2026-12-05,Carne molida,-500,50.4,20.3,5.9");
        Files.write(ruta, lineas);
        assertThrows(ErrorDeArchivoException.class,() -> LectorEscritorCSV.leerDiasDeCSV(ruta));
    }
}
