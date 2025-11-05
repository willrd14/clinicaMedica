package DAL;

public class Medico extends Persona {
    private String codigoMedico;
    private String especialidad;
    private String correo;
    private String numeroLicencia;
    private int aniosExperiencia;
    private String horarioAtencion;

    // Constructor completo
    public Medico(String cedula, String nombre, String apellido, String telefono,
                  String direccion, String codigoMedico, String especialidad, String correo,
                  String numeroLicencia, int aniosExperiencia, String horarioAtencion) {
        super(cedula, nombre, apellido, telefono, direccion);
        this.codigoMedico = codigoMedico;
        this.especialidad = especialidad;
        this.correo = correo;
        this.numeroLicencia = numeroLicencia;
        this.aniosExperiencia = aniosExperiencia;
        this.horarioAtencion = horarioAtencion;
    }

    // Getters y Setters específicos de Medico
    public String getCodigoMedico() {
        return codigoMedico;
    }

    public void setCodigoMedico(String codigoMedico) {
        this.codigoMedico = codigoMedico;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNumeroLicencia() {
        return numeroLicencia;
    }

    public void setNumeroLicencia(String numeroLicencia) {
        this.numeroLicencia = numeroLicencia;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getHorarioAtencion() {
        return horarioAtencion;
    }

    public void setHorarioAtencion(String horarioAtencion) {
        this.horarioAtencion = horarioAtencion;
    }

    // Método para verificar si está disponible en un horario
    public boolean estaDisponible(String hora) {
        if (horarioAtencion == null || horarioAtencion.isEmpty()) {
            return true; // Si no tiene horario definido, asumimos disponible
        }
        // Aquí se puede implementar lógica más compleja
        return horarioAtencion.contains(hora);
    }

    // Método para obtener nivel de experiencia
    public String getNivelExperiencia() {
        if (aniosExperiencia < 3) {
            return "Junior";
        } else if (aniosExperiencia < 8) {
            return "Intermedio";
        } else if (aniosExperiencia < 15) {
            return "Senior";
        } else {
            return "Experto";
        }
    }

    // Método toString sobrescrito
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Código: ").append(codigoMedico);
        sb.append(" | Dr(a). ").append(nombre).append(" ").append(apellido);
        sb.append(" | Cédula: ").append(cedula);
        sb.append(" | Especialidad: ").append(especialidad);
        sb.append(" | Tel: ").append(telefono);

        if (correo != null && !correo.isEmpty()) {
            sb.append(" | Email: ").append(correo);
        }

        if (aniosExperiencia > 0) {
            sb.append(" | Experiencia: ").append(aniosExperiencia).append(" años");
        }

        return sb.toString();
    }

    // Método para obtener información completa del médico
    public String obtenerInformacionCompleta() {
        return "=== INFORMACIÓN DEL MÉDICO ===\n" +
                "Código Médico: " + codigoMedico + "\n" +
                "Nombre Completo: Dr(a). " + nombre + " " + apellido + "\n" +
                "Cédula: " + cedula + "\n" +
                "Especialidad: " + especialidad + "\n" +
                "Teléfono: " + telefono + "\n" +
                "Correo: " + (correo != null ? correo : "No especificado") + "\n" +
                "Dirección: " + direccion + "\n" +
                "Licencia Médica: " + (numeroLicencia != null ? numeroLicencia : "No especificada") + "\n" +
                "Años de Experiencia: " + aniosExperiencia + " años (" + getNivelExperiencia() + ")\n" +
                "Horario de Atención: " + (horarioAtencion != null ? horarioAtencion : "No definido") + "\n" +
                "==============================";
    }

    // Método para obtener presentación formal
    public String getPresentacionFormal() {
        return "Dr(a). " + nombre + " " + apellido + " - " + especialidad;
    }
}