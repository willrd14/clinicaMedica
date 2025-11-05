package DAL;

public class Paciente extends Persona{
    private String fechaNacimiento;
    private String grupoSanguineo;
    private String alergias;
    private String seguroMedico;

    public Paciente(String cedula, String nombre, String apellido, String telefono,
                    String direccion, String fechaNacimiento, String grupoSanguineo,
                    String alergias, String seguroMedico) {
        super(cedula, nombre, apellido, telefono, direccion);
        this.fechaNacimiento = fechaNacimiento;
        this.grupoSanguineo = grupoSanguineo;
        this.alergias = alergias;
        this.seguroMedico = seguroMedico;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getGrupoSanguineo() {
        return grupoSanguineo;
    }

    public void setGrupoSanguineo(String grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
    }

    public String getAlergias() {
        return alergias;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public String getSeguroMedico() {
        return seguroMedico;
    }

    public void setSeguroMedico(String seguroMedico) {
        this.seguroMedico = seguroMedico;
    }

    public int calcularEdad() {
        // Formato esperado: DD/MM/AAAA
        if (fechaNacimiento == null || fechaNacimiento.isEmpty()) {
            return 0;
        }

        try {
            String[] partes = fechaNacimiento.split("/");
            int anioNacimiento = Integer.parseInt(partes[2]);
            int anioActual = 2025; // Año actual
            return anioActual - anioNacimiento;
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" | F.Nacimiento: ").append(fechaNacimiento);

        if (grupoSanguineo != null && !grupoSanguineo.isEmpty()) {
            sb.append(" | Grupo Sanguíneo: ").append(grupoSanguineo);
        }

        if (alergias != null && !alergias.isEmpty()) {
            sb.append(" | Alergias: ").append(alergias);
        }

        if (seguroMedico != null && !seguroMedico.isEmpty()) {
            sb.append(" | Seguro: ").append(seguroMedico);
        }

        return sb.toString();
    }

    public String obtenerInformacionCompleta() {
        return "=== INFORMACIÓN DEL PACIENTE ===\n" +
                "Cédula: " + cedula + "\n" +
                "Nombre Completo: " + nombre + " " + apellido + "\n" +
                "Teléfono: " + telefono + "\n" +
                "Dirección: " + direccion + "\n" +
                "Fecha de Nacimiento: " + fechaNacimiento + "\n" +
                "Edad: " + calcularEdad() + " años\n" +
                "Grupo Sanguíneo: " + (grupoSanguineo != null ? grupoSanguineo : "No especificado") + "\n" +
                "Alergias: " + (alergias != null ? alergias : "Ninguna") + "\n" +
                "Seguro Médico: " + (seguroMedico != null ? seguroMedico : "No tiene") + "\n" +
                "================================";
    }
}
