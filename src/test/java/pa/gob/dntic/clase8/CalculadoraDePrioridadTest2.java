package pa.gob.dntic.clase8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculadoraDePrioridadTest2 {

    private CalculadoraDePrioridad calc;

    // Se ejecuta ANTES de cada @Test: nos da una calculadora fresca cada vez.
    @BeforeEach
    void setUp() {
        calc = new CalculadoraDePrioridad();
    }

    @Test
    void un_incidente_normal_tiene_prioridad_3() {
        int resultado = calc.prioridad("Incidente", 2, false);
        assertEquals(3, resultado);   // assertEquals(esperado, obtenido)
    }

    @Test
    void un_incidente_normal_tiene_prioridad_2() {
        int resultado = calc.prioridad("Cambio", 3, false);
        assertEquals(2, resultado);   // assertEquals(esperado, obtenido)
    }

    @Test
    void un_incidente_normal_tiene_prioridad_1() {
        int resultado = calc.prioridad("Inesperado", 4, false);
        assertEquals(1, resultado);   // assertEquals(esperado, obtenido)
    }

    @Test
    void un_incidente_normal_tiene_prioridad_4() {
        int resultado = calc.prioridad("Incidente", 5, false);
        assertEquals(3, resultado);   // assertEquals(esperado, obtenido)
    }

    @Test
    void un_incidente_normal_tiene_prioridad_5() {
        int resultado = calc.prioridad("Incidente", 6, false);
        assertEquals(4, resultado);   // assertEquals(esperado, obtenido)
    }

    @Test
    void un_incidente_normal_tiene_prioridad_6() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.prioridad("Incidente", -1, false));
    }

    @Test
    void un_incidente_normal_tiene_nivel_5() {
        String resultado = calc.nivel(5);
        assertEquals("Urgente", resultado);
    }

    @Test
    void un_incidente_normal_tiene_nivel_4() {
        String resultado = calc.nivel(4);
        assertEquals("Alta", resultado);
    }

    @Test
    void un_incidente_normal_tiene_nivel_3() {
        String resultado = calc.nivel(3);
        assertEquals("Media", resultado);
    }

    @Test
    void un_incidente_normal_tiene_nivel_2() {
        String resultado = calc.nivel(2);
        assertEquals("Baja", resultado);
    }

    @Test
    void un_incidente_normal_tiene_nivel_1() {
        String resultado = calc.nivel(1);
        assertEquals("Baja", resultado);
    }
}
