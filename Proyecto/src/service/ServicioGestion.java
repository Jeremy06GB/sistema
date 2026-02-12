package service;

import exception.ActivoException;
import exception.PersistenciaException;
import model.*;
import persistence.GestorPersistencia;
import report.GeneradorReportes;
import java.util.List;

/**
 * Clase de servicio que encapsula la lógica de negocio del sistema.
 * Coordina la persistencia, el modelo y los reportes.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 05-feb-2026
 */
public class ServicioGestion {
    private EstadoSistema estado;
    private GestorPersistencia persistencia;
    private GeneradorReportes reportes;

    /**
     * Constructor del servicio. Inicializa persistencia y carga el estado previo.
     */
    public ServicioGestion() {
        this.persistencia = new GestorPersistencia();
        this.reportes = new GeneradorReportes();
        this.estado = persistencia.cargarEstadoSistema();
    }

    /**
     * Guarda los cambios actuales en el sistema de archivos.
     *
     * @throws PersistenciaException Si falla el guardado
     */
    public void guardarCambios() throws PersistenciaException {
        persistencia.guardarEstadoSistema(estado);
    }

    /**
     * Carga activos masivamente desde un CSV.
     *
     * @param ruta Nombre del archivo CSV en recursos
     * @throws ActivoException Si hay errores de lectura
     */
    public void cargarActivosCSV(String ruta) throws ActivoException {
        persistencia.cargarActivosDesdeCSV(estado.getListaActivos(), ruta);
    }

    /**
     * Registra una nueva computadora en el sistema.
     *
     * @param codigo Código del activo
     * @param nombre Nombre descriptivo
     * @param ubicacion Ubicación física
     * @param os Sistema Operativo
     */
    public void registrarComputadora(String codigo, String nombre, String ubicacion, String os) {
        estado.getListaActivos().add(new Computadora(codigo, nombre, ubicacion, os));
    }

    /**
     * Registra una nueva impresora en el sistema.
     *
     * @param codigo Código del activo
     * @param nombre Nombre descriptivo
     * @param ubicacion Ubicación física
     * @param tech Tecnología de impresión
     */
    public void registrarImpresora(String codigo, String nombre, String ubicacion, String tech) {
        estado.getListaActivos().add(new Impresora(codigo, nombre, ubicacion, tech));
    }

    /**
     * Registra un nuevo proyector en el sistema.
     *
     * @param codigo Código del activo
     * @param nombre Nombre descriptivo
     * @param ubicacion Ubicación física
     * @param horas Horas de uso de lámpara
     */
    public void registrarProyector(String codigo, String nombre, String ubicacion, int horas) {
        estado.getListaActivos().add(new Proyector(codigo, nombre, ubicacion, horas));
    }

    /**
     * Registra una incidencia validando que el activo exista.
     *
     * @param codInc Código de la incidencia
     * @param codActivo Código del activo afectado
     * @param desc Descripción del problema
     * @throws ActivoException Si el activo no existe
     */
    public void registrarIncidencia(String codInc, String codActivo, String desc) throws ActivoException {
        boolean existe = false;
        for (Activo a : estado.getListaActivos()) {
            if (a.getCodigo().equals(codActivo)) {
                existe = true;
                break;
            }
        }
        if (!existe) throw new ActivoException("El activo " + codActivo + " no existe.");

        estado.getListaIncidencias().add(new Incidencia(codInc, codActivo, desc));
    }

    /**
     * Cambia el estado de una incidencia existente.
     *
     * @param codInc Código de la incidencia
     * @param nuevoEstado Nuevo estado a asignar
     * @throws ActivoException Si la incidencia no se encuentra
     */
    public void cambiarEstadoIncidencia(String codInc, EstadoIncidencia nuevoEstado) throws ActivoException {
        for (Incidencia i : estado.getListaIncidencias()) {
            if (i.getCodigoIncidencia().equals(codInc)) {
                i.setEstado(nuevoEstado);
                return;
            }
        }
        throw new ActivoException("Incidencia no encontrada.");
    }

    /**
     * Cambia el estado operativo de un activo.
     *
     * @param codigo Código del activo
     * @param nuevoEstado Nuevo estado operativo (Operativo, Mantenimiento, etc.)
     * @throws ActivoException Si el activo no existe
     */
    public void cambiarEstadoActivo(String codigo, EstadoActivo nuevoEstado) throws ActivoException {
        for (Activo a : estado.getListaActivos()) {
            if (a.getCodigo().equals(codigo)) {
                a.setEstadoActivo(nuevoEstado);
                return;
            }
        }
        throw new ActivoException("El activo con código " + codigo + " no existe.");
    }

    /**
     * Obtiene la lista actual de activos.
     * @return Lista de activos
     */
    public List<Activo> getActivos() {
        return estado.getListaActivos();
    }

    /**
     * Genera un string con las estadísticas actuales del sistema.
     *
     * @return Texto formateado con contadores de activos e incidencias
     */
    public String obtenerEstadisticas() {
        long totalInc = estado.getListaIncidencias().size();

        long abiertas = 0;
        for (Incidencia i : estado.getListaIncidencias()) {
            if (i.getEstado() == EstadoIncidencia.ABIERTA) {
                abiertas++;
            }
        }

        long pcs = 0, imps = 0, proys = 0;
        for (Activo a : estado.getListaActivos()) {
            if (a.getTipo() == TipoActivo.COMPUTADORA) pcs++;
            else if (a.getTipo() == TipoActivo.IMPRESORA) imps++;
            else if (a.getTipo() == TipoActivo.PROYECTOR) proys++;
        }

        return "Total Activos: " + estado.getListaActivos().size() +
                " (PC: " + pcs + ", IMP: " + imps + ", PROY: " + proys + ")" +
                "\nTotal Incidencias: " + totalInc +
                "\nIncidencias Abiertas: " + abiertas;
    }

    /**
     * Exporta todos los reportes (CSV y JSON) a la carpeta de reportes.
     *
     * @throws Exception Si ocurre cualquier error de generación
     */
    public void exportarReportes() throws Exception {
        reportes.generarReporteIncidenciasCSV(estado.getListaIncidencias());
        reportes.generarReporteActivosJSON(estado.getListaActivos());
        reportes.generarReporteEstadisticasJSON(obtenerEstadisticas());
    }
}