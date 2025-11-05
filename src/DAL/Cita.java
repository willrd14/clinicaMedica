package DAL;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cita {
    private String codigoCita;
    private String cedulaPaciente;
    private String codigoMedico;
    private String fecha;
    private String hora;
    private String motivo;
    private String estado; // Programada, Completada, Cancelada, En Proceso
    private String diagnostico;
    private String observaciones;
    private double costoConsulta;

    // Constructor completo
    public Cita(String codigoCita, String cedulaPaciente, String codigoMedico,
                String fecha, String hora, String motivo, String estado,
                String diagnostico, String observaciones, double costoConsulta) {
        this.codigoCita = codigoCita;
        this.cedulaPaciente = cedulaPaciente;
        this.codigoMedico = codigoMedico;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.estado = estado;
        this.diagnostico = diagnostico;
        this.observaciones = observaciones;
        this.costoConsulta = costoConsulta;
    }

    // Getters y Setters
    public String getCodigoCita() {
        return codigoCita;
    }

    public void setCodigoCita(String codigoCita) {
        this.codigoCita = codigoCita;
    }

    public String getCedulaPaciente() {
        return cedulaPaciente;
    }

    public void setCedulaPaciente(String cedulaPaciente) {
        this.cedulaPaciente = cedulaPaciente;
    }

    public String getCodigoMedico() {
        return codigoMedico;
    }

    public void setCodigoMedico(String codigoMedico) {
        this.codigoMedico = codigoMedico;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public double getCostoConsulta() {
        return costoConsulta;
    }

    public void setCostoConsulta(double costoConsulta) {
        this.costoConsulta = costoConsulta;
    }

    // Métodos de negocio

    // Método para programar la cita
    public void programar() {
        this.estado = "Programada";
    }

    // Método para iniciar la consulta
    public void iniciarConsulta() {
        if (this.estado.equals("Programada")) {
            this.estado = "En Proceso";
        }
    }

    // Método para completar la cita
    public void completar(String diagnostico, String observaciones) {
        this.estado = "Completada";
        this.diagnostico = diagnostico;
        this.observaciones = observaciones;
    }

    // Método para cancelar la cita
    public void cancelar() {
        this.estado = "Cancelada";
    }

    // Método para verificar si la cita está activa
    public boolean estaActiva() {
        return this.estado.equals("Programada") || this.estado.equals("En Proceso");
    }

    // Método para verificar si puede ser modificada
    public boolean puedeSerModificada() {
        return this.estado.equals("Programada");
    }

    // Método para verificar si puede ser cancelada
    public boolean puedeSerCancelada() {
        return this.estado.equals("Programada") || this.estado.equals("En Proceso");
    }

    // Método para obtener fecha y hora completa
    public String getFechaHoraCompleta() {
        return fecha + " a las " + hora;
    }

    // Método para verificar si es cita de hoy
    public boolean esCitaDeHoy() {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaCita = LocalDate.parse(fecha, formatter);
            LocalDate hoy = LocalDate.now();
            return fechaCita.equals(hoy);
        } catch (Exception e) {
            return false;
        }
    }

    // Método para verificar si la cita ya pasó
    public boolean yaPaso() {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaCita = LocalDate.parse(fecha, formatter);
            LocalDate hoy = LocalDate.now();
            return fechaCita.isBefore(hoy);
        } catch (Exception e) {
            return false;
        }
    }

    // Método para obtener el color del estado (útil para UI)
    public String getColorEstado() {
        switch (estado) {
            case "Programada":
                return "AZUL";
            case "En Proceso":
                return "AMARILLO";
            case "Completada":
                return "VERDE";
            case "Cancelada":
                return "ROJO";
            default:
                return "GRIS";
        }
    }

    // Método toString
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Código: ").append(codigoCita);
        sb.append(" | Paciente: ").append(cedulaPaciente);
        sb.append(" | Médico: ").append(codigoMedico);
        sb.append(" | Fecha: ").append(fecha);
        sb.append(" | Hora: ").append(hora);
        sb.append(" | Motivo: ").append(motivo);
        sb.append(" | Estado: ").append(estado);

        if (costoConsulta > 0) {
            sb.append(" | Costo: $").append(String.format("%.2f", costoConsulta));
        }

        return sb.toString();
    }

    // Método para obtener información completa de la cita
    public String obtenerInformacionCompleta() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== INFORMACIÓN DE LA CITA ===\n");
        sb.append("Código: ").append(codigoCita).append("\n");
        sb.append("Estado: ").append(estado).append("\n");
        sb.append("─────────────────────────────\n");
        sb.append("Paciente (Cédula): ").append(cedulaPaciente).append("\n");
        sb.append("Médico (Código): ").append(codigoMedico).append("\n");
        sb.append("─────────────────────────────\n");
        sb.append("Fecha: ").append(fecha).append("\n");
        sb.append("Hora: ").append(hora).append("\n");
        sb.append("Motivo: ").append(motivo).append("\n");

        if (diagnostico != null && !diagnostico.isEmpty()) {
            sb.append("─────────────────────────────\n");
            sb.append("Diagnóstico: ").append(diagnostico).append("\n");
        }

        if (observaciones != null && !observaciones.isEmpty()) {
            sb.append("Observaciones: ").append(observaciones).append("\n");
        }

        if (costoConsulta > 0) {
            sb.append("─────────────────────────────\n");
            sb.append("Costo de Consulta: $").append(String.format("%.2f", costoConsulta)).append("\n");
        }

        sb.append("==============================");
        return sb.toString();
    }

    // Método para obtener resumen breve
    public String getResumen() {
        return "Cita " + codigoCita + " - " + fecha + " " + hora + " - " + estado;
    }
}