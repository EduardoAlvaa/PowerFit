package cl.duoc.gimnasio_powerfit.model;

import java.time.LocalDate;

public class Musculacion extends EquipoGimnasio {
    private double pesoMaximoSoportado;
    private String tipoResistencia; // discos o placas

    public Musculacion(String codigoEquipo, String marca, String modelo, LocalDate fechaAdquisicion,
                       double pesoEquipo, String estado, EncargadoMantenimiento encargado,
                       double pesoMaximoSoportado, String tipoResistencia) {
        super(codigoEquipo, marca, modelo, fechaAdquisicion, pesoEquipo, estado, encargado);
        this.pesoMaximoSoportado = pesoMaximoSoportado;
        this.tipoResistencia = tipoResistencia;
    }

    public double getPesoMaximoSoportado() { return pesoMaximoSoportado; }
    public void setPesoMaximoSoportado(double pesoMaximoSoportado) { this.pesoMaximoSoportado = pesoMaximoSoportado; }

    public String getTipoResistencia() { return tipoResistencia; }
    public void setTipoResistencia(String tipoResistencia) { this.tipoResistencia = tipoResistencia; }

    @Override
    public int calcularCostoMantenimiento() {
        int costo = 15000;
        if ("placas".equalsIgnoreCase(tipoResistencia)) {
            costo += 5000;
        }
        return costo;
    }

    @Override
    public String getTipoCategoria() {
        return "Musculación";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Resistencia: " + tipoResistencia + " | Carga máx: " + pesoMaximoSoportado + " kg";
    }
}