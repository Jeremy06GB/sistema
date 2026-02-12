package exception;

/**
 * Excepción personalizada para manejar errores de entrada/salida y persistencia de datos.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 29-ene-2026
 */
public class PersistenciaException extends Exception {

    /**
     * Constructor de la excepción con un mensaje detallado.
     *
     * @param mensaje Descripción del error de persistencia
     */
    public PersistenciaException(String mensaje) {

        super(mensaje);
    }
}