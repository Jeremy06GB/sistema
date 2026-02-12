package model;
import java.io.Serializable;

/**
 * Enumeración que define el ciclo de vida de una incidencia técnica.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 29-ene-2026
 */
public enum EstadoIncidencia implements Serializable {
    ABIERTA,
    EN_PROGRESO,
    RESUELTA,
    CERRADA
}