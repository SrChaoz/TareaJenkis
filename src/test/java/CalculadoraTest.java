
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraTest {

    @Test
    public void testSumar() {
        Calculadora calc = new Calculadora();
        assertEquals(10, calc.sumar(2, 3), "La suma de 2 + 3 debe ser 5");
    }

    @Test
    public void testRestar() {
        Calculadora calc = new Calculadora();
        assertEquals(2, calc.restar(5, 3), "La resta de 5 - 3 debe ser 2");
    }
}