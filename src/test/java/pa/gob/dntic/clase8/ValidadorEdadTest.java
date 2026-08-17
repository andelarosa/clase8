package pa.gob.dntic.clase8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ValidadorEdadTest {

    private ValidadorEdad ValidaEdad;

    // Se ejecuta ANTES de cada @Test: nos da una calculadora fresca cada vez.
    @BeforeEach
    void setUp() {
        ValidaEdad = new ValidadorEdad();
    }

    @Test
    void validaEnEdad() {
        boolean esMayor = ValidaEdad.esMayorDeEdad(18);
        assertEquals(true, esMayor);
    }
}
