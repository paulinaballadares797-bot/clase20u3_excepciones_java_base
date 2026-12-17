import java.util.Locale;

public class CalculadoraSegura {

    // TODO 2: Implementar dividirConRegistro usando try-catch-finally.
    // - En try: si b == 0 lanzar new ArithmeticException("Division por cero"); si
    // no, retornar "Resultado: " + String.format(Locale.US, "%.2f", (double) a /
    // b).
    // - En catch (ArithmeticException e): retornar "Error matematico: " +
    // e.getMessage().
    // - En finally: imprimir " [Finally] Operacion " + a + " / " + b + "
    // finalizada".
    public String dividirConRegistro(int a, int b) {
        try {
            if (b == 0) {
                throw new ArithmeticException("Division por cero");
            }
            return "Resultado: " + String.format(Locale.US, "%.2f", (double) a / b);
        } catch (ArithmeticException e) {
            return "Error matematico: " + e.getMessage();
        } finally {
            System.out.println("  [Finally] Operacion " + a + " / " + b + " finalizada");
        }
    }
}
