import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    private Calculadora calc = new Calculadora();

    @Test
    public void testAdicionar() {
        assertEquals(5, calc.adicionar(2, 3));
        assertEquals(0, calc.adicionar(-2, 2));
        assertEquals(-5, calc.adicionar(-2, -3));
    }

    @Test
    public void testSubtrair() {
        assertEquals(1, calc.subtrair(3, 2));
        assertEquals(-1, calc.subtrair(2, 3));
        assertEquals(0, calc.subtrair(5, 5));
    }

    @Test
    public void testMultiplicar() {
        assertEquals(6, calc.multiplicar(2, 3));
        assertEquals(-6, calc.multiplicar(2, -3));
        assertEquals(0, calc.multiplicar(5, 0));
    }

    @Test
    public void testDividir() {
        assertEquals(2, calc.dividir(6, 3));
        assertEquals(-2, calc.dividir(6, -3));
        assertEquals(0, calc.dividir(0, 5));
    }

    @Test
    public void testDividirPorZero() {
        Exception exception = assertThrows(ArithmeticException.class, () -> {
            calc.dividir(5, 0);
        });
        assertEquals("Divisão por zero não permitida", exception.getMessage());
    }
}
