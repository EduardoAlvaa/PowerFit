package cl.duoc.gimnasio_powerfit.controller;

import cl.duoc.gimnasio_powerfit.model.EquipoGimnasio;
import cl.duoc.gimnasio_powerfit.repository.EquipoGimnasioRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.sql.SQLException;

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
    @FXML private ComboBox<String> cbEncargado;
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
    @FXML private TableColumn<EquipoGimnasio, Boolean> colEncargado;
    @FXML private TableColumn<EquipoGimnasio, Double> colCosto;

    @FXML
    public void initialize(){
        cargarTabla();
        cbCategoria.getItems().addAll("CARDIOVASCULAR", "MUSCULACION", "PESA LIBRE");
        boxCardio.setDisable(true);
        boxMusculacion.setDisable(true);
        boxPesasLibres.setDisable(true);
        cbEstado.getItems().addAll("Registrado", "Disponible", "En revisión", "En mantenimiento", "Fuera de servicio", "Reparado");
        cbEncargado.getItems().addAll("GYM12345", "GYM67890");
        cbCategoria.setOnAction( event -> {
            String tipo = cbCategoria.getValue();
            boxCardio.setDisable(true);
            boxMusculacion.setDisable(true);
            boxPesasLibres.setDisable(true);
            cbTipoCardio.getItems().addAll("caminadora", "bicicleta estatica", "bicicleta eliptica");
            txtVelocidadMax.clear();
            txtPesoMaxSoportado.clear();
            cbTipoResistencia.getItems().addAll("discos", "placas");
            txtPesoPesa.clear();
            cbTipoPesa.getItems().addAll("mancuerda", "barra", "kettlebell");
            if ("CARDIOVASCULAR".equals(tipo)){
                boxCardio.setDisable(false);
            } else if ("MUSUCLACION".equals(tipo)){
                boxMusculacion.setDisable(false);
            } else if ("PESA LIBRE".equals(tipo)){
                boxPesasLibres.setDisable(false);
            }
            cbNuevoEstado.getItems().addAll("Registrado", "Disponible", "En revisión", "En mantenimiento", "Fuera de servicio", "Reparado");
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
            colEncargado.setCellValueFactory(new PropertyValueFactory<>("encargado"));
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

}
