package BLL;

import DAL.Paciente;
import DAL.Medico;
import DAL.Cita;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GestionClinica {

    // Colecciones para almacenar las entidades
    private ArrayList<Paciente> listaPacientes;
    private ArrayList<Medico> listaMedicos;
    private ArrayList<Cita> listaCitas;

    // Contador para generar códigos automáticos
    private int contadorCitas;

    // Constructor
    public GestionClinica() {
        this.listaPacientes = new ArrayList<>();
        this.listaMedicos = new ArrayList<>();
        this.listaCitas = new ArrayList<>();
        this.contadorCitas = 1;
    }

    // ==================== GESTIÓN DE PACIENTES ====================

    public boolean registrarPaciente(Paciente paciente) {
        // Validar que no exista otro paciente con la misma cédula
        if (buscarPacientePorCedula(paciente.getCedula()) != null) {
            System.out.println("Error: Ya existe un paciente con la cédula " + paciente.getCedula());
            return false;
        }

        // Validar datos obligatorios
        if (paciente.getCedula() == null || paciente.getCedula().isEmpty()) {
            System.out.println("Error: La cédula es obligatoria");
            return false;
        }

        if (paciente.getNombre() == null || paciente.getNombre().isEmpty()) {
            System.out.println("Error: El nombre es obligatorio");
            return false;
        }

        return listaPacientes.add(paciente);
    }

    public Paciente buscarPacientePorCedula(String cedula) {
        for (Paciente paciente : listaPacientes) {
            if (paciente.getCedula().equals(cedula)) {
                return paciente;
            }
        }
        return null;
    }

    public ArrayList<Paciente> buscarPacientesPorNombre(String nombre) {
        ArrayList<Paciente> resultados = new ArrayList<>();
        String nombreBusqueda = nombre.toLowerCase();

        for (Paciente paciente : listaPacientes) {
            String nombreCompleto = (paciente.getNombre() + " " + paciente.getApellido()).toLowerCase();
            if (nombreCompleto.contains(nombreBusqueda)) {
                resultados.add(paciente);
            }
        }

        return resultados;
    }

    public boolean modificarPaciente(String cedula, Paciente pacienteActualizado) {
        Paciente paciente = buscarPacientePorCedula(cedula);

        if (paciente == null) {
            System.out.println("Error: Paciente no encontrado");
            return false;
        }

        // Actualizar datos
        paciente.setNombre(pacienteActualizado.getNombre());
        paciente.setApellido(pacienteActualizado.getApellido());
        paciente.setTelefono(pacienteActualizado.getTelefono());
        paciente.setDireccion(pacienteActualizado.getDireccion());
        paciente.setFechaNacimiento(pacienteActualizado.getFechaNacimiento());
        paciente.setGrupoSanguineo(pacienteActualizado.getGrupoSanguineo());
        paciente.setAlergias(pacienteActualizado.getAlergias());
        paciente.setSeguroMedico(pacienteActualizado.getSeguroMedico());

        return true;
    }

    public boolean eliminarPaciente(String cedula) {
        Paciente paciente = buscarPacientePorCedula(cedula);

        if (paciente == null) {
            System.out.println("Error: Paciente no encontrado");
            return false;
        }

        // Verificar si tiene citas activas
        if (tieneCitasActivas(cedula)) {
            System.out.println("Error: El paciente tiene citas activas. Cancele las citas primero.");
            return false;
        }

        return listaPacientes.remove(paciente);
    }

    public ArrayList<Paciente> listarTodosPacientes() {
        return new ArrayList<>(listaPacientes);
    }

    public int obtenerCantidadPacientes() {
        return listaPacientes.size();
    }

    // ==================== GESTIÓN DE MÉDICOS ====================

    public boolean registrarMedico(Medico medico) {
        // Validar que no exista otro médico con el mismo código
        if (buscarMedicoPorCodigo(medico.getCodigoMedico()) != null) {
            System.out.println("Error: Ya existe un médico con el código " + medico.getCodigoMedico());
            return false;
        }

        // Validar que no exista otro médico con la misma cédula
        if (buscarMedicoPorCedula(medico.getCedula()) != null) {
            System.out.println("Error: Ya existe un médico con la cédula " + medico.getCedula());
            return false;
        }

        // Validar datos obligatorios
        if (medico.getCodigoMedico() == null || medico.getCodigoMedico().isEmpty()) {
            System.out.println("Error: El código del médico es obligatorio");
            return false;
        }

        if (medico.getEspecialidad() == null || medico.getEspecialidad().isEmpty()) {
            System.out.println("Error: La especialidad es obligatoria");
            return false;
        }

        return listaMedicos.add(medico);
    }

    public Medico buscarMedicoPorCodigo(String codigo) {
        for (Medico medico : listaMedicos) {
            if (medico.getCodigoMedico().equals(codigo)) {
                return medico;
            }
        }
        return null;
    }

    public Medico buscarMedicoPorCedula(String cedula) {
        for (Medico medico : listaMedicos) {
            if (medico.getCedula().equals(cedula)) {
                return medico;
            }
        }
        return null;
    }

    public ArrayList<Medico> buscarMedicosPorEspecialidad(String especialidad) {
        ArrayList<Medico> resultados = new ArrayList<>();

        for (Medico medico : listaMedicos) {
            if (medico.getEspecialidad().equalsIgnoreCase(especialidad)) {
                resultados.add(medico);
            }
        }

        return resultados;
    }

    public ArrayList<Medico> buscarMedicosPorNombre(String nombre) {
        ArrayList<Medico> resultados = new ArrayList<>();
        String nombreBusqueda = nombre.toLowerCase();

        for (Medico medico : listaMedicos) {
            String nombreCompleto = (medico.getNombre() + " " + medico.getApellido()).toLowerCase();
            if (nombreCompleto.contains(nombreBusqueda)) {
                resultados.add(medico);
            }
        }

        return resultados;
    }

    public boolean modificarMedico(String codigo, Medico medicoActualizado) {
        Medico medico = buscarMedicoPorCodigo(codigo);

        if (medico == null) {
            System.out.println("Error: Médico no encontrado");
            return false;
        }

        // Actualizar datos
        medico.setNombre(medicoActualizado.getNombre());
        medico.setApellido(medicoActualizado.getApellido());
        medico.setTelefono(medicoActualizado.getTelefono());
        medico.setDireccion(medicoActualizado.getDireccion());
        medico.setEspecialidad(medicoActualizado.getEspecialidad());
        medico.setCorreo(medicoActualizado.getCorreo());
        medico.setNumeroLicencia(medicoActualizado.getNumeroLicencia());
        medico.setAniosExperiencia(medicoActualizado.getAniosExperiencia());
        medico.setHorarioAtencion(medicoActualizado.getHorarioAtencion());

        return true;
    }

    public boolean eliminarMedico(String codigo) {
        Medico medico = buscarMedicoPorCodigo(codigo);

        if (medico == null) {
            System.out.println("Error: Médico no encontrado");
            return false;
        }

        // Verificar si tiene citas activas
        ArrayList<Cita> citasMedico = listarCitasPorMedico(codigo);
        for (Cita cita : citasMedico) {
            if (cita.estaActiva()) {
                System.out.println("Error: El médico tiene citas activas. Cancele las citas primero.");
                return false;
            }
        }

        return listaMedicos.remove(medico);
    }

    public ArrayList<Medico> listarTodosMedicos() {
        return new ArrayList<>(listaMedicos);
    }

    public int obtenerCantidadMedicos() {
        return listaMedicos.size();
    }

    public ArrayList<String> listarEspecialidades() {
        ArrayList<String> especialidades = new ArrayList<>();

        for (Medico medico : listaMedicos) {
            String especialidad = medico.getEspecialidad();
            if (!especialidades.contains(especialidad)) {
                especialidades.add(especialidad);
            }
        }

        return especialidades;
    }

    // ==================== GESTIÓN DE CITAS ====================

    public String generarCodigoCita() {
        return "CITA-" + String.format("%05d", contadorCitas++);
    }

    public boolean agendarCita(Cita cita) {
        // Validar que el paciente existe
        Paciente paciente = buscarPacientePorCedula(cita.getCedulaPaciente());
        if (paciente == null) {
            System.out.println("Error: El paciente no existe en el sistema");
            return false;
        }

        // Validar que el médico existe
        Medico medico = buscarMedicoPorCodigo(cita.getCodigoMedico());
        if (medico == null) {
            System.out.println("Error: El médico no existe en el sistema");
            return false;
        }

        // Validar que el médico está disponible en ese horario
        if (!verificarDisponibilidadMedico(cita.getCodigoMedico(), cita.getFecha(), cita.getHora())) {
            System.out.println("Error: El médico ya tiene una cita en ese horario");
            return false;
        }

        // Generar código si no tiene
        if (cita.getCodigoCita() == null || cita.getCodigoCita().isEmpty()) {
            cita.setCodigoCita(generarCodigoCita());
        }

        // Establecer estado inicial
        cita.programar();

        return listaCitas.add(cita);
    }

    public Cita buscarCitaPorCodigo(String codigo) {
        for (Cita cita : listaCitas) {
            if (cita.getCodigoCita().equals(codigo)) {
                return cita;
            }
        }
        return null;
    }

    private boolean verificarDisponibilidadMedico(String codigoMedico, String fecha, String hora) {
        for (Cita cita : listaCitas) {
            if (cita.getCodigoMedico().equals(codigoMedico) &&
                    cita.getFecha().equals(fecha) &&
                    cita.getHora().equals(hora) &&
                    cita.estaActiva()) {
                return false; // Ya tiene una cita en ese horario
            }
        }
        return true; // Está disponible
    }

    private boolean tieneCitasActivas(String cedulaPaciente) {
        for (Cita cita : listaCitas) {
            if (cita.getCedulaPaciente().equals(cedulaPaciente) && cita.estaActiva()) {
                return true;
            }
        }
        return false;
    }

    public boolean modificarCita(String codigo, Cita citaActualizada) {
        Cita cita = buscarCitaPorCodigo(codigo);

        if (cita == null) {
            System.out.println("Error: Cita no encontrada");
            return false;
        }

        if (!cita.puedeSerModificada()) {
            System.out.println("Error: La cita no puede ser modificada en su estado actual");
            return false;
        }

        // Si se cambió la fecha/hora/médico, verificar disponibilidad
        if (!cita.getCodigoMedico().equals(citaActualizada.getCodigoMedico()) ||
                !cita.getFecha().equals(citaActualizada.getFecha()) ||
                !cita.getHora().equals(citaActualizada.getHora())) {

            if (!verificarDisponibilidadMedico(citaActualizada.getCodigoMedico(),
                    citaActualizada.getFecha(),
                    citaActualizada.getHora())) {
                System.out.println("Error: El médico no está disponible en ese horario");
                return false;
            }
        }

        // Actualizar datos
        cita.setFecha(citaActualizada.getFecha());
        cita.setHora(citaActualizada.getHora());
        cita.setMotivo(citaActualizada.getMotivo());
        cita.setObservaciones(citaActualizada.getObservaciones());
        cita.setCostoConsulta(citaActualizada.getCostoConsulta());

        return true;
    }

    public boolean cancelarCita(String codigo) {
        Cita cita = buscarCitaPorCodigo(codigo);

        if (cita == null) {
            System.out.println("Error: Cita no encontrada");
            return false;
        }

        if (!cita.puedeSerCancelada()) {
            System.out.println("Error: La cita no puede ser cancelada en su estado actual");
            return false;
        }

        cita.cancelar();
        return true;
    }

    public boolean completarCita(String codigo, String diagnostico, String observaciones) {
        Cita cita = buscarCitaPorCodigo(codigo);

        if (cita == null) {
            System.out.println("Error: Cita no encontrada");
            return false;
        }

        cita.completar(diagnostico, observaciones);
        return true;
    }

    public boolean iniciarConsulta(String codigo) {
        Cita cita = buscarCitaPorCodigo(codigo);

        if (cita == null) {
            System.out.println("Error: Cita no encontrada");
            return false;
        }

        cita.iniciarConsulta();
        return true;
    }

    public ArrayList<Cita> listarTodasCitas() {
        return new ArrayList<>(listaCitas);
    }

    public ArrayList<Cita> listarCitasPorPaciente(String cedulaPaciente) {
        ArrayList<Cita> citasPaciente = new ArrayList<>();

        for (Cita cita : listaCitas) {
            if (cita.getCedulaPaciente().equals(cedulaPaciente)) {
                citasPaciente.add(cita);
            }
        }

        return citasPaciente;
    }

    public ArrayList<Cita> listarCitasPorMedico(String codigoMedico) {
        ArrayList<Cita> citasMedico = new ArrayList<>();

        for (Cita cita : listaCitas) {
            if (cita.getCodigoMedico().equals(codigoMedico)) {
                citasMedico.add(cita);
            }
        }

        return citasMedico;
    }

    public ArrayList<Cita> listarCitasPorFecha(String fecha) {
        ArrayList<Cita> citasFecha = new ArrayList<>();

        for (Cita cita : listaCitas) {
            if (cita.getFecha().equals(fecha)) {
                citasFecha.add(cita);
            }
        }

        return citasFecha;
    }

    public ArrayList<Cita> listarCitasPorEstado(String estado) {
        ArrayList<Cita> citasEstado = new ArrayList<>();

        for (Cita cita : listaCitas) {
            if (cita.getEstado().equalsIgnoreCase(estado)) {
                citasEstado.add(cita);
            }
        }

        return citasEstado;
    }

    public ArrayList<Cita> listarCitasDeHoy() {
        ArrayList<Cita> citasHoy = new ArrayList<>();

        for (Cita cita : listaCitas) {
            if (cita.esCitaDeHoy()) {
                citasHoy.add(cita);
            }
        }

        return citasHoy;
    }

    public int obtenerCantidadCitas() {
        return listaCitas.size();
    }

    // ==================== REPORTES Y ESTADÍSTICAS ====================

    public Map<String, Integer> obtenerEstadisticasGenerales() {
        Map<String, Integer> estadisticas = new HashMap<>();

        estadisticas.put("TotalPacientes", listaPacientes.size());
        estadisticas.put("TotalMedicos", listaMedicos.size());
        estadisticas.put("TotalCitas", listaCitas.size());
        estadisticas.put("CitasProgramadas", listarCitasPorEstado("Programada").size());
        estadisticas.put("CitasCompletadas", listarCitasPorEstado("Completada").size());
        estadisticas.put("CitasCanceladas", listarCitasPorEstado("Cancelada").size());
        estadisticas.put("CitasDeHoy", listarCitasDeHoy().size());

        return estadisticas;
    }

    public Medico obtenerMedicoConMasCitas() {
        Map<String, Integer> contadorCitas = new HashMap<>();

        for (Cita cita : listaCitas) {
            String codigo = cita.getCodigoMedico();
            contadorCitas.put(codigo, contadorCitas.getOrDefault(codigo, 0) + 1);
        }

        String codigoMasCitas = null;
        int maxCitas = 0;

        for (Map.Entry<String, Integer> entry : contadorCitas.entrySet()) {
            if (entry.getValue() > maxCitas) {
                maxCitas = entry.getValue();
                codigoMasCitas = entry.getKey();
            }
        }

        return codigoMasCitas != null ? buscarMedicoPorCodigo(codigoMasCitas) : null;
    }

    public double calcularIngresosTotales() {
        double total = 0.0;

        for (Cita cita : listaCitas) {
            if (cita.getEstado().equals("Completada")) {
                total += cita.getCostoConsulta();
            }
        }

        return total;
    }
}