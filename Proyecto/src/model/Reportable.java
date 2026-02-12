package model;

/**
 * Interfaz que obliga a las clases a implementar un método para obtener detalles en formato texto.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 30-ene-2026
 */
public interface Reportable {

    /**
     * Obtiene una descripción detallada del objeto.
     *
     * @return Cadena de texto con los atributos relevantes del objeto
     */
    String obtenerDetalles();
}