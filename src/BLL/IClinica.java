package BLL;

import DAL.Paciente;
import DAL.Medico;
import DAL.Cita;
import java.util.ArrayList;
import java.util.Map;

public interface IClinica {

    // ==================== GESTIÓN DE PACIENTES ====================

    boolean registrarPaciente(Paciente paciente);

    Paciente buscarPacientePorCedula(String cedula);

    ArrayList<Paciente> buscarPacientesPorNombre(String nombre);

    boolean modificarPaciente(String cedula, Paciente pacienteActualizado);

    boolean eliminarPaciente(String cedula);

    ArrayList<Paciente> listarTodosPacientes();

    int obtenerCantidadPacientes();


    // ==================== GESTIÓN DE MÉDICOS ====================

    boolean registrarMedico(Medico medico);

    Medico buscarMedicoPorCodigo(String codigo);

    Medico buscarMedicoPorCedula(String cedula);

    ArrayList<Medico> buscarMedicosPorEspecialidad(String especialidad);

    ArrayList<Medico> buscarMedicosPorNombre(String nombre);

    boolean modificarMedico(String codigo, Medico medicoActualizado);

    boolean eliminarMedico(String codigo);

    ArrayList<Medico> listarTodosMedicos();

    int obtenerCantidadMedicos();

    ArrayList<String> listarEspecialidades();


    // ==================== GESTIÓN DE CITAS ====================

    String generarCodigoCita();

    boolean agendarCita(Cita cita);

    Cita buscarCitaPorCodigo(String codigo);

    boolean modificarCita(String codigo, Cita citaActualizada);

    boolean cancelarCita(String codigo);

    boolean completarCita(String codigo, String diagnostico, String observaciones);

    boolean iniciarConsulta(String codigo);

    ArrayList<Cita> listarTodasCitas();

    ArrayList<Cita> listarCitasPorPaciente(String cedulaPaciente);

    ArrayList<Cita> listarCitasPorMedico(String codigoMedico);

    ArrayList<Cita> listarCitasPorFecha(String fecha);

    ArrayList<Cita> listarCitasPorEstado(String estado);

    ArrayList<Cita> listarCitasDeHoy();

    int obtenerCantidadCitas();


    // ==================== REPORTES Y ESTADÍSTICAS ====================

    Map<String, Integer> obtenerEstadisticasGenerales();

    Medico obtenerMedicoConMasCitas();

    double calcularIngresosTotales();
}
