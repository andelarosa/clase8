package pa.gob.dntic.clase8;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    void incidente_normal_tiene_prioridad_3() {
        int resultado = calc.prioridad("Incidente", 2, false);
        Assertions.assertEquals(3, resultado);
    }

    @Test
    void cambio_normal_tiene_prioridad_2() {
        int resultado = calc.prioridad("Cambio", 3, false);
        Assertions.assertEquals(2, resultado);
    }

    @Test
    void otro_tipo_normal_tiene_prioridad_1() {
        int resultado = calc.prioridad("Consulta", 4, false);
        Assertions.assertEquals(1, resultado);
    }

    @Test
    void incidente_con_5_dias_no_sube_prioridad() {
        int resultado = calc.prioridad("Incidente", 5, false);
        Assertions.assertEquals(3, resultado);
    }

    @Test
    void incidente_con_6_dias_si_sube_prioridad() {
        int resultado = calc.prioridad("Incidente", 6, false);
        Assertions.assertEquals(4, resultado);
    }

    @Test
    void cambio_con_6_dias_si_sube_prioridad() {
        int resultado = calc.prioridad("Cambio", 6, false);
        Assertions.assertEquals(3, resultado);
    }

    @Test
    void otro_tipo_con_6_dias_si_sube_prioridad() {
        int resultado = calc.prioridad("Otro", 6, false);
        Assertions.assertEquals(2, resultado);
    }

    @Test
    void incidente_critico_tiene_prioridad_5() {
        int resultado = calc.prioridad("Incidente", 2, true);
        Assertions.assertEquals(5, resultado);
    }

    @Test
    void cambio_critico_tiene_prioridad_5() {
        int resultado = calc.prioridad("Cambio", 10, true);
        Assertions.assertEquals(5, resultado);
    }

    @Test
    void otro_tipo_critico_tiene_prioridad_5() {
        int resultado = calc.prioridad("Consulta", 0, true);
        Assertions.assertEquals(5, resultado);
    }

    @Test
    void dias_negativos_lanzan_excepcion() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> calc.prioridad("Incidente", -1, false));
    }

    @Test
    void nivel_para_prioridad_5_es_urgente() {
        String resultado = calc.nivel(5);
        Assertions.assertEquals("Urgente", resultado);
    }

    @Test
    void nivel_para_prioridad_4_es_alta() {
        String resultado = calc.nivel(4);
        Assertions.assertEquals("Alta", resultado);
    }

    @Test
    void nivel_para_prioridad_3_es_media() {
        String resultado = calc.nivel(3);
        Assertions.assertEquals("Media", resultado);
    }

    @Test
    void nivel_para_prioridad_2_es_baja() {
        String resultado = calc.nivel(2);
        Assertions.assertEquals("Baja", resultado);
    }

    @Test
    void nivel_para_prioridad_1_es_baja() {
        String resultado = calc.nivel(1);
        Assertions.assertEquals("Baja", resultado);
    }
}
