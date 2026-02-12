package model;

import java.io.Serializable;
import java.util.Date;

/**
 * Clase que representa una incidencia o reporte de falla asociado a un activo.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 01-feb-2026
 */
public class Incidencia implements Serializable {
    private String codigoIncidencia;
    private String codigoActivo;
    private String descripcion;
    private Date fechaReporte;
    private EstadoIncidencia estado;

    /**
     * Constructor para crear una nueva incidencia.
     *
     * @param codigoIncidencia Código único del reporte
     * @param codigoActivo Código del activo afectado
     * @param descripcion Detalle del problema
     */
    public Incidencia(String codigoIncidencia, String codigoActivo, String descripcion) {
        this.codigoIncidencia = codigoIncidencia;
        this.codigoActivo = codigoActivo;
        this.descripcion = descripcion;
        this.fechaReporte = new Date();
        this.estado = EstadoIncidencia.ABIERTA;
    }

    public String getCodigoIncidencia() {
        return codigoIncidencia;
    }
    public String getCodigoActivo() {
        return codigoActivo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public Date getFechaReporte() {
        return fechaReporte;
    }
    public EstadoIncidencia getEstado() {
        return estado;
    }
    public void setEstado(EstadoIncidencia estado) {
        this.estado = estado;
    }
}