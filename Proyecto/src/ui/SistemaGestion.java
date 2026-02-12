package ui;

import model.Activo;
import model.EstadoIncidencia;
import model.EstadoActivo;
import service.ServicioGestion;
import java.util.Scanner;

/**
 * Clase principal que contiene el método main y la interfaz de consola.
 * Gestiona la interacción con el usuario mediante menús.
 *
 * @author INSUASTI RODRIGUEZ STEVEN GABRIEL
 * @author GONZALEZ BAQUERIZO JEREMY FREDDY
 * @version POO - 2025-2026 C2
 * @since 05-feb-2026
 */
public class SistemaGestion {
    private static ServicioGestion servicio = new ServicioGestion();
    private static Scanner sc = new Scanner(System.in);

    /**
     * Punto de entrada principal de la aplicación.
     * Ejecuta el bucle del menú hasta que el usuario decida salir.
     *
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        int opcion = -1;
        do {
            mostrarMenu();
            try {
                String entrada = sc.nextLine();
                if (entrada.trim().isEmpty()) continue;
                opcion = Integer.parseInt(entrada);

                switch (opcion) {
                    case 1:
                        System.out.print("Nombre archivo CSV (en src/resources/): ");
                        servicio.cargarActivosCSV(sc.nextLine());
                        System.out.println("Carga completada.");
                        break;
                    case 2:
                        registrarActivoMenu();
                        break;
                    case 3:
                        System.out.print("Cód Activo: "); String ca = sc.nextLine();
                        System.out.print("Cód Incidencia: "); String ci = sc.nextLine();
                        System.out.print("Descripción: "); String d = sc.nextLine();
                        servicio.registrarIncidencia(ci, ca, d);
                        System.out.println("Incidencia registrada.");
                        break;
                    case 4:
                        System.out.print("Cód Incidencia: "); String ci2 = sc.nextLine();
                        System.out.println("1.EN_PROGRESO 2.RESUELTA 3.CERRADA");
                        int est = Integer.parseInt(sc.nextLine());

                        EstadoIncidencia ei;
                        if (est == 1) ei = EstadoIncidencia.EN_PROGRESO;
                        else if (est == 2) ei = EstadoIncidencia.RESUELTA;
                        else ei = EstadoIncidencia.CERRADA;

                        servicio.cambiarEstadoIncidencia(ci2, ei);
                        System.out.println("Estado actualizado.");
                        break;
                    case 5:
                        System.out.println("\n--- LISTA DE ACTIVOS ---");
                        for (Activo activo : servicio.getActivos()) {
                            System.out.println(activo);
                        }
                        break;
                    case 6:
                        System.out.println("\n--- ESTADÍSTICAS ---");
                        System.out.println(servicio.obtenerEstadisticas());
                        break;
                    case 7:
                        servicio.exportarReportes();
                        System.out.println("Reportes generados en src/report/.");
                        break;
                    case 8:
                        System.out.print("Código Activo: "); String cAct = sc.nextLine();
                        System.out.println("1.OPERATIVO 2.MANTENIMIENTO 3.FUERA_SERVICIO");
                        int eAct = Integer.parseInt(sc.nextLine());

                        EstadoActivo ea;
                        if (eAct == 2) ea = EstadoActivo.ENMANTENIMIENTO;
                        else if (eAct == 3) ea = EstadoActivo.FUERA_DE_SERVICIO;
                        else ea = EstadoActivo.OPERATIVO;

                        servicio.cambiarEstadoActivo(cAct, ea);
                        System.out.println("Estado del activo actualizado.");
                        break;
                    case 9:
                        servicio.guardarCambios();
                        System.out.println("Guardando y saliendo...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        } while (opcion != 9);
    }

    /**
     * Muestra el submenú y solicita datos para registrar un nuevo activo.
     */
    private static void registrarActivoMenu() {
        System.out.println("1.Computadora 2.Impresora 3.Proyector");
        String inputTipo = sc.nextLine();

        if(!inputTipo.matches("[1-3]")) {
            System.out.println("Tipo inválido.");
            return;
        }
        int tipo = Integer.parseInt(inputTipo);

        System.out.print("Código: ");
        String c = sc.nextLine();
        System.out.print("Nombre: ");
        String n = sc.nextLine();
        System.out.print("Ubicación: ");
        String u = sc.nextLine();

        if (tipo == 1) {
            System.out.print("OS: ");
            servicio.registrarComputadora(c, n, u, sc.nextLine());
        } else if (tipo == 2) {
            System.out.print("Tecnología: ");
            servicio.registrarImpresora(c, n, u, sc.nextLine());
        } else if (tipo == 3) {
            System.out.print("Horas Lámpara: ");
            try {
                int horas = Integer.parseInt(sc.nextLine());
                servicio.registrarProyector(c, n, u, horas);
            } catch (NumberFormatException e) {
                System.out.println("Error: Las horas deben ser un número entero.");
            }
        }
        System.out.println("Activo registrado exitosamente.");
    }

    /**
     * Imprime las opciones del menú principal en consola.
     */
    private static void mostrarMenu() {
        System.out.println("\n--- GESTIÓN DE ACTIVOS ---");
        System.out.println("1. Cargar CSV        2. Nuevo Activo");
        System.out.println("3. Nueva Incidencia  4. Est. Incidencia");
        System.out.println("5. Ver Lista         6. Estadísticas");
        System.out.println("7. Reportes          8. Est. Activo");
        System.out.println("9. Guardar y Salir");
        System.out.print("Opción: ");
    }
}