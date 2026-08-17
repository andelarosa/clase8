package pa.gob.dntic.clase8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/*
 * EJEMPLO de la clase (lo que se construye juntos en el taller).
 * Un test UNITARIO: prueba UNA clase, sin Spring. Fíjate en el patrón
 * de cada prueba: preparar (arrange) -> ejecutar (act) -> verificar (assert).
 */
class CalculadoraDePrioridadTest {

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
    void una_solicitud_critica_siempre_es_5() {
        assertEquals(5, calc.prioridad("Cambio", 1, true));
    }

    @Test
    void una_espera_mayor_a_5_dias_sube_la_prioridad() {
        assertEquals(4, calc.prioridad("Incidente", 6, false));
    }

    @Test
    void justo_en_5_dias_todavia_no_sube() {   // el caso borde: 5 no es "> 5"
        assertEquals(3, calc.prioridad("Incidente", 5, false));
    }

    @Test
    void dias_negativos_lanzan_una_excepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.prioridad("Incidente", -1, false));
    }
}
