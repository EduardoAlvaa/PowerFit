package cl.duoc.gimnasio_powerfit.model;

public interface IMantenible {
    void cambiarEstado(String nuevoEstado);
    int calcularCostoMantenimiento();
}