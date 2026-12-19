import json
import re
import sys

# Evita errores de codificacion en la consola de Windows
try:
    sys.stdout.reconfigure(encoding="utf-8")
except Exception:
    pass

# catch (...) { } vacio, permitiendo solo espacios o comentarios dentro
CATCH_VACIO = re.compile(
    r"catch\s*\([^)]*\)\s*\{\s*(?://[^\n]*\s*|/\*.*?\*/\s*)*\}",
    re.DOTALL,
)

# catch (Throwable e) o catch (Error e), con o sin final / java.lang.
CATCH_GENERICO = re.compile(
    r"catch\s*\(\s*(?:final\s+)?(?:java\.lang\.)?(?:Throwable|Error)\s+\w+\s*\)"
)


def textos(valor):
    """Devuelve todos los textos dentro de tool_input."""
    if isinstance(valor, str):
        yield valor
    elif isinstance(valor, dict):
        for v in valor.values():
            yield from textos(v)
    elif isinstance(valor, list):
        for v in valor:
            yield from textos(v)


def responder(decision, motivo=""):
    salida = {
        "hookSpecificOutput": {
            "hookEventName": "PreToolUse",
            "permissionDecision": decision,
            "permissionDecisionReason": motivo,
        }
    }
    print(json.dumps(salida, ensure_ascii=False))
    sys.exit(0)


def main():
    try:
        datos = json.load(sys.stdin)
    except Exception:
        responder("allow", "Entrada no valida, no se revisa")

    entrada = datos.get("tool_input", {}) or {}
    ruta = str(entrada.get("file_path") or entrada.get("path") or "")

    if not ruta.endswith(".java"):
        responder("allow", "No es un archivo .java")

    codigo = "\n".join(textos(entrada))

    if CATCH_VACIO.search(codigo):
        responder(
            "deny",
            "[Hook] Detuve la edicion: hay un bloque catch vacio. "
            "Maneja la excepcion (mensaje, valor seguro o relanzar).",
        )

    if CATCH_GENERICO.search(codigo):
        responder(
            "deny",
            "[Hook] Detuve la edicion: captura generica (Throwable/Error). "
            "Usa una excepcion especifica.",
        )

    responder("allow", "[Hook] Edicion permitida: excepciones bien manejadas")


if __name__ == "__main__":
    main()