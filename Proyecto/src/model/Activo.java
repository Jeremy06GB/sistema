package model;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Clase abstracta que representa la entidad base de un Activo Institucional.
 * Contiene atributos comunes como código, nombre, ubicación y estado.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 30-ene-2026
 */
public abstract class Activo implements Serializable, Reportable {
    private static final long serialVersionUID = 1L;

    protected String codigo;
    protected String nombre;
    protected String ubicacion;
    protected EstadoActivo estadoActivo;
    protected TipoActivo tipo;

    /**
     * Constructor vacío requerido para la serialización.
     */
    public Activo() {

    }

    /**
     * Constructor principal para inicializar un activo.
     *
     * @param codigo Código único del activo
     * @param nombre Nombre o descripción breve del activo
     * @param ubicacion Lugar físico donde se encuentra el activo
     * @param tipo Tipo de activo definido en el Enum TipoActivo
     */
    public Activo(String codigo, String nombre, String ubicacion, TipoActivo tipo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.tipo = tipo;
        this.estadoActivo = EstadoActivo.OPERATIVO;
    }

    /**
     * Obtiene el código del activo.
     * @return El código identificador del activo
     */
    @JsonProperty("codigo_activo")
    public String getCodigo() {
        return codigo;
    }

    /**
     * Obtiene el nombre del activo.
     * @return El nombre descriptivo
     */
    @JsonProperty("nombre_descripcion")
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene la ubicación del activo.
     * @return La ubicación física
     */
    @JsonProperty("ubicacion_fisica")
    public String getUbicacion() {
        return ubicacion;
    }

    /**
     * Obtiene el estado actual del activo.
     * @return Enum EstadoActivo actual
     */
    @JsonProperty("estado_operativo")
    public EstadoActivo getEstadoActivo() {
        return estadoActivo;
    }

    /**
     * Establece un nuevo estado para el activo.
     * @param estadoActivo Nuevo estado a asignar
     */
    public void setEstadoActivo(EstadoActivo estadoActivo) {
        this.estadoActivo = estadoActivo;
    }

    /**
     * Obtiene el tipo de activo (Enum).
     * @return El tipo de activo
     */
    @JsonProperty("tipo_activo")
    public TipoActivo getTipo() {
        return tipo;
    }

    /**
     * Método abstracto para obtener el tipo de activo como cadena de texto.
     * @return Nombre del tipo de activo en String
     */
    @JsonProperty("tipo")
    public abstract String getTipoActivo();

    /**
     * Representación en cadena del activo.
     * @return String con el resumen del activo
     */
    @Override
    public String toString() {
        return "[" + tipo + "] " + codigo + " - " + nombre + " (" + ubicacion + ") [" + estadoActivo + "]";
    }


}