package cl.duoc.gimnasio_powerfit.model;

import java.time.LocalDate;

public class PesaLibre extends EquipoGimnasio {
    private double pesoPesa;
    private String tipoPesa; // mancuerna, barra o kettlebell

    public PesaLibre(String codigoEquipo, String marca, String modelo, LocalDate fechaAdquisicion,
                     double pesoEquipo, String estado, EncargadoMantenimiento encargado,
                     double pesoPesa, String tipoPesa) {
        super(codigoEquipo, marca, modelo, fechaAdquisicion, pesoEquipo, estado, encargado);
        this.pesoPesa = pesoPesa;
        this.tipoPesa = tipoPesa;
    }

    public double getPesoPesa() { return pesoPesa; }
    public void setPesoPesa(double pesoPesa) { this.pesoPesa = pesoPesa; }

    public String getTipoPesa() { return tipoPesa; }
    public void setTipoPesa(String tipoPesa) { this.tipoPesa = tipoPesa; }

    @Override
    public int calcularCostoMantenimiento() {
        int costo = 5000;
        if (pesoPesa > 30) {
            costo += 3000;
        }
        return costo;
    }

    @Override
    public String getTipoCategoria() {
        return "Pesas libres";
    }

    @Override
    public String getDetalleEspecifico() {
        return tipoPesa + " | Peso: " + pesoPesa + " kg";
    }
}