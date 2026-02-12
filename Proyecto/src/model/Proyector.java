package model;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Clase concreta que representa un Proyector.
 * Extiende de la clase Activo.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 01-feb-2026
 */
public class Proyector extends Activo implements Serializable {
    private int horasLampara;

    /**
     * Constructor vacío.
     */
    public Proyector() { super(); }

    /**
     * Constructor para crear un Proyector.
     *
     * @param codigo Código del activo
     * @param nombre Nombre del activo
     * @param ubicacion Ubicación física
     * @param horasLampara Horas de uso de la lámpara
     */
    public Proyector(String codigo, String nombre, String ubicacion, int horasLampara) {
        super(codigo, nombre, ubicacion, TipoActivo.PROYECTOR);
        this.horasLampara = horasLampara;
    }

    /**
     * Obtiene las horas de uso de la lámpara.
     * @return Número de horas
     */
    @JsonProperty("horas_uso_lampara")
    public int getHorasLampara() {
        return horasLampara;
    }

    /**
     * Retorna el tipo de activo en texto.
     * @return "PROYECTOR"
     */
    @Override
    public String getTipoActivo() {
        return "PROYECTOR";
    }

    /**
     * Obtiene detalles específicos del proyector.
     * @return Cadena con detalles extendidos
     */
    @Override
    public String obtenerDetalles() {
        return super.toString() + ", Horas Lámpara: " + horasLampara;
    }
}