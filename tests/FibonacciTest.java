import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FibonacciTest {

    @Test
    public void testFibonacciBaseCases() {
        // Teste dos casos base
        assertEquals(0, Fibonacci.fibonacci(0));
        assertEquals(1, Fibonacci.fibonacci(1));
    }

    @Test
    public void testFibonacciNumerosPequenos() {
        // Teste com números pequenos
        assertEquals(1, Fibonacci.fibonacci(2));
        assertEquals(2, Fibonacci.fibonacci(3));
        assertEquals(5, Fibonacci.fibonacci(5));
        assertEquals(55, Fibonacci.fibonacci(10));
    }

    @Test
    public void testFibonacciNumeroNegativo() {
        // Teste com entrada inválida
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Fibonacci.fibonacci(-1);
        });
        assertTrue(exception.getMessage().contains("n deve ser não negativo"));
    }
}
