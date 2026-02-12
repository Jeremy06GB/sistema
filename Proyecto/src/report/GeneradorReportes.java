package report;

import com.opencsv.CSVWriter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import model.Activo;
import model.Incidencia;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * Clase utilitaria para la generación de reportes en formatos CSV y JSON.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 03-feb-2026
 */
public class GeneradorReportes {

    /**
     * Genera un archivo CSV con la lista de todas las incidencias.
     *
     * @param incidencias Lista de incidencias a exportar
     * @throws IOException Si ocurre un error de escritura en el disco
     */
    public void generarReporteIncidenciasCSV(List<Incidencia> incidencias) throws IOException {
        Path rutaSalida = Paths.get("src/report/", "reporte_incidencias.csv");

        if (rutaSalida.getParent() != null) Files.createDirectories(rutaSalida.getParent());

        try (Writer writer = Files.newBufferedWriter(rutaSalida, StandardCharsets.UTF_8);
             CSVWriter csvWriter = new CSVWriter(writer)) {

            csvWriter.writeNext(new String[]{"CODIGO", "ACTIVO", "DESCRIPCION", "ESTADO"});
            for (Incidencia i : incidencias) {
                csvWriter.writeNext(new String[]{
                        i.getCodigoIncidencia(), i.getCodigoActivo(), i.getDescripcion(), i.getEstado().toString()
                });
            }
        }
    }

    /**
     * Genera un archivo JSON con la lista detallada de activos.
     *
     * @param activos Lista de activos a exportar
     * @throws IOException Si ocurre un error de escritura
     */
    public void generarReporteActivosJSON(List<Activo> activos) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        File archivoSalida = Paths.get("src/report/", "reporte_activos.json").toFile();
        if (archivoSalida.getParentFile() != null) archivoSalida.getParentFile().mkdirs();

        mapper.writeValue(archivoSalida, activos);
    }

    /**
     * Genera un archivo JSON con el resumen estadístico del sistema.
     *
     * @param contenidoEstadistico Texto con el resumen de estadísticas
     * @throws IOException Si ocurre un error de escritura
     */
    public void generarReporteEstadisticasJSON(String contenidoEstadistico) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        Map<String, String> stats = new HashMap<>();
        stats.put("resumen_sistema", contenidoEstadistico);
        stats.put("fecha_generacion", new Date().toString());

        File archivoSalida = Paths.get("src/report/", "reporte_estadisticas.json").toFile();
        if (archivoSalida.getParentFile() != null) archivoSalida.getParentFile().mkdirs();

        mapper.writeValue(archivoSalida, stats);
    }
}