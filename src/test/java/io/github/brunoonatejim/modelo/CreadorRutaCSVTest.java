package io.github.brunoonatejim.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CreadorRutaCSVTest {
    
    @Test 
    void obtenerRutaLecturaEscrituraCSV(){
        Path rutaMetodo = CreadorRutaCSV.obtenerRutaLecturaEscrituraCSV();
        Path rutaEsperada = Paths.get(System.getProperty("user.home"),"AppComidas","AlmacenComidasNoTocar","AlmacenComidas.csv");
        assertEquals(rutaEsperada, rutaMetodo);
    }
}
