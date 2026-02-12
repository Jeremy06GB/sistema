package model;
import java.io.Serializable;

/**
 * Enumeración que define los estados operativos posibles de un activo.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 29-ene-2026
 */
public enum EstadoActivo implements Serializable {
    OPERATIVO,
    ENMANTENIMIENTO,
    FUERA_DE_SERVICIO
}