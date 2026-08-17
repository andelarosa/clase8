package pa.gob.dntic.clase8;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*
 * DRILL "arregla las pruebas": estas 4 pruebas están MAL. Encuentra y
 * arregla cada error. (Una lógica correcta debería quedar toda en verde,
 * y cada prueba debería verificar algo de verdad.)
 */
class PruebasConErrores {

    CalculadoraDePrioridad calc = new CalculadoraDePrioridad();

    // ERROR 1
    @Test
    void incidenteNormal() {
        int resultado = calc.prioridad("Incidente", 2, false);
        assertEquals(3,resultado);
    }

    // ERROR 2
    @Test
    void cambioCritico() {
        int resultado = calc.prioridad("Cambio", 1, true);
        assertEquals(5, resultado);
    }

    // ERROR 3
    @Test
    void incidenteMuchosDias() {
        int resultado = calc.prioridad("Incidente", 6, false);
        assertEquals(4, resultado);
    }

    // ERROR 4
    @Test
    void solicitudNoCritica() {
        int resultado = calc.prioridad("Solicitud", 1, false);
        assertEquals(1, resultado);
    }
}
