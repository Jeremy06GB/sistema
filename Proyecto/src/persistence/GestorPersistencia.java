package persistence;

import com.opencsv.CSVReader;
import model.*;
import exception.ActivoException;
import exception.PersistenciaException;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

/**
 * Clase encargada de manejar la entrada y salida de datos (Persistencia).
 * Gestiona la carga de CSV y la serialización del estado del sistema.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 03-feb-2026
 */
public class GestorPersistencia {

    private static final Path ARCHIVO_SERIALIZADO = Paths.get("src/resources/sistema_estado.poo");

    /**
     * Guarda el estado actual del sistema en un archivo binario (serialización).
     *
     * @param estado Objeto EstadoSistema con todos los datos a guardar
     * @throws PersistenciaException Si ocurre un error al escribir el archivo
     */
    public void guardarEstadoSistema(EstadoSistema estado) throws PersistenciaException {
        if (ARCHIVO_SERIALIZADO.getParent() != null) {
            try {
                Files.createDirectories(ARCHIVO_SERIALIZADO.getParent());
            } catch (IOException e) {
                throw new PersistenciaException("No se pudo crear el directorio de recursos.");
            }
        }

        try (ObjectOutputStream objSalida = new ObjectOutputStream(Files.newOutputStream(ARCHIVO_SERIALIZADO))) {
            objSalida.writeObject(estado);
        } catch (IOException e) {
            throw new PersistenciaException("Error crítico al serializar datos: " + e.getMessage());
        }
    }

    /**
     * Carga el estado del sistema desde el archivo binario.
     *
     * @return El objeto EstadoSistema recuperado o uno nuevo si no existe archivo
     */
    public EstadoSistema cargarEstadoSistema() {
        if (!Files.exists(ARCHIVO_SERIALIZADO)) {
            return new EstadoSistema();
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(ARCHIVO_SERIALIZADO))) {
            return (EstadoSistema) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new EstadoSistema();
        }
    }

    /**
     * Lee un archivo CSV e importa los activos detectando su tipo por la 4ta columna.
     *
     * @param listaDestino Lista donde se agregarán los activos leídos
     * @param nombreArchivo Nombre del archivo CSV dentro de src/resources
     * @throws ActivoException Si el archivo no existe o hay error de lectura
     */
    public void cargarActivosDesdeCSV(List<Activo> listaDestino, String nombreArchivo) throws ActivoException {
        Path rutaArchivo = Paths.get("src/resources/", nombreArchivo);

        if (!Files.exists(rutaArchivo)) {
            throw new ActivoException("El archivo no existe en la ruta: " + rutaArchivo.toAbsolutePath());
        }

        try (Reader reader = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8);
             CSVReader csvReader = new CSVReader(reader)) {

            String[] linea;
            while ((linea = csvReader.readNext()) != null) {
                if (linea.length >= 4) {
                    String codigo = linea[0].trim();
                    String nombre = linea[1].trim();
                    String ubicacion = linea[2].trim();
                    String tipoTexto = linea[3].trim().toUpperCase();

                    switch (tipoTexto) {
                        case "COMPUTADORA":
                            listaDestino.add(new Computadora(codigo, nombre, ubicacion, "Windows/Genérico"));
                            break;
                        case "IMPRESORA":
                            listaDestino.add(new Impresora(codigo, nombre, ubicacion, "Láser/Tinta"));
                            break;
                        case "PROYECTOR":
                            listaDestino.add(new Proyector(codigo, nombre, ubicacion, 0));
                            break;
                        default:
                            System.out.println("AVISO: Tipo desconocido '" + tipoTexto + "' en activo " + codigo);
                    }
                }
            }
        } catch (Exception e) {
            throw new ActivoException("Error procesando CSV: " + e.getMessage());
        }
    }
}