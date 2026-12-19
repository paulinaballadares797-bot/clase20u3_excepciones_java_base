---
name: blindar-excepciones-java
description: Aplica buenas practicas de manejo de excepciones en Java al editar codigo (try-catch-finally, excepciones especificas, try-with-resources).
---

# Blindar excepciones en Java

Usa esta skill cuando edites archivos `.java` que manejen errores.

## Reglas

1. Usa `try-catch-finally` cuando necesites ejecutar limpieza siempre, haya error o no.
2. Captura excepciones **especificas** (`NumberFormatException`, `ArithmeticException`, `IllegalStateException`). Nunca `catch (Throwable ...)` ni `catch (Error ...)`.
3. Nunca dejes un bloque `catch` vacio: imprime un mensaje, retorna un valor seguro o relanza la excepcion.
4. Valida los datos de entrada y lanza `IllegalArgumentException` con `throw` cuando no cumplan la regla.
5. Para recursos que implementan `AutoCloseable`, usa `try-with-resources` para que se cierren solos.
6. Usa `Locale.US` al formatear decimales con `String.format`.

## Antes de guardar

Revisa que ningun `catch` quede vacio ni sea generico. El hook `validar-excepciones.py` bloqueara la edicion si lo encuentra.