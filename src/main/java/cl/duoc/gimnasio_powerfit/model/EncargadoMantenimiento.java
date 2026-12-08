package cl.duoc.gimnasio_powerfit.model;

public class EncargadoMantenimiento {
    private String rut;
    private String nombreCompleto;
    private String telefono;
    private String correoElectronico;

    public EncargadoMantenimiento() {
    }

    public EncargadoMantenimiento(String rut, String nombreCompleto, String telefono, String correoElectronico) {
        this.rut = rut;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.correoElectronico = correoElectronico;
    }

    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correoElectronico) { this.correoElectronico = correoElectronico; }

    @Override
    public String toString() {
        return nombreCompleto + " (" + rut + ")";
    }
}
