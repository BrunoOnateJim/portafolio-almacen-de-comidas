package io.github.brunoonatejim.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ComidaTest {
    @Test
    void calcularCaloriasTotalesDevuelveLasCaloriasDeLaComida(){
        Comida caso = new Comida("Carne molida", 500, 50.4f, 20.3f, 15.9f);
       
        assertEquals(500, caso.calcularCaloriasTotales());
    }

    @Test 
    void constructorConCaloriasNegativasLanzaExcepcion(){
        assertThrows(IllegalArgumentException.class, () -> new Comida("Carne molida", -500, 50.4f, 20.3f, 15.9f));
    }

    @Test
    void constructorConProteinasEnCero(){
        assertDoesNotThrow(() -> new Comida("Carne molida", 500, 50.4f, 0.0f, 15.9f));
    }

    @Test 
    void contarMacrosProteina(){
        Comida caso = new Comida("Carne molida", 500, 300.0f, 20.3f, 15.9f);
        assertEquals(300, caso.contarMacros(CriterioSuma.PROTEINAS));
    }

    @Test 
    void contarMacrosCriterioNull(){
        Comida caso = new Comida("Carne molida", 500, 300.0f, 20.3f, 15.9f);
        assertThrows(IllegalArgumentException.class, () -> caso.contarMacros(null));
    }
}
