package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase contenedora que almacena el estado global del sistema (listas de activos e incidencias).
 * Se utiliza para facilitar la serialización de todos los datos en un solo objeto.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 01-feb-2026
 */
public class EstadoSistema implements Serializable {
    private List<Activo> listaActivos;
    private List<Incidencia> listaIncidencias;

    /**
     * Constructor que inicializa las listas vacías.
     */
    public EstadoSistema() {
        this.listaActivos = new ArrayList<>();
        this.listaIncidencias = new ArrayList<>();
    }

    /**
     * Obtiene la lista de activos.
     * @return Lista mutable de activos
     */
    public List<Activo> getListaActivos() {
        return listaActivos;
    }

    /**
     * Obtiene la lista de incidencias.
     * @return Lista mutable de incidencias
     */
    public List<Incidencia> getListaIncidencias() {
        return listaIncidencias;
    }
}