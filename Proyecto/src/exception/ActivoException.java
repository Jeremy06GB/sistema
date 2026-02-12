package exception;

/**
 * Excepción personalizada para manejar errores lógicos relacionados con los Activos.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 29-ene-2026
 */
public class ActivoException extends Exception {

    /**
     * Constructor de la excepción con un mensaje detallado.
     *
     * @param mensaje Descripción del error ocurrido
     */
    public ActivoException(String mensaje) {

        super(mensaje);
    }
}