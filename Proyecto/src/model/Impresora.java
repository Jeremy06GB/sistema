package model;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Clase concreta que representa una Impresora.
 * Extiende de la clase Activo.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 01-feb-2026
 */
public class Impresora extends Activo implements Serializable {
    private String tecnologia;

    /**
     * Constructor vacío.
     */
    public Impresora() {
        super();
    }

    /**
     * Constructor para crear una Impresora.
     *
     * @param codigo Código del activo
     * @param nombre Nombre del activo
     * @param ubicacion Ubicación física
     * @param tecnologia Tecnología de impresión (Láser, Tinta, etc.)
     */
    public Impresora(String codigo, String nombre, String ubicacion, String tecnologia) {
        super(codigo, nombre, ubicacion, TipoActivo.IMPRESORA);
        this.tecnologia = tecnologia;
    }

    /**
     * Obtiene la tecnología de la impresora.
     * @return Tecnología de impresión
     */
    @JsonProperty("tecnologia_impresion")
    public String getTecnologia() {
        return tecnologia;
    }

    /**
     * Retorna el tipo de activo en texto.
     * @return "IMPRESORA"
     */
    @Override
    public String getTipoActivo() {
        return "IMPRESORA";
    }

    /**
     * Obtiene detalles específicos de la impresora.
     * @return Cadena con detalles extendidos
     */
    @Override
    public String obtenerDetalles() {
        return super.toString() + ", Tech: " + tecnologia;
    }
}