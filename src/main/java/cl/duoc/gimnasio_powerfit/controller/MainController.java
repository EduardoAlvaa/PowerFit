package cl.duoc.gimnasio_powerfit.controller;

import cl.duoc.gimnasio_powerfit.model.*;
import cl.duoc.gimnasio_powerfit.repository.EquipoGimnasioRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class MainController {
    @FXML private VBox boxCardio;
    @FXML private VBox boxMusculacion;
    @FXML private VBox boxPesasLibres;
    @FXML private Label lblTotalEquipos;
    @FXML private Label lblCostoTotalMantenimiento;
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cbCategoria;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtPesoEquipo;
    @FXML private ComboBox<String> cbEstado;
    @FXML private ComboBox<EncargadoMantenimiento> cbEncargado;
    @FXML private ComboBox<String> cbTipoCardio;
    @FXML private TextField txtVelocidadMax;
    @FXML private ComboBox<String> cbTipoResistencia;
    @FXML private TextField txtPesoMaxSoportado;
    @FXML private ComboBox<String> cbTipoPesa;
    @FXML private TextField txtPesoPesa;
    @FXML private TextField txtRutEnc;
    @FXML private TextField txtNombreEnc;
    @FXML private TextField txtTelefonoEnc;
    @FXML private TextField txtCorreoEnc;
    @FXML private ComboBox<String> cbNuevoEstado;
    @FXML private TableView<EquipoGimnasio> tablaEquipos;
    @FXML private TableColumn<EquipoGimnasio, String> colCodigo;
    @FXML private TableColumn<EquipoGimnasio, String> colCategoria;
    @FXML private TableColumn<EquipoGimnasio, String> colMarca;
    @FXML private TableColumn<EquipoGimnasio, String> colModelo;
    @FXML private TableColumn<EquipoGimnasio, String> colDetalle;
    @FXML private TableColumn<EquipoGimnasio, String> colEstado;
    @FXML private TableColumn<EquipoGimnasio, String> colEncargado;
    @FXML private TableColumn<EquipoGimnasio, Double> colCosto;
    @FXML private Label lblMensaje;

    @FXML
    public void initialize(){
        cargarTabla();
        cbCategoria.getItems().addAll("CARDIOVASCULAR", "MUSCULACION", "PESA LIBRE");
        cbTipoCardio.getItems().addAll("caminadora", "bicicleta estatica", "bicicleta eliptica");
        cbTipoResistencia.getItems().addAll("discos", "placas");
        cbTipoPesa.getItems().addAll("mancuerda", "barra", "kettlebell");
        String[] estados = {"Registrado", "Disponible", "En revisión", "En mantenimiento", "Fuera de servicio", "Reparado"};
        cbEstado.getItems().addAll(estados);
        cbNuevoEstado.getItems().addAll(estados);
        boxCardio.setDisable(true);
        boxMusculacion.setDisable(true);
        boxPesasLibres.setDisable(true);
        try {
            cbEncargado.getItems().addAll(new EquipoGimnasioRepository().obtenerEncargados());
        } catch (SQLException ex) {
            mostrarMensaje(ex.getMessage());
        }
        cbCategoria.setOnAction( event -> {
            String tipo = cbCategoria.getValue();
            boxCardio.setDisable(true);
            boxMusculacion.setDisable(true);
            boxPesasLibres.setDisable(true);
            txtVelocidadMax.clear();
            txtPesoMaxSoportado.clear();
            txtPesoPesa.clear();
            if ("CARDIOVASCULAR".equals(tipo)){
                boxCardio.setDisable(false);
            } else if ("MUSUCLACION".equals(tipo)){
                boxMusculacion.setDisable(false);
            } else if ("PESA LIBRE".equals(tipo)){
                boxPesasLibres.setDisable(false);
            }
        });
    }

    public void cargarTabla(){
        try {
            colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigoEquipo"));
            colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
            colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
            colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
            colDetalle.setCellValueFactory(new PropertyValueFactory<>("detalle"));
            colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            colEncargado.setCellValueFactory(new PropertyValueFactory<>("encargadoMantenimiento"));
            colCosto.setCellValueFactory(new PropertyValueFactory<>("costo"));

            ObservableList<EquipoGimnasio> data = FXCollections.observableArrayList(new EquipoGimnasioRepository().obtenerTodos());
            tablaEquipos.setItems(data);
        } catch (Exception ex) {
            mostrarMensaje( ex.getMessage() );
        }
    }

    public void limpiarFormulario(){
        txtCodigo.clear();
        txtMarca.clear();
        txtModelo.clear();
        dpFecha.setValue(null);
        txtPesoEquipo.clear();

        cbCategoria.getSelectionModel().clearSelection();

        cbTipoCardio.getSelectionModel().clearSelection();
        txtVelocidadMax.clear();

        txtPesoMaxSoportado.clear();
        cbTipoResistencia.getSelectionModel().clearSelection();

        txtPesoPesa.clear();
        cbTipoPesa.getSelectionModel().clearSelection();

        txtRutEnc.clear();
        txtNombreEnc.clear();
        txtTelefonoEnc.clear();
        txtCorreoEnc.clear();

        tablaEquipos.getSelectionModel().clearSelection();

    }

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    //CRUD:

    @FXML protected void handleRegistrarEquipo() {
        try {
            if (txtCodigo.getText().isBlank() || txtMarca.getText().isBlank() || txtModelo.getText().isBlank() || dpFecha.getValue() == null || txtPesoEquipo.getText().isBlank() || cbEstado.getValue() == null || cbEncargado.getValue() == null || cbCategoria.getValue() == null) {
                lblMensaje.setText("Complete todos los campos obligatorios");
                return;
            }

            String codigo = txtCodigo.getText().trim();
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            LocalDate fecha = dpFecha.getValue();
            Double pesoEquipo = Double.parseDouble(txtPesoEquipo.getText());
            String estado = cbEstado.getValue();
            EncargadoMantenimiento encargado = cbEncargado.getValue();

            String categoria = cbCategoria.getValue().toString();
            if (pesoEquipo > 1000 || !Double.isFinite(pesoEquipo)) {
                lblMensaje.setText("El Peso del equipo debe estar entre 1 a 1000");
                return;
            }

            EquipoGimnasio equipoGimnasio;
            if (categoria.equals("CARDIOVASCULAR")) {
                if (txtVelocidadMax.getText().isBlank()) {
                    lblMensaje.setText("Ingrese la velocidad maxima correspondiente");
                    return;
                }
                double velocidadMaxima = Double.parseDouble(txtVelocidadMax.getText());
                String tipoCardio = String.valueOf(cbTipoCardio.isPressed());
                if (velocidadMaxima < 1 || velocidadMaxima >=25) {
                    lblMensaje.setText("La velocidad maxima debe estar entre 1 y 25 km/h");
                    return;
                }
                equipoGimnasio = new Cardiovascular(codigo, marca, modelo, fecha, pesoEquipo, estado, encargado, velocidadMaxima, tipoCardio);
            } else if (categoria.equals("MUSCULACION")) {
                if(txtPesoMaxSoportado.getText().isBlank()){
                    lblMensaje.setText("Ingrese el peso maximo soportado correspondiente");
                    return;
                }
                double pesoMaxSoportado = Double.parseDouble(txtPesoMaxSoportado.getText());
                String tipoResistencia = String.valueOf(cbTipoResistencia.isPressed());
                if (pesoMaxSoportado < 10 || pesoMaxSoportado > 500) {
                    lblMensaje.setText("El peso maximo soportado debe estar entre 10 y 500 kg");
                    return;
                }
                equipoGimnasio = new Musculacion(codigo, marca, modelo, fecha, pesoEquipo, estado, encargado, pesoMaxSoportado,tipoResistencia);
            } else if (categoria.equals("PESA LIBRE")) {
                if(txtPesoPesa.getText().isBlank()){
                    lblMensaje.setText("Ingrese peso de la pesa correspondiente");
                    return;
                }
                double pesoPesa = Double.parseDouble(txtPesoPesa.getText());
                String tipoPesa = String.valueOf(cbTipoPesa.getValue());
                if (pesoPesa < 1 || pesoPesa > 100) {
                    lblMensaje.setText("El peso de la pesa debe estar entre 1 y 100kg");
                    return;
                }
                equipoGimnasio = new PesaLibre(codigo, marca, modelo, fecha, pesoEquipo, estado, encargado, pesoPesa, tipoPesa);
            } else {
                lblMensaje.setText("Categoria no válida");
                return;
            }
            new EquipoGimnasioRepository().registrarEquipo(equipoGimnasio);
            mostrarMensaje("EQUIPO GIMNASIO REGISTRADO");
            cargarTabla();
            limpiarFormulario();
        } catch (NumberFormatException e) {
            lblMensaje.setText("Ingrese valores numéricos válidos");
        } catch (Exception ex) {
            lblMensaje.setText(ex.getMessage());
        }
    }

    @FXML protected void handleRegistrarEncargado() {
        try {
            if (txtRutEnc.getText().isBlank() || txtNombreEnc.getText().isBlank() || txtTelefonoEnc.getText().isBlank() || txtCorreoEnc.getText().isBlank()) {
                lblMensaje.setText("Complete todos los campos del encargado");
                return;
            }

            EncargadoMantenimiento enc = new EncargadoMantenimiento(
                    txtRutEnc.getText().trim(),
                    txtNombreEnc.getText().trim(),
                    txtTelefonoEnc.getText().trim(),
                    txtCorreoEnc.getText().trim()
            );

            new EquipoGimnasioRepository().registrarEncargado(enc);
            mostrarMensaje("ENCARGADO ENCONTRADO");

            cbEncargado.getItems().setAll(new EquipoGimnasioRepository().obtenerEncargados());

            txtRutEnc.clear();
            txtNombreEnc.clear();
            txtTelefonoEnc.clear();
            txtCorreoEnc.clear();

        } catch (Exception ex) {
            mostrarMensaje( ex.getMessage() );
        }
    }

    @FXML protected void handleActualizarEquipo() {
        try {
            if (txtCodigo.getText().isBlank() || txtMarca.getText().isBlank() || txtModelo.getText().isBlank() || dpFecha.getValue() == null || txtPesoEquipo.getText().isBlank() || cbEstado.getValue() == null || cbEncargado.getValue() == null || cbCategoria.getValue() == null) {
                lblMensaje.setText("Complete todos los campos obligatorios");
                return;
            }

            String codigo = txtCodigo.getText().trim();
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            LocalDate fecha = dpFecha.getValue();
            Double pesoEquipo = Double.parseDouble(txtPesoEquipo.getText());
            String estado = cbEstado.getValue();
            EncargadoMantenimiento encargado = cbEncargado.getValue();

            String categoria = cbCategoria.getValue().toString();
            if (pesoEquipo > 1000 || !Double.isFinite(pesoEquipo)) {
                lblMensaje.setText("El Peso del equipo debe estar entre 1 a 1000");
                return;
            }

            EquipoGimnasio equipoGimnasio;
            if (categoria.equals("CARDIOVASCULAR")) {
                if (txtVelocidadMax.getText().isBlank()) {
                    lblMensaje.setText("Ingrese la velocidad maxima correspondiente");
                    return;
                }
                double velocidadMaxima = Double.parseDouble(txtVelocidadMax.getText());
                String tipoCardio = String.valueOf(cbTipoCardio.isPressed());
                if (velocidadMaxima < 1 || velocidadMaxima >=25) {
                    lblMensaje.setText("La velocidad maxima debe estar entre 1 y 25 km/h");
                    return;
                }
                equipoGimnasio = new Cardiovascular(codigo, marca, modelo, fecha, pesoEquipo, estado, encargado, velocidadMaxima, tipoCardio);
            } else if (categoria.equals("MUSCULACION")) {
                if(txtPesoMaxSoportado.getText().isBlank()){
                    lblMensaje.setText("Ingrese el peso maximo soportado correspondiente");
                    return;
                }
                double pesoMaxSoportado = Double.parseDouble(txtPesoMaxSoportado.getText());
                String tipoResistencia = String.valueOf(cbTipoResistencia.isPressed());
                if (pesoMaxSoportado < 10 || pesoMaxSoportado > 500) {
                    lblMensaje.setText("El peso maximo soportado debe estar entre 10 y 500 kg");
                    return;
                }
                equipoGimnasio = new Musculacion(codigo, marca, modelo, fecha, pesoEquipo, estado, encargado, pesoMaxSoportado,tipoResistencia);
            } else if (categoria.equals("PESA LIBRE")) {
                if(txtPesoPesa.getText().isBlank()){
                    lblMensaje.setText("Ingrese peso de la pesa correspondiente");
                    return;
                }
                double pesoPesa = Double.parseDouble(txtPesoPesa.getText());
                String tipoPesa = String.valueOf(cbTipoPesa.getValue());
                if (pesoPesa < 1 || pesoPesa > 100) {
                    lblMensaje.setText("El peso de la pesa debe estar entre 1 y 100kg");
                    return;
                }
                equipoGimnasio = new PesaLibre(codigo, marca, modelo, fecha, pesoEquipo, estado, encargado, pesoPesa, tipoPesa);
            } else {
                lblMensaje.setText("Categoria no válida");
                return;
            }
            new EquipoGimnasioRepository().actualizarEquipo(equipoGimnasio);
            mostrarMensaje("EQUIPO GIMNASIO ACTUALIZADO");
            cargarTabla();
        } catch (NumberFormatException e) {
            lblMensaje.setText("Ingrese valores numéricos válidos");
        } catch (Exception ex) {
            mostrarMensaje( ex.getMessage() );
        }
    }

    public void handleCambiarEstado(ActionEvent actionEvent) {
        try{
            EquipoGimnasio equipoSeleccionado = tablaEquipos.getSelectionModel().getSelectedItem();
            if (equipoSeleccionado == null || cbEstado.getValue() == null || cbEncargado.getValue() == null) {
                lblMensaje.setText("Complete todos los campos obligatorios");
                return;
            }

            String estado = cbEstado.getValue();
            EncargadoMantenimiento encargado = cbEncargado.getValue();

            equipoSeleccionado.setEstado(estado);
            equipoSeleccionado.setEncargado(encargado);

            new EquipoGimnasioRepository().actualizarEquipo(equipoSeleccionado);
            cargarTabla();
        } catch (Exception ex) {
            mostrarMensaje( ex.getMessage() );
        }
    }

    @FXML protected void handleEliminarEquipo(ActionEvent actionEvent){
        try {
            if (txtCodigo.getText().isBlank() || txtMarca.getText().isBlank() || txtModelo.getText().isBlank() || dpFecha.getValue() == null || txtPesoEquipo.getText().isBlank() || cbEstado.getValue() == null || cbEncargado.getValue() == null || cbCategoria.getValue() == null) {
                lblMensaje.setText("Complete todos los campos obligatorios");
                return;
            }

            String codigo = tablaEquipos.getSelectionModel().getSelectedItem().getCodigoEquipo();

            try{
                new EquipoGimnasioRepository().eliminarEquipo(codigo);
                mostrarMensaje("EQUIPO GIMNASIO ELIMINADO");
            } catch (SQLException ex) {
                lblMensaje.setText(ex.getMessage());
            }
        } catch (NumberFormatException e) {
            lblMensaje.setText("ID de transporte no válido");
        } catch (Exception ex){
            mostrarMensaje( ex.getMessage() );
        }
    }

    @FXML protected void buscarEquipo() {
        if (cbNuevoEstado.getValue() == null) {
            lblMensaje.setText("Ingrese un nuevo estado para buscar Equipo");
            return;
        }

        String nuevoEstado = cbNuevoEstado.getValue();
        try {
            EquipoGimnasioRepository repository = new EquipoGimnasioRepository();
            List<EquipoGimnasio> eq = repository.obtenerTodos().stream().filter(ex -> ex.getEstado() != null && ex.getEstado().equalsIgnoreCase(nuevoEstado)).collect(Collectors.toList());
            if(eq.isEmpty()) {
                mostrarMensaje("EQUIPO GIMNASIO NO EXISTE");
                return;
            }

            EquipoGimnasio e = eq.get(0);
            txtCodigo.setText( String.valueOf(e.getCodigoEquipo()) );
            txtMarca.setText( String.valueOf(e.getMarca()) );
            txtModelo.setText( String.valueOf(e.getModelo()) );
            dpFecha.setValue( LocalDate.parse(e.getCodigoEquipo()) );
            txtPesoEquipo.setText( String.valueOf(e.getCodigoEquipo()) );
            cbEstado.setValue( String.valueOf(e.getEstado()) );
            if (e instanceof Cardiovascular c){
                cbCategoria.setValue("CARDIOVASCULAR");
                txtVelocidadMax.setText( String.valueOf(c.getVelocidadMaxima()) );
                cbTipoCardio.setValue( String.valueOf(c.getTipoCardio()) );
            }else if (e instanceof Musculacion m){
                cbCategoria.setValue("MUSCULACION");
                txtPesoEquipo.setText( String.valueOf(m.getPesoMaximoSoportado()) );
                cbTipoResistencia.setValue( String.valueOf(m.getTipoResistencia()) );
            }else if (e instanceof PesaLibre p){
                cbCategoria.setValue("PESA LIBRE");
                txtPesoPesa.setText( String.valueOf(p.getPesoPesa()) );
                cbTipoPesa.setValue( String.valueOf(p.getTipoPesa()));
            }
            List<EncargadoMantenimiento> em = repository.obtenerEncargados();
            if(em.isEmpty()){
                mostrarMensaje("ENCARGADO MANTENIMIENTO NO EXISTE");
                return;
            }
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }

    }

    @FXML protected void listarTodoEquipoGimnasio(){
        cargarTabla();
    }

    @FXML protected void handleLimpiarFormulario(){
        limpiarFormulario();
    }
}
