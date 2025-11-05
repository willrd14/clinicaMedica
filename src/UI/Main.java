package UI;

import DAL.Paciente;
import DAL.Medico;
import DAL.Cita;
import BLL.GestionClinica;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Map;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static GestionClinica gestionClinica = new GestionClinica();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║     BIENVENIDO AL SISTEMA DE GESTIÓN DE CLÍNICA       ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();

        // Mostrar menú principal
        mostrarMenuPrincipal();
    }

    // ==================== MENÚ PRINCIPAL ====================

    public static void mostrarMenuPrincipal() {
        int opcion;

        do {
            System.out.println("\n╔══════════════════════════════════════════════════════╗");
            System.out.println("║          SISTEMA DE GESTIÓN DE CLÍNICA MÉDICA          ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Gestión de Pacientes                               ║");
            System.out.println("║  2. Gestión de Médicos                                 ║");
            System.out.println("║  3. Gestión de Citas Médicas                           ║");
            System.out.println("║  4. Consultas y Reportes                               ║");
            System.out.println("║  5. Estadísticas del Sistema                           ║");
            System.out.println("║  6. Acerca del Sistema                                 ║");
            System.out.println("║  7. Salir del Sistema                                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            System.out.print("→ Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    menuGestionPacientes();
                    break;
                case 2:
                    menuGestionMedicos();
                    break;
                case 3:
                    menuGestionCitas();
                    break;
                case 4:
                    menuConsultasReportes();
                    break;
                case 5:
                    mostrarEstadisticas();
                    break;
                case 6:
                    mostrarAcercaDe();
                    break;
                case 7:
                    System.out.println("\n╔════════════════════════════════════════════════════════╗");
                    System.out.println("║         ¡Gracias por usar nuestro sistema!               ║");
                    System.out.println("║     Sistema de Gestión de Clínica - INF-5150-14          ║");
                    System.out.println("╚══════════════════════════════════════════════════════════╝");
                    break;
                default:
                    System.out.println("⚠ Opción inválida. Por favor intente nuevamente.");
            }

        } while (opcion != 7);
    }

    // ==================== MENÚ GESTIÓN DE PACIENTES ====================

    public static void menuGestionPacientes() {
        int opcion;

        do {
            System.out.println("\n╔══════════════════════════════════════════════════════╗");
            System.out.println("║              GESTIÓN DE PACIENTES                      ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Registrar Nuevo Paciente                           ║");
            System.out.println("║  2. Buscar Paciente por Cédula                         ║");
            System.out.println("║  3. Buscar Pacientes por Nombre                        ║");
            System.out.println("║  4. Modificar Datos de Paciente                        ║");
            System.out.println("║  5. Eliminar Paciente                                  ║");
            System.out.println("║  6. Listar Todos los Pacientes                         ║");
            System.out.println("║  7. Volver al Menú Principal                           ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            System.out.print("→ Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    registrarPaciente();
                    break;
                case 2:
                    buscarPacientePorCedula();
                    break;
                case 3:
                    buscarPacientesPorNombre();
                    break;
                case 4:
                    modificarPaciente();
                    break;
                case 5:
                    eliminarPaciente();
                    break;
                case 6:
                    listarPacientes();
                    break;
                case 7:
                    System.out.println("→ Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("⚠ Opción inválida.");
            }

        } while (opcion != 7);
    }

    public static void registrarPaciente() {
        System.out.println("\n═════════════════════════════════════════════════════");
        System.out.println("         REGISTRAR NUEVO PACIENTE");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Cédula: ");
        String cedula = scanner.nextLine().trim();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine().trim();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine().trim();

        System.out.print("Dirección: ");
        String direccion = scanner.nextLine().trim();

        System.out.print("Fecha de Nacimiento (DD/MM/AAAA): ");
        String fechaNac = scanner.nextLine().trim();

        System.out.print("Grupo Sanguíneo (Opcional): ");
        String grupoSanguineo = scanner.nextLine().trim();

        System.out.print("Alergias (Opcional): ");
        String alergias = scanner.nextLine().trim();

        System.out.print("Seguro Médico (Opcional): ");
        String seguro = scanner.nextLine().trim();

        Paciente paciente = new Paciente(cedula, nombre, apellido, telefono, direccion,
                fechaNac, grupoSanguineo, alergias, seguro);

        if (gestionClinica.registrarPaciente(paciente)) {
            System.out.println("\n✓ Paciente registrado exitosamente!");
            System.out.println("═══════════════════════════════════════════════════════");
        } else {
            System.out.println("\n✗ Error al registrar paciente.");
            System.out.println("═══════════════════════════════════════════════════════");
        }
    }

    public static void buscarPacientePorCedula() {
        System.out.println("\n═════════════════════════════════════════════════════");
        System.out.println("         BUSCAR PACIENTE POR CÉDULA");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese cédula del paciente: ");
        String cedula = scanner.nextLine().trim();

        Paciente paciente = gestionClinica.buscarPacientePorCedula(cedula);

        if (paciente != null) {
            System.out.println("\n✓ Paciente encontrado:");
            System.out.println("───────────────────────────────────────────────────────");
            System.out.println(paciente.obtenerInformacionCompleta());
        } else {
            System.out.println("\n✗ Paciente no encontrado.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void buscarPacientesPorNombre() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         BUSCAR PACIENTES POR NOMBRE");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese nombre a buscar: ");
        String nombre = scanner.nextLine().trim();

        ArrayList<Paciente> pacientes = gestionClinica.buscarPacientesPorNombre(nombre);

        if (pacientes.isEmpty()) {
            System.out.println("\n✗ No se encontraron pacientes.");
        } else {
            System.out.println("\n✓ Se encontraron " + pacientes.size() + " paciente(s):");
            System.out.println("───────────────────────────────────────────────────────");
            for (Paciente p : pacientes) {
                System.out.println(p);
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void modificarPaciente() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         MODIFICAR DATOS DE PACIENTE");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese cédula del paciente: ");
        String cedula = scanner.nextLine().trim();

        Paciente paciente = gestionClinica.buscarPacientePorCedula(cedula);

        if (paciente == null) {
            System.out.println("\n✗ Paciente no encontrado.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        System.out.println("\nDatos actuales:");
        System.out.println(paciente);
        System.out.println("\n→ Ingrese los nuevos datos:");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine().trim();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine().trim();

        System.out.print("Dirección: ");
        String direccion = scanner.nextLine().trim();

        System.out.print("Fecha de Nacimiento: ");
        String fechaNac = scanner.nextLine().trim();

        System.out.print("Grupo Sanguíneo: ");
        String grupoSanguineo = scanner.nextLine().trim();

        System.out.print("Alergias: ");
        String alergias = scanner.nextLine().trim();

        System.out.print("Seguro Médico: ");
        String seguro = scanner.nextLine().trim();

        Paciente pacienteActualizado = new Paciente(cedula, nombre, apellido, telefono,
                direccion, fechaNac, grupoSanguineo,
                alergias, seguro);

        if (gestionClinica.modificarPaciente(cedula, pacienteActualizado)) {
            System.out.println("\n✓ Paciente modificado exitosamente!");
        } else {
            System.out.println("\n✗ Error al modificar paciente.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void eliminarPaciente() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         ELIMINAR PACIENTE");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese cédula del paciente: ");
        String cedula = scanner.nextLine().trim();

        Paciente paciente = gestionClinica.buscarPacientePorCedula(cedula);

        if (paciente == null) {
            System.out.println("\n✗ Paciente no encontrado.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        System.out.println("\nDatos del paciente:");
        System.out.println(paciente);
        System.out.print("\n⚠ ¿Está seguro que desea eliminar este paciente? (S/N): ");
        String confirmacion = scanner.nextLine().trim();

        if (confirmacion.equalsIgnoreCase("S")) {
            if (gestionClinica.eliminarPaciente(cedula)) {
                System.out.println("\n✓ Paciente eliminado exitosamente!");
            } else {
                System.out.println("\n✗ Error al eliminar paciente.");
            }
        } else {
            System.out.println("\n→ Operación cancelada.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void listarPacientes() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         LISTA DE TODOS LOS PACIENTES");
        System.out.println("═══════════════════════════════════════════════════════");

        ArrayList<Paciente> pacientes = gestionClinica.listarTodosPacientes();

        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados en el sistema.");
        } else {
            System.out.println("Total de pacientes registrados: " + pacientes.size());
            System.out.println("───────────────────────────────────────────────────────");
            for (int i = 0; i < pacientes.size(); i++) {
                System.out.println((i + 1) + ". " + pacientes.get(i));
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    // ==================== MENÚ GESTIÓN DE MÉDICOS ====================

    public static void menuGestionMedicos() {
        int opcion;

        do {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║               GESTIÓN DE MÉDICOS                       ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Registrar Nuevo Médico                             ║");
            System.out.println("║  2. Buscar Médico por Código                           ║");
            System.out.println("║  3. Buscar Médicos por Especialidad                    ║");
            System.out.println("║  4. Buscar Médicos por Nombre                          ║");
            System.out.println("║  5. Modificar Datos de Médico                          ║");
            System.out.println("║  6. Eliminar Médico                                    ║");
            System.out.println("║  7. Listar Todos los Médicos                           ║");
            System.out.println("║  8. Listar Especialidades Disponibles                  ║");
            System.out.println("║  9. Volver al Menú Principal                           ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            System.out.print("→ Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    registrarMedico();
                    break;
                case 2:
                    buscarMedicoPorCodigo();
                    break;
                case 3:
                    buscarMedicosPorEspecialidad();
                    break;
                case 4:
                    buscarMedicosPorNombre();
                    break;
                case 5:
                    modificarMedico();
                    break;
                case 6:
                    eliminarMedico();
                    break;
                case 7:
                    listarMedicos();
                    break;
                case 8:
                    listarEspecialidades();
                    break;
                case 9:
                    System.out.println("→ Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("⚠ Opción inválida.");
            }

        } while (opcion != 9);
    }

    public static void registrarMedico() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         REGISTRAR NUEVO MÉDICO");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Código del Médico: ");
        String codigo = scanner.nextLine().trim();

        System.out.print("Cédula: ");
        String cedula = scanner.nextLine().trim();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine().trim();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine().trim();

        System.out.print("Dirección: ");
        String direccion = scanner.nextLine().trim();

        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine().trim();

        System.out.print("Correo Electrónico: ");
        String correo = scanner.nextLine().trim();

        System.out.print("Número de Licencia (Opcional): ");
        String licencia = scanner.nextLine().trim();

        System.out.print("Años de Experiencia: ");
        int experiencia = leerEntero();

        System.out.print("Horario de Atención (Opcional): ");
        String horario = scanner.nextLine().trim();

        Medico medico = new Medico(cedula, nombre, apellido, telefono, direccion,
                codigo, especialidad, correo, licencia, experiencia, horario);

        if (gestionClinica.registrarMedico(medico)) {
            System.out.println("\n✓ Médico registrado exitosamente!");
            System.out.println("═══════════════════════════════════════════════════════");
        } else {
            System.out.println("\n✗ Error al registrar médico.");
            System.out.println("═══════════════════════════════════════════════════════");
        }
    }

    public static void buscarMedicoPorCodigo() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         BUSCAR MÉDICO POR CÓDIGO");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese código del médico: ");
        String codigo = scanner.nextLine().trim();

        Medico medico = gestionClinica.buscarMedicoPorCodigo(codigo);

        if (medico != null) {
            System.out.println("\n✓ Médico encontrado:");
            System.out.println("───────────────────────────────────────────────────────");
            System.out.println(medico.obtenerInformacionCompleta());
        } else {
            System.out.println("\n✗ Médico no encontrado.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void buscarMedicosPorEspecialidad() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         BUSCAR MÉDICOS POR ESPECIALIDAD");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese especialidad: ");
        String especialidad = scanner.nextLine().trim();

        ArrayList<Medico> medicos = gestionClinica.buscarMedicosPorEspecialidad(especialidad);

        if (medicos.isEmpty()) {
            System.out.println("\n✗ No se encontraron médicos con esa especialidad.");
        } else {
            System.out.println("\n✓ Se encontraron " + medicos.size() + " médico(s):");
            System.out.println("───────────────────────────────────────────────────────");
            for (Medico m : medicos) {
                System.out.println(m);
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void buscarMedicosPorNombre() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         BUSCAR MÉDICOS POR NOMBRE");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese nombre a buscar: ");
        String nombre = scanner.nextLine().trim();

        ArrayList<Medico> medicos = gestionClinica.buscarMedicosPorNombre(nombre);

        if (medicos.isEmpty()) {
            System.out.println("\n✗ No se encontraron médicos.");
        } else {
            System.out.println("\n✓ Se encontraron " + medicos.size() + " médico(s):");
            System.out.println("───────────────────────────────────────────────────────");
            for (Medico m : medicos) {
                System.out.println(m);
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void modificarMedico() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         MODIFICAR DATOS DE MÉDICO");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese código del médico: ");
        String codigo = scanner.nextLine().trim();

        Medico medico = gestionClinica.buscarMedicoPorCodigo(codigo);

        if (medico == null) {
            System.out.println("\n✗ Médico no encontrado.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        System.out.println("\nDatos actuales:");
        System.out.println(medico);
        System.out.println("\n→ Ingrese los nuevos datos:");

        System.out.print("Cédula: ");
        String cedula = scanner.nextLine().trim();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine().trim();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine().trim();

        System.out.print("Dirección: ");
        String direccion = scanner.nextLine().trim();

        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine().trim();

        System.out.print("Correo: ");
        String correo = scanner.nextLine().trim();

        System.out.print("Número de Licencia: ");
        String licencia = scanner.nextLine().trim();

        System.out.print("Años de Experiencia: ");
        int experiencia = leerEntero();

        System.out.print("Horario de Atención: ");
        String horario = scanner.nextLine().trim();

        Medico medicoActualizado = new Medico(cedula, nombre, apellido, telefono, direccion,
                codigo, especialidad, correo, licencia,
                experiencia, horario);

        if (gestionClinica.modificarMedico(codigo, medicoActualizado)) {
            System.out.println("\n✓ Médico modificado exitosamente!");
        } else {
            System.out.println("\n✗ Error al modificar médico.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void eliminarMedico() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         ELIMINAR MÉDICO");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese código del médico: ");
        String codigo = scanner.nextLine().trim();

        Medico medico = gestionClinica.buscarMedicoPorCodigo(codigo);

        if (medico == null) {
            System.out.println("\n✗ Médico no encontrado.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        System.out.println("\nDatos del médico:");
        System.out.println(medico);
        System.out.print("\n⚠ ¿Está seguro que desea eliminar este médico? (S/N): ");
        String confirmacion = scanner.nextLine().trim();

        if (confirmacion.equalsIgnoreCase("S")) {
            if (gestionClinica.eliminarMedico(codigo)) {
                System.out.println("\n✓ Médico eliminado exitosamente!");
            } else {
                System.out.println("\n✗ Error al eliminar médico.");
            }
        } else {
            System.out.println("\n→ Operación cancelada.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void listarMedicos() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         LISTA DE TODOS LOS MÉDICOS");
        System.out.println("═══════════════════════════════════════════════════════");

        ArrayList<Medico> medicos = gestionClinica.listarTodosMedicos();

        if (medicos.isEmpty()) {
            System.out.println("No hay médicos registrados en el sistema.");
        } else {
            System.out.println("Total de médicos registrados: " + medicos.size());
            System.out.println("───────────────────────────────────────────────────────");
            for (int i = 0; i < medicos.size(); i++) {
                System.out.println((i + 1) + ". " + medicos.get(i));
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void listarEspecialidades() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         ESPECIALIDADES DISPONIBLES");
        System.out.println("═══════════════════════════════════════════════════════");

        ArrayList<String> especialidades = gestionClinica.listarEspecialidades();

        if (especialidades.isEmpty()) {
            System.out.println("No hay especialidades registradas.");
        } else {
            System.out.println("Total de especialidades: " + especialidades.size());
            System.out.println("───────────────────────────────────────────────────────");
            for (int i = 0; i < especialidades.size(); i++) {
                int cantidad = gestionClinica.buscarMedicosPorEspecialidad(especialidades.get(i)).size();
                System.out.println((i + 1) + ". " + especialidades.get(i) +
                        " (" + cantidad + " médico(s))");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    // ==================== MENÚ GESTIÓN DE CITAS ====================

    public static void menuGestionCitas() {
        int opcion;

        do {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║            GESTIÓN DE CITAS MÉDICAS                    ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Agendar Nueva Cita                                 ║");
            System.out.println("║  2. Buscar Cita por Código                             ║");
            System.out.println("║  3. Modificar Cita                                     ║");
            System.out.println("║  4. Cancelar Cita                                      ║");
            System.out.println("║  5. Iniciar Consulta                                   ║");
            System.out.println("║  6. Completar Cita                                     ║");
            System.out.println("║  7. Listar Todas las Citas                             ║");
            System.out.println("║  8. Listar Citas de Hoy                                ║");
            System.out.println("║  9. Volver al Menú Principal                           ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            System.out.print("→ Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    agendarCita();
                    break;
                case 2:
                    buscarCitaPorCodigo();
                    break;
                case 3:
                    modificarCita();
                    break;
                case 4:
                    cancelarCita();
                    break;
                case 5:
                    iniciarConsulta();
                    break;
                case 6:
                    completarCita();
                    break;
                case 7:
                    listarCitas();
                    break;
                case 8:
                    listarCitasDeHoy();
                    break;
                case 9:
                    System.out.println("→ Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("⚠ Opción inválida.");
            }

        } while (opcion != 9);
    }

    public static void agendarCita() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         AGENDAR NUEVA CITA");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Cédula del Paciente: ");
        String cedulaPaciente = scanner.nextLine().trim();

        Paciente paciente = gestionClinica.buscarPacientePorCedula(cedulaPaciente);
        if (paciente == null) {
            System.out.println("\n⚠ Paciente no encontrado. Debe registrarlo primero.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        System.out.println("→ Paciente: " + paciente.getNombre() + " " + paciente.getApellido());

        System.out.print("Código del Médico: ");
        String codigoMedico = scanner.nextLine().trim();

        Medico medico = gestionClinica.buscarMedicoPorCodigo(codigoMedico);
        if (medico == null) {
            System.out.println("\n⚠ Médico no encontrado.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        System.out.println("→ Médico: " + medico.getPresentacionFormal());

        System.out.print("Fecha de la Cita (DD/MM/AAAA): ");
        String fecha = scanner.nextLine().trim();

        System.out.print("Hora de la Cita (HH:MM): ");
        String hora = scanner.nextLine().trim();

        System.out.print("Motivo de la Consulta: ");
        String motivo = scanner.nextLine().trim();

        System.out.print("Costo de la Consulta: $");
        double costo = leerDouble();

        String codigo = gestionClinica.generarCodigoCita();
        Cita cita = new Cita(codigo, cedulaPaciente, codigoMedico, fecha, hora, motivo,
                "Programada", null, null, costo);

        if (gestionClinica.agendarCita(cita)) {
            System.out.println("\n✓ Cita agendada exitosamente!");
            System.out.println("───────────────────────────────────────────────────────");
            System.out.println("Código de Cita: " + codigo);
            System.out.println("Paciente: " + paciente.getNombre() + " " + paciente.getApellido());
            System.out.println("Médico: " + medico.getPresentacionFormal());
            System.out.println("Fecha: " + fecha + " - Hora: " + hora);
            System.out.println("Costo: $" + String.format("%.2f", costo));
        } else {
            System.out.println("\n✗ Error al agendar cita.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void buscarCitaPorCodigo() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         BUSCAR CITA POR CÓDIGO");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese código de la cita: ");
        String codigo = scanner.nextLine().trim();

        Cita cita = gestionClinica.buscarCitaPorCodigo(codigo);

        if (cita != null) {
            System.out.println("\n✓ Cita encontrada:");
            System.out.println("───────────────────────────────────────────────────────");
            System.out.println(cita.obtenerInformacionCompleta());

            // Mostrar información adicional del paciente y médico
            Paciente paciente = gestionClinica.buscarPacientePorCedula(cita.getCedulaPaciente());
            Medico medico = gestionClinica.buscarMedicoPorCodigo(cita.getCodigoMedico());

            if (paciente != null) {
                System.out.println("\nPaciente: " + paciente.getNombre() + " " + paciente.getApellido());
            }
            if (medico != null) {
                System.out.println("Médico: " + medico.getPresentacionFormal());
            }
        } else {
            System.out.println("\n✗ Cita no encontrada.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void modificarCita() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         MODIFICAR CITA");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese código de la cita: ");
        String codigo = scanner.nextLine().trim();

        Cita cita = gestionClinica.buscarCitaPorCodigo(codigo);

        if (cita == null) {
            System.out.println("\n✗ Cita no encontrada.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        if (!cita.puedeSerModificada()) {
            System.out.println("\n⚠ Esta cita no puede ser modificada en su estado actual: " + cita.getEstado());
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        System.out.println("\nDatos actuales:");
        System.out.println(cita);
        System.out.println("\n→ Ingrese los nuevos datos:");

        System.out.print("Nueva Fecha (DD/MM/AAAA): ");
        String fecha = scanner.nextLine().trim();

        System.out.print("Nueva Hora (HH:MM): ");
        String hora = scanner.nextLine().trim();

        System.out.print("Nuevo Motivo: ");
        String motivo = scanner.nextLine().trim();

        System.out.print("Observaciones: ");
        String observaciones = scanner.nextLine().trim();

        System.out.print("Costo: $");
        double costo = leerDouble();

        Cita citaActualizada = new Cita(codigo, cita.getCedulaPaciente(), cita.getCodigoMedico(),
                fecha, hora, motivo, cita.getEstado(),
                cita.getDiagnostico(), observaciones, costo);

        if (gestionClinica.modificarCita(codigo, citaActualizada)) {
            System.out.println("\n✓ Cita modificada exitosamente!");
        } else {
            System.out.println("\n✗ Error al modificar cita.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void cancelarCita() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         CANCELAR CITA");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese código de la cita: ");
        String codigo = scanner.nextLine().trim();

        Cita cita = gestionClinica.buscarCitaPorCodigo(codigo);

        if (cita == null) {
            System.out.println("\n✗ Cita no encontrada.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        System.out.println("\nDatos de la cita:");
        System.out.println(cita);
        System.out.print("\n⚠ ¿Está seguro que desea cancelar esta cita? (S/N): ");
        String confirmacion = scanner.nextLine().trim();

        if (confirmacion.equalsIgnoreCase("S")) {
            if (gestionClinica.cancelarCita(codigo)) {
                System.out.println("\n✓ Cita cancelada exitosamente!");
            } else {
                System.out.println("\n✗ Error al cancelar cita.");
            }
        } else {
            System.out.println("\n→ Operación cancelada.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void iniciarConsulta() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         INICIAR CONSULTA");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese código de la cita: ");
        String codigo = scanner.nextLine().trim();

        Cita cita = gestionClinica.buscarCitaPorCodigo(codigo);

        if (cita == null) {
            System.out.println("\n✗ Cita no encontrada.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        System.out.println("\nCita: " + cita.getResumen());

        if (gestionClinica.iniciarConsulta(codigo)) {
            System.out.println("\n✓ Consulta iniciada exitosamente!");
            System.out.println("→ Estado cambiado a: En Proceso");
        } else {
            System.out.println("\n✗ Error al iniciar consulta.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void completarCita() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         COMPLETAR CITA");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese código de la cita: ");
        String codigo = scanner.nextLine().trim();

        Cita cita = gestionClinica.buscarCitaPorCodigo(codigo);

        if (cita == null) {
            System.out.println("\n✗ Cita no encontrada.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        System.out.println("\nCita: " + cita.getResumen());
        System.out.println("\n→ Ingrese los datos de la consulta:");

        System.out.print("Diagnóstico: ");
        String diagnostico = scanner.nextLine().trim();

        System.out.print("Observaciones: ");
        String observaciones = scanner.nextLine().trim();

        if (gestionClinica.completarCita(codigo, diagnostico, observaciones)) {
            System.out.println("\n✓ Cita completada exitosamente!");
            System.out.println("→ Estado cambiado a: Completada");
        } else {
            System.out.println("\n✗ Error al completar cita.");
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void listarCitas() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         LISTA DE TODAS LAS CITAS");
        System.out.println("═══════════════════════════════════════════════════════");

        ArrayList<Cita> citas = gestionClinica.listarTodasCitas();

        if (citas.isEmpty()) {
            System.out.println("No hay citas registradas en el sistema.");
        } else {
            System.out.println("Total de citas registradas: " + citas.size());
            System.out.println("───────────────────────────────────────────────────────");
            for (int i = 0; i < citas.size(); i++) {
                System.out.println((i + 1) + ". " + citas.get(i));
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void listarCitasDeHoy() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         CITAS DE HOY");
        System.out.println("═══════════════════════════════════════════════════════");

        ArrayList<Cita> citas = gestionClinica.listarCitasDeHoy();

        if (citas.isEmpty()) {
            System.out.println("No hay citas programadas para hoy.");
        } else {
            System.out.println("Total de citas de hoy: " + citas.size());
            System.out.println("───────────────────────────────────────────────────────");
            for (int i = 0; i < citas.size(); i++) {
                Cita c = citas.get(i);
                System.out.println((i + 1) + ". " + c);

                Paciente p = gestionClinica.buscarPacientePorCedula(c.getCedulaPaciente());
                Medico m = gestionClinica.buscarMedicoPorCodigo(c.getCodigoMedico());

                if (p != null) System.out.println("   Paciente: " + p.getNombre() + " " + p.getApellido());
                if (m != null) System.out.println("   Médico: " + m.getPresentacionFormal());
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    // ==================== MENÚ CONSULTAS Y REPORTES ====================

    public static void menuConsultasReportes() {
        int opcion;

        do {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║            CONSULTAS Y REPORTES                        ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Citas por Paciente                                 ║");
            System.out.println("║  2. Citas por Médico                                   ║");
            System.out.println("║  3. Citas por Fecha                                    ║");
            System.out.println("║  4. Citas por Estado                                   ║");
            System.out.println("║  5. Volver al Menú Principal                           ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            System.out.print("→ Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    citasPorPaciente();
                    break;
                case 2:
                    citasPorMedico();
                    break;
                case 3:
                    citasPorFecha();
                    break;
                case 4:
                    citasPorEstado();
                    break;
                case 5:
                    System.out.println("→ Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("⚠ Opción inválida.");
            }

        } while (opcion != 5);
    }

    public static void citasPorPaciente() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         CITAS POR PACIENTE");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese cédula del paciente: ");
        String cedula = scanner.nextLine().trim();

        Paciente paciente = gestionClinica.buscarPacientePorCedula(cedula);

        if (paciente == null) {
            System.out.println("\n✗ Paciente no encontrado.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        ArrayList<Cita> citas = gestionClinica.listarCitasPorPaciente(cedula);

        System.out.println("\nPaciente: " + paciente.getNombre() + " " + paciente.getApellido());
        System.out.println("Total de citas: " + citas.size());
        System.out.println("───────────────────────────────────────────────────────");

        if (citas.isEmpty()) {
            System.out.println("No tiene citas registradas.");
        } else {
            for (int i = 0; i < citas.size(); i++) {
                System.out.println((i + 1) + ". " + citas.get(i));
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void citasPorMedico() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         CITAS POR MÉDICO");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese código del médico: ");
        String codigo = scanner.nextLine().trim();

        Medico medico = gestionClinica.buscarMedicoPorCodigo(codigo);

        if (medico == null) {
            System.out.println("\n✗ Médico no encontrado.");
            System.out.println("═══════════════════════════════════════════════════════");
            return;
        }

        ArrayList<Cita> citas = gestionClinica.listarCitasPorMedico(codigo);

        System.out.println("\nMédico: " + medico.getPresentacionFormal());
        System.out.println("Total de citas: " + citas.size());
        System.out.println("───────────────────────────────────────────────────────");

        if (citas.isEmpty()) {
            System.out.println("No tiene citas registradas.");
        } else {
            for (int i = 0; i < citas.size(); i++) {
                System.out.println((i + 1) + ". " + citas.get(i));
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void citasPorFecha() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         CITAS POR FECHA");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.print("Ingrese fecha (DD/MM/AAAA): ");
        String fecha = scanner.nextLine().trim();

        ArrayList<Cita> citas = gestionClinica.listarCitasPorFecha(fecha);

        System.out.println("\nFecha: " + fecha);
        System.out.println("Total de citas: " + citas.size());
        System.out.println("───────────────────────────────────────────────────────");

        if (citas.isEmpty()) {
            System.out.println("No hay citas para esta fecha.");
        } else {
            for (int i = 0; i < citas.size(); i++) {
                System.out.println((i + 1) + ". " + citas.get(i));
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void citasPorEstado() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         CITAS POR ESTADO");
        System.out.println("═══════════════════════════════════════════════════════");

        System.out.println("Estados disponibles:");
        System.out.println("1. Programada");
        System.out.println("2. En Proceso");
        System.out.println("3. Completada");
        System.out.println("4. Cancelada");
        System.out.print("\nIngrese estado: ");
        String estado = scanner.nextLine().trim();

        ArrayList<Cita> citas = gestionClinica.listarCitasPorEstado(estado);

        System.out.println("\nEstado: " + estado);
        System.out.println("Total de citas: " + citas.size());
        System.out.println("───────────────────────────────────────────────────────");

        if (citas.isEmpty()) {
            System.out.println("No hay citas con este estado.");
        } else {
            for (int i = 0; i < citas.size(); i++) {
                System.out.println((i + 1) + ". " + citas.get(i));
                System.out.println("───────────────────────────────────────────────────────");
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    // ==================== ESTADÍSTICAS ====================

    public static void mostrarEstadisticas() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║          ESTADÍSTICAS DEL SISTEMA                      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        Map<String, Integer> stats = gestionClinica.obtenerEstadisticasGenerales();

        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│ REGISTROS GENERALES                                    │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.println("│ Total de Pacientes:        " + String.format("%-25d", stats.get("TotalPacientes")) + "│");
        System.out.println("│ Total de Médicos:          " + String.format("%-25d", stats.get("TotalMedicos")) + "│");
        System.out.println("│ Total de Citas:            " + String.format("%-25d", stats.get("TotalCitas")) + "│");
        System.out.println("└────────────────────────────────────────────────────────┘");

        System.out.println("\n┌────────────────────────────────────────────────────────┐");
        System.out.println("│ ESTADO DE CITAS                                        │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.println("│ Citas Programadas:         " + String.format("%-25d", stats.get("CitasProgramadas")) + "│");
        System.out.println("│ Citas Completadas:         " + String.format("%-25d", stats.get("CitasCompletadas")) + "│");
        System.out.println("│ Citas Canceladas:          " + String.format("%-25d", stats.get("CitasCanceladas")) + "│");
        System.out.println("│ Citas de Hoy:              " + String.format("%-25d", stats.get("CitasDeHoy")) + "│");
        System.out.println("└────────────────────────────────────────────────────────┘");

        // Médico con más citas
        Medico medicoTop = gestionClinica.obtenerMedicoConMasCitas();
        if (medicoTop != null) {
            System.out.println("\n┌────────────────────────────────────────────────────────┐");
            System.out.println("│ MÉDICO MÁS SOLICITADO                                  │");
            System.out.println("├────────────────────────────────────────────────────────┤");
            System.out.println("│ " + medicoTop.getPresentacionFormal());
            System.out.println("└────────────────────────────────────────────────────────┘");
        }

        // Ingresos totales
        double ingresos = gestionClinica.calcularIngresosTotales();
        System.out.println("\n┌────────────────────────────────────────────────────────┐");
        System.out.println("│ INGRESOS TOTALES                                       │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.println("│ Total de Ingresos:  $" + String.format("%-32.2f", ingresos) + "│");
        System.out.println("└────────────────────────────────────────────────────────┘");

        // Especialidades
        ArrayList<String> especialidades = gestionClinica.listarEspecialidades();
        if (!especialidades.isEmpty()) {
            System.out.println("\n┌────────────────────────────────────────────────────────┐");
            System.out.println("│ ESPECIALIDADES DISPONIBLES                             │");
            System.out.println("├────────────────────────────────────────────────────────┤");
            for (String esp : especialidades) {
                int cant = gestionClinica.buscarMedicosPorEspecialidad(esp).size();
                System.out.println("│ • " + String.format("%-40s", esp) + " (" + cant + ")      │");
            }
            System.out.println("└────────────────────────────────────────────────────────┘");
        }
    }

    // ==================== ACERCA DE ====================

    public static void mostrarAcercaDe() {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║          ACERCA DEL SISTEMA                            ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║                                                        ║");
        System.out.println("║  Sistema de Gestión de Clínica Médica                  ║");
        System.out.println("║                                                        ║");
        System.out.println("║  Curso:       INF-5150 Lab Lenguaje de Programación    ║");
        System.out.println("║               II - Java                                ║");
        System.out.println("║  Sección:     INF-5150-14                              ║");
        System.out.println("║  Estudiante:  Williams R. Villavizar Hernandez         ║");
        System.out.println("║  Examen:      Segundo Parcial                          ║");
        System.out.println("║                                                        ║");
        System.out.println("║  Tecnología:  Java - POO                               ║");
        System.out.println("║  Arquitectura: 3 Capas                                 ║");
        System.out.println("║               • DAL (Entidades)                        ║");
        System.out.println("║               • BLL (Lógica de Negocio)                ║");
        System.out.println("║               • UI (Interfaz de Usuario)               ║");
        System.out.println("║                                                        ║");
        System.out.println("║  Colecciones: ArrayList, HashMap                       ║");
        System.out.println("║  Paradigma:   Programación Orientada a Objetos         ║");
        System.out.println("║                                                        ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  FUNCIONALIDADES DEL SISTEMA                           ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  ✓ Gestión Completa de Pacientes (CRUD)                ║");
        System.out.println("║  ✓ Gestión Completa de Médicos (CRUD)                  ║");
        System.out.println("║  ✓ Gestión Completa de Citas Médicas (CRUD)            ║");
        System.out.println("║  ✓ Búsquedas por múltiples criterios                   ║");
        System.out.println("║  ✓ Consultas y Reportes especializados                 ║");
        System.out.println("║  ✓ Estadísticas del sistema en tiempo real             ║");
        System.out.println("║  ✓ Validaciones de integridad de datos                 ║");
        System.out.println("║  ✓ Control de disponibilidad de médicos                ║");
        System.out.println("║  ✓ Cálculo automático de ingresos                      ║");
        System.out.println("║                                                        ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  CONCEPTOS APLICADOS                                   ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  • Herencia (Persona → Paciente, Médico)               ║");
        System.out.println("║  • Encapsulamiento (Getters/Setters)                   ║");
        System.out.println("║  • Polimorfismo (toString, métodos override)           ║");
        System.out.println("║  • Interfaces (IClinica)                               ║");
        System.out.println("║  • Colecciones (ArrayList para almacenamiento)         ║");
        System.out.println("║  • Separación de responsabilidades (3 capas)           ║");
        System.out.println("║  • Validación de reglas de negocio                     ║");
        System.out.println("║                                                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println("\n           © 2025 - Sistema de Gestión de Clínica");
        System.out.println("              Desarrollado con Java ☕");
    }

    // ==================== MÉTODOS AUXILIARES ====================

    public static int leerEntero() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1; // Retorna -1 si no es un número válido
        }
    }

    public static double leerDouble() {
        try {
            String input = scanner.nextLine().trim();
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return 0.0; // Retorna 0.0 si no es un número válido
        }
    }

    public static void pausar() {
        System.out.print("\nPresione Enter para continuar...");
        scanner.nextLine();
    }
}