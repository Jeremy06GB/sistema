package model;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Clase concreta que representa una Computadora.
 * Extiende de la clase Activo.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 01-feb-2026
 */
public class Computadora extends Activo implements Serializable {
    private String sistemaOperativo;

    /**
     * Constructor vacío.
     */
    public Computadora() {
        super();
    }

    /**
     * Constructor para crear una Computadora.
     *
     * @param codigo Código del activo
     * @param nombre Nombre del activo
     * @param ubicacion Ubicación física
     * @param sistemaOperativo Sistema Operativo instalado
     */
    public Computadora(String codigo, String nombre, String ubicacion, String sistemaOperativo) {
        super(codigo, nombre, ubicacion, TipoActivo.COMPUTADORA);
        this.sistemaOperativo = sistemaOperativo;
    }

    /**
     * Obtiene el sistema operativo.
     * @return Nombre del sistema operativo
     */
    @JsonProperty("os_instalado")
    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    /**
     * Retorna el tipo de activo en texto.
     * @return "COMPUTADORA"
     */
    @Override
    public String getTipoActivo() {
        return "COMPUTADORA";
    }

    /**
     * Obtiene detalles específicos de la computadora.
     * @return Cadena con detalles extendidos
     */
    @Override
    public String obtenerDetalles() {
        return super.toString() + ", OS: " + sistemaOperativo;
    }
}