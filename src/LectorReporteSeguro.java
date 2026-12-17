public class LectorReporteSeguro {

    // TODO 4: Usar try-with-resources sobre RecursoReporte para garantizar su
    // cierre automatico.
    // - Abrir try (RecursoReporte rep = new RecursoReporte(nombreArchivo))
    // - Retornar rep.generarResumen(simularFallo)
    // - Capturar IllegalStateException e y retornar "Recuperado de fallo: " +
    // e.getMessage()
    public String leerResumen(String nombreArchivo, boolean simularFallo) {
        try (RecursoReporte rep = new RecursoReporte(nombreArchivo)) {
            return rep.generarResumen(simularFallo);
        } catch (IllegalStateException e) {
            return "Recuperado de fallo: " + e.getMessage();
        }
    }
}
