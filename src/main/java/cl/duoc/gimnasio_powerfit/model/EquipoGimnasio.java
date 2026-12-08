package cl.duoc.gimnasio_powerfit.model;

import java.time.LocalDate;

public abstract class EquipoGimnasio implements IMantenible {
    private String codigoEquipo;
    private String marca;
    private String modelo;
    private LocalDate fechaAdquisicion;
    private double pesoEquipo;
    private String estado;
    private EncargadoMantenimiento encargado;

    public EquipoGimnasio() {
    }

    public EquipoGimnasio(String codigoEquipo, String marca, String modelo, LocalDate fechaAdquisicion,
                          double pesoEquipo, String estado, EncargadoMantenimiento encargado) {
        this.codigoEquipo = codigoEquipo;
        this.marca = marca;
        this.modelo = modelo;
        this.fechaAdquisicion = fechaAdquisicion;
        this.pesoEquipo = pesoEquipo;
        this.estado = estado;
        this.encargado = encargado;
    }

    public abstract String getTipoCategoria();
    public abstract String getDetalleEspecifico();

    @Override
    public void cambiarEstado(String nuevoEstado) {
        if (nuevoEstado != null && !nuevoEstado.trim().isEmpty()) {
            this.estado = nuevoEstado;
        }
    }

    public String getCodigoEquipo() { return codigoEquipo; }
    public void setCodigoEquipo(String codigoEquipo) { this.codigoEquipo = codigoEquipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public LocalDate getFechaAdquisicion() { return fechaAdquisicion; }
    public void setFechaAdquisicion(LocalDate fechaAdquisicion) { this.fechaAdquisicion = fechaAdquisicion; }

    public double getPesoEquipo() { return pesoEquipo; }
    public void setPesoEquipo(double pesoEquipo) { this.pesoEquipo = pesoEquipo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public EncargadoMantenimiento getEncargado() { return encargado; }
    public void setEncargado(EncargadoMantenimiento encargado) { this.encargado = encargado; }
}