public class ConversorSeguro {

    // TODO 1: Implementar parsearEnteroSeguro usando try-catch sobre
    // NumberFormatException.
    // - Si texto es null, retornar valorDefecto.
    // - Intentar Integer.parseInt(texto.trim()).
    // - Si ocurre NumberFormatException, imprimir "[Error] Entero invalido: " +
    // texto y retornar valorDefecto.
    public int parsearEnteroSeguro(String texto, int valorDefecto) {
        if (texto == null) {
            return valorDefecto;
        }
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            System.out.println("[Error] Entero invalido: " + texto);
            return valorDefecto;
        }
    }
}
