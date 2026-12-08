package cl.duoc.gimnasio_powerfit.model;

import java.time.LocalDate;

public class Cardiovascular extends EquipoGimnasio {
    private double velocidadMaxima;
    private String tipoCardio; // caminadora, bicicleta estática o elíptica

    public Cardiovascular(String codigoEquipo, String marca, String modelo, LocalDate fechaAdquisicion,
                          double pesoEquipo, String estado, EncargadoMantenimiento encargado,
                          double velocidadMaxima, String tipoCardio) {
        super(codigoEquipo, marca, modelo, fechaAdquisicion, pesoEquipo, estado, encargado);
        this.velocidadMaxima = velocidadMaxima;
        this.tipoCardio = tipoCardio;
    }

    public double getVelocidadMaxima() { return velocidadMaxima; }
    public void setVelocidadMaxima(double velocidadMaxima) { this.velocidadMaxima = velocidadMaxima; }

    public String getTipoCardio() { return tipoCardio; }
    public void setTipoCardio(String tipoCardio) { this.tipoCardio = tipoCardio; }

    @Override
    public int calcularCostoMantenimiento() {
        int costo = 20000;
        if ("caminadora".equalsIgnoreCase(tipoCardio)) {
            costo += 10000;
        }
        return costo;
    }

    @Override
    public String getTipoCategoria() {
        return "Cardiovascular";
    }

    @Override
    public String getDetalleEspecifico() {
        return tipoCardio + " | Vel. máx: " + velocidadMaxima + " km/h";
    }
}