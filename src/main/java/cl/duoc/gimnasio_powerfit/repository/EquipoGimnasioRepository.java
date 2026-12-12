package cl.duoc.gimnasio_powerfit.repository;

import cl.duoc.gimnasio_powerfit.dao.EquipoGimnasioDAO;
import cl.duoc.gimnasio_powerfit.model.Cardiovascular;
import cl.duoc.gimnasio_powerfit.model.EncargadoMantenimiento;
import cl.duoc.gimnasio_powerfit.model.EquipoGimnasio;
import cl.duoc.gimnasio_powerfit.model.Musculacion;
import cl.duoc.gimnasio_powerfit.model.PesaLibre;

import java.sql.SQLException;
import java.util.List;

public class EquipoGimnasioRepository {
    private final EquipoGimnasioDAO dao = new EquipoGimnasioDAO();

    public List<EquipoGimnasio> obtenerTodos() throws SQLException {
        return dao.listarTodos();
    }

    public List<EncargadoMantenimiento> obtenerEncargados() throws SQLException {
        return dao.listarEncargados();
    }

    public void registrarEncargado(EncargadoMantenimiento enc) throws Exception {
        if (enc.getRut() == null || enc.getRut().trim().isEmpty()) {
            throw new Exception("El RUT del encargado es obligatorio.");
        }
        if (enc.getNombreCompleto() == null || enc.getNombreCompleto().trim().isEmpty()) {
            throw new Exception("El nombre completo del encargado es obligatorio.");
        }
        if (enc.getTelefono() == null || enc.getTelefono().trim().isEmpty()) {
            throw new Exception("El teléfono del encargado es obligatorio.");
        }
        if (enc.getCorreoElectronico() == null || !enc.getCorreoElectronico().contains("@")) {
            throw new Exception("El correo electrónico del encargado no es válido.");
        }
        dao.insertarEncargado(enc);
    }

    public void registrarEquipo(EquipoGimnasio eq) throws Exception {
        validarDatosEquipo(eq);

        // Validar código único (C5)
        if (dao.existeCodigo(eq.getCodigoEquipo())) {
            throw new Exception("Ya existe un equipo registrado con el código " + eq.getCodigoEquipo() + ".");
        }

        // REGLA DE NEGOCIO R3: Capacidad máxima por tipo en todo el gimnasio
        String categoria = eq.getTipoCategoria();
        int cantidadActual = dao.contarPorCategoria(categoria);

        if ("Cardiovascular".equalsIgnoreCase(categoria) && cantidadActual >= 15) {
            throw new Exception("Regla de Negocio R3: El gimnasio alcanzó el máximo de 15 equipos cardiovasculares.");
        }
        if ("Musculación".equalsIgnoreCase(categoria) && cantidadActual >= 20) {
            throw new Exception("Regla de Negocio R3: El gimnasio alcanzó el máximo de 20 equipos de musculación.");
        }
        if ("Pesas libres".equalsIgnoreCase(categoria) && cantidadActual >= 30) {
            throw new Exception("Regla de Negocio R3: El gimnasio alcanzó el máximo de 30 equipos de pesas libres.");
        }

        dao.insertar(eq);
    }

    public void actualizarEquipo(EquipoGimnasio eq) throws Exception {
        validarDatosEquipo(eq);
        dao.actualizarEquipo(eq);
    }

    public void cambiarEstadoEquipo(EquipoGimnasio eq, String nuevoEstado) throws Exception {
        if (eq == null) {
            throw new Exception("Seleccione un equipo de la tabla.");
        }
        eq.cambiarEstado(nuevoEstado);
        dao.actualizarEstado(eq.getCodigoEquipo(), nuevoEstado);
    }

    public void eliminarEquipo(String codigoEquipo) throws SQLException {
        dao.eliminar(codigoEquipo);
    }
    private void validarDatosEquipo(EquipoGimnasio eq) throws Exception {
        // C5: GYM seguido de 5 dígitos
        if (eq.getCodigoEquipo() == null || !eq.getCodigoEquipo().matches("^GYM\\d{5}$")) {
            throw new Exception("El código debe tener el formato GYM seguido de 5 dígitos (ej. GYM12345).");
        }
        if (eq.getMarca() == null || eq.getMarca().trim().isEmpty()) {
            throw new Exception("La marca es obligatoria.");
        }
        if (eq.getModelo() == null || eq.getModelo().trim().isEmpty()) {
            throw new Exception("El modelo es obligatorio.");
        }
        // C1: Fecha entre 2000 y 2026
        if (eq.getFechaAdquisicion() == null) {
            throw new Exception("La fecha de adquisición es obligatoria.");
        }
        int anio = eq.getFechaAdquisicion().getYear();
        if (anio < 2000 || anio > 2026) {
            throw new Exception("El año de adquisición debe estar entre 2000 y 2026.");
        }
        // C1: Peso equipo entre 1 y 1000 kg
        if (eq.getPesoEquipo() < 1 || eq.getPesoEquipo() > 1000) {
            throw new Exception("El peso del equipo debe estar entre 1 y 1000 kg.");
        }
        if (eq.getEncargado() == null) {
            throw new Exception("Debe seleccionar un encargado de mantenimiento.");
        }

        // Validaciones por subtipo (C1)
        if (eq instanceof Cardiovascular) {
            Cardiovascular c = (Cardiovascular) eq;
            if (c.getVelocidadMaxima() < 1 || c.getVelocidadMaxima() > 25) {
                throw new Exception("La velocidad máxima debe estar entre 1 y 25 km/h.");
            }
            if (c.getTipoCardio() == null || c.getTipoCardio().trim().isEmpty()) {
                throw new Exception("Debe seleccionar el tipo de equipo cardiovascular.");
            }
        } else if (eq instanceof Musculacion) {
            Musculacion m = (Musculacion) eq;
            if (m.getPesoMaximoSoportado() < 10 || m.getPesoMaximoSoportado() > 500) {
                throw new Exception("El peso máximo soportado debe estar entre 10 y 500 kg.");
            }
            if (m.getTipoResistencia() == null || m.getTipoResistencia().trim().isEmpty()) {
                throw new Exception("Debe seleccionar el tipo de resistencia (discos o placas).");
            }
        } else if (eq instanceof PesaLibre) {
            PesaLibre p = (PesaLibre) eq;
            if (p.getPesoPesa() < 1 || p.getPesoPesa() > 100) {
                throw new Exception("El peso de la pesa libre debe estar entre 1 y 100 kg.");
            }
            if (p.getTipoPesa() == null || p.getTipoPesa().trim().isEmpty()) {
                throw new Exception("Debe seleccionar el tipo de pesa (mancuerna, barra o kettlebell).");
            }
        }
    }

}