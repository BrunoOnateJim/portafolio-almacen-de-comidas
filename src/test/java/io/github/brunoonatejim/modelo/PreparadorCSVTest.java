package io.github.brunoonatejim.modelo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;


public class PreparadorCSVTest {
    
    @Test 
    void escaparNormal(){
        String resultado = PreparadorCSV.escaparNombre("Tacos de carne");
        assertEquals("Tacos de carne", resultado);
    }

    @Test 
    void nombreConComasComillas(){
        String resultado = PreparadorCSV.escaparNombre("Tacos al, \"Pastor\"");
        assertEquals("\"Tacos al, \"\"Pastor\"\"\"", resultado);
    }

    @Test 
    void escaparNombreNull(){
        assertThrows(IllegalArgumentException.class, () -> PreparadorCSV.escaparNombre(null));
    }

    @Test 
    void separarColumnasNombreNormal(){
        List<String> resultado = PreparadorCSV.separarColumnas("2026-12-01,Piña cón limón,250,15.7,10.6,4.6");
        List<String> correcto = List.of("2026-12-01","Piña cón limón","250","15.7","10.6","4.6");
        assertEquals(correcto, resultado);
    }

    @Test 
    void separarColumnasComillasComa(){
        List<String> resultado = PreparadorCSV.separarColumnas("2026-12-01,\"Tacos al, \"\"Pastor\"\"\",500,30.4,50.6,40.9");
        List<String> correcto = List.of("2026-12-01","Tacos al, \"Pastor\"","500","30.4","50.6","40.9");
        assertEquals(correcto, resultado);  
    }

    @Test
    void separarColumnasNull(){
        assertThrows(IllegalArgumentException.class, () -> PreparadorCSV.separarColumnas(null));
    }
}
