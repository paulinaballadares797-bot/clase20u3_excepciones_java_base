public class ValidadorEdad {

    // TODO 3: Validar que edad este entre 1 y 120 inclusive.
    // - Si edad < 1 o edad > 120, lanzar new IllegalArgumentException("Edad fuera
    // de rango: " + edad).
    // - Si es valida, retornar "Edad valida: " + edad.
    public String validar(int edad) {
        if (edad < 1 || edad > 120) {
            throw new IllegalArgumentException("Edad fuera de rango: " + edad);
        }
        return "Edad valida: " + edad;
    }
}
