public class Fibonacci {

    /**
     * Calcula o n-ésimo termo da sequência de Fibonacci usando recursão
     */
    public static int fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n deve ser não negativo");
        }
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
