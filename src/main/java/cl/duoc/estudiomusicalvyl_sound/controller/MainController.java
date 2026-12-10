package cl.duoc.estudiomusicalvyl_sound.controller;

import cl.duoc.estudiomusicalvyl_sound.conexion.PersistenciaException;
import cl.duoc.estudiomusicalvyl_sound.model.ArriendoConProductor;
import cl.duoc.estudiomusicalvyl_sound.model.ArriendoEstudio;
import cl.duoc.estudiomusicalvyl_sound.model.ArriendoSinProductor;
import cl.duoc.estudiomusicalvyl_sound.model.Cliente;
import cl.duoc.estudiomusicalvyl_sound.repository.ArriendoEstudioRepository;
import cl.duoc.estudiomusicalvyl_sound.repository.ClienteRepository;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class MainController {

    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtHoras;
    @FXML private ComboBox<String> cmbEquipamiento;
    @FXML private ComboBox<String> cmbEstado;

    @FXML private TextField txtRutCliente;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtTelefonoCliente;

    @FXML private HBox boxSinProductor;
    @FXML private ComboBox<String> cmbNivelExperiencia;
    @FXML private CheckBox chkTraeInstrumentos;

    @FXML private HBox boxConProductor;
    @FXML private ComboBox<String> cmbEspecialidad;
    @FXML private CheckBox chkMezclaMaster;

    @FXML private Button btnGuardar;
    @FXML private ComboBox<String> cmbFiltroEstado;
    @FXML private TextField txtBuscar;

    @FXML private TableView<ArriendoEstudio> tablaArriendos;
    @FXML private TableColumn<ArriendoEstudio, String> colCodigo;
    @FXML private TableColumn<ArriendoEstudio, String> colTipo;
    @FXML private TableColumn<ArriendoEstudio, String> colCliente;
    @FXML private TableColumn<ArriendoEstudio, String> colRut;
    @FXML private TableColumn<ArriendoEstudio, Number> colHoras;
    @FXML private TableColumn<ArriendoEstudio, String> colEquipamiento;
    @FXML private TableColumn<ArriendoEstudio, String> colDetalle;
    @FXML private TableColumn<ArriendoEstudio, String> colEstado;
    @FXML private TableColumn<ArriendoEstudio, String> colCostoTotal;

    @FXML private TextArea txtMensajes;

    private final ArriendoEstudioRepository arriendoRepo = new ArriendoEstudioRepository();
    private final ClienteRepository clienteRepo = new ClienteRepository();
    private final ObservableList<ArriendoEstudio> listaObservable = FXCollections.observableArrayList();
    private boolean modoEdicion = false;

    @FXML
    public void initialize() {
        configurarCombos();
        configurarTabla();
        configurarEventos();
        cargarDatosDesdeBD();
    }

    private void configurarCombos() {
        cmbTipo.setItems(FXCollections.observableArrayList("SIN_PRODUCTOR", "CON_PRODUCTOR"));
        cmbTipo.setValue("SIN_PRODUCTOR");

        cmbEquipamiento.setItems(FXCollections.observableArrayList("BASICO", "ESTANDAR", "PRO"));
        cmbEquipamiento.setValue("BASICO");

        cmbEstado.setItems(FXCollections.observableArrayList("PENDIENTE", "CONFIRMADO", "FINALIZADO"));
        cmbEstado.setValue("PENDIENTE");

        cmbNivelExperiencia.setItems(FXCollections.observableArrayList("Principiante", "Intermedio", "Profesional"));
        cmbNivelExperiencia.setValue("Intermedio");

        cmbEspecialidad.setItems(FXCollections.observableArrayList("Urbano/Trap", "Rock / Pop", "Electronica", "Acustico"));
        cmbEspecialidad.setValue("Urbano/Trap");

        cmbFiltroEstado.setItems(FXCollections.observableArrayList("TODOS", "PENDIENTE", "CONFIRMADO", "FINALIZADO"));
        cmbFiltroEstado.setValue("TODOS");
    }

    private void configurarTabla() {
        NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(new Locale("es", "CL"));

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoArriendo()));
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getRut()));
        colRut.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getNombre()));
        colHoras.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getHoras()));
        colEquipamiento.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEquipamientoBase()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));

        colDetalle.setCellValueFactory(c -> {
            ArriendoEstudio a = c.getValue();
            if (a instanceof ArriendoSinProductor sin) {
                return new SimpleStringProperty("Nivel: " + sin.getNivelExperiencia() +
                        (sin.isTraeInstrumentos() ? " | Trae inst." : ""));
            } else if (a instanceof ArriendoConProductor con) {
                return new SimpleStringProperty("Esp: " + con.getEspecialidadProductor() +
                        (con.isIncluyeMezclaMaster() ? " | +Mezcla/Master" : ""));
            }
            return new SimpleStringProperty("");
        });

        colCostoTotal.setCellValueFactory(c ->
                new SimpleStringProperty(formatoMoneda.format(c.getValue().calcularCostoTotal()))
        );

        tablaArriendos.setItems(listaObservable);
    }

    private void configurarEventos() {
        cmbTipo.valueProperty().addListener((obs, oldVal, newVal) -> {
            boolean esSinProductor = "SIN_PRODUCTOR".equals(newVal);
            boxSinProductor.setVisible(esSinProductor);
            boxSinProductor.setManaged(esSinProductor);
            boxConProductor.setVisible(!esSinProductor);
            boxConProductor.setManaged(!esSinProductor);
        });

        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
        cmbFiltroEstado.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
    }

    private void cargarDatosDesdeBD() {
        try {
            List<ArriendoEstudio> lista = arriendoRepo.obtenerTodos();
            listaObservable.setAll(lista);
            mostrarMensaje("Datos cargados correctamente desde la base de datos (" + lista.size() + " registros).");
        } catch (PersistenciaException e) {
            mostrarMensaje("Error de conexión/persistencia: " + e.getMessage());
        }
    }

    private void aplicarFiltros() {
        listaObservable.setAll(arriendoRepo.filtrar(txtBuscar.getText(), cmbFiltroEstado.getValue()));
    }

    @FXML
    public void onBuscarCliente() {
        String rut = txtRutCliente.getText().trim();
        if (rut.isEmpty()) {
            mostrarMensaje("Ingrese un RUT para buscar.");
            return;
        }
        try {
            Cliente encontrado = clienteRepo.buscarPorRut(rut);
            if (encontrado != null) {
                txtNombreCliente.setText(encontrado.getNombre());
                txtTelefonoCliente.setText(encontrado.getTelefono());
                mostrarMensaje("Cliente encontrado: " + encontrado.getNombre());
            } else {
                mostrarMensaje("Cliente no registrado. Complete nombre y teléfono para registrarlo automáticamente.");
            }
        } catch (PersistenciaException e) {
            mostrarMensaje("Error al buscar cliente: " + e.getMessage());
        }
    }

    @FXML
    public void onGuardar() {
        try {
            String codigo = txtCodigo.getText().trim();
            String rut = txtRutCliente.getText().trim();
            String nombre = txtNombreCliente.getText().trim();
            String telefono = txtTelefonoCliente.getText().trim();
            String horasStr = txtHoras.getText().trim();

            if (codigo.isEmpty() || rut.isEmpty() || nombre.isEmpty() || horasStr.isEmpty()) {
                mostrarMensaje("Complete todos los campos obligatorios (Código, Horas, RUT y Nombre del cliente).");
                return;
            }

            int horas;
            try {
                horas = Integer.parseInt(horasStr);
                if (horas <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                mostrarMensaje("Las horas deben ser un número entero mayor a 0.");
                return;
            }

            Cliente cliente = clienteRepo.buscarPorRut(rut);
            if (cliente == null) {
                cliente = new Cliente(nombre, rut, telefono);
                clienteRepo.registrarCliente(cliente);
            } else {
                cliente.setNombre(nombre);
                cliente.setTelefono(telefono);
            }

            String equipamiento = cmbEquipamiento.getValue();
            String estado = cmbEstado.getValue();
            ArriendoEstudio arriendo;

            if ("SIN_PRODUCTOR".equals(cmbTipo.getValue())) {
                arriendo = new ArriendoSinProductor(
                        codigo, horas, equipamiento, estado, cliente,
                        cmbNivelExperiencia.getValue(),
                        chkTraeInstrumentos.isSelected()
                );
            } else {
                arriendo = new ArriendoConProductor(
                        codigo, horas, equipamiento, estado, cliente,
                        cmbEspecialidad.getValue(),
                        chkMezclaMaster.isSelected()
                );
            }

            if (modoEdicion) {
                arriendoRepo.actualizarArriendo(arriendo);
                mostrarMensaje("Arriendo " + codigo + " actualizado correctamente. Total: $" + (int) arriendo.calcularCostoTotal());
            } else {
                arriendoRepo.registrarArriendo(arriendo);
                mostrarMensaje("Arriendo " + codigo + " registrado correctamente. Total: $" + (int) arriendo.calcularCostoTotal());
            }

            onLimpiar();
            cargarDatosDesdeBD();

        } catch (PersistenciaException e) {
            mostrarMensaje("Error al guardar: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            mostrarMensaje("Validación: " + e.getMessage());
        }
    }

    @FXML
    public void onCargarEdicion() {
        ArriendoEstudio seleccionado = tablaArriendos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un arriendo de la tabla para editar.");
            return;
        }

        modoEdicion = true;
        txtCodigo.setText(seleccionado.getCodigo());
        txtCodigo.setDisable(true);
        txtHoras.setText(String.valueOf(seleccionado.getHoras()));
        cmbEquipamiento.setValue(seleccionado.getEquipamientoBase());
        cmbEstado.setValue(seleccionado.getEstado());

        txtRutCliente.setText(seleccionado.getCliente().getNombre());
        txtNombreCliente.setText(seleccionado.getCliente().getRut());
        txtTelefonoCliente.setText(seleccionado.getCliente().getTelefono());

        if (seleccionado instanceof ArriendoSinProductor sin) {
            cmbTipo.setValue("SIN_PRODUCTOR");
            cmbNivelExperiencia.setValue(sin.getNivelExperiencia());
            chkTraeInstrumentos.setSelected(sin.isTraeInstrumentos());
        } else if (seleccionado instanceof ArriendoConProductor con) {
            cmbTipo.setValue("CON_PRODUCTOR");
            cmbEspecialidad.setValue(con.getEspecialidadProductor());
            chkMezclaMaster.setSelected(con.isIncluyeMezclaMaster());
        }

        btnGuardar.setText("Actualizar Arriendo");
        mostrarMensaje("Editando arriendo " + seleccionado.getCodigo() + ". Modifique los datos y presione Actualizar.");
    }

    @FXML
    public void onAvanzarEstado() {
        ArriendoEstudio seleccionado = tablaArriendos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un arriendo de la tabla para avanzar su estado.");
            return;
        }
        try {
            if (arriendoRepo.avanzarEstado(seleccionado)) {
                cargarDatosDesdeBD();
                mostrarMensaje("Estado de " + seleccionado.getCodigo() + " actualizado a " + seleccionado.getEstado() + ".");
            } else {
                mostrarMensaje("El arriendo ya se encuentra FINALIZADO.");
            }
        } catch (PersistenciaException e) {
            mostrarMensaje("Error al cambiar estado: " + e.getMessage());
        }
    }

    @FXML
    public void onEliminar() {
        ArriendoEstudio seleccionado = tablaArriendos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un arriendo de la tabla para eliminar.");
            return;
        }
        try {
            arriendoRepo.eliminarArriendo(seleccionado.getCodigo());
            cargarDatosDesdeBD();
            mostrarMensaje("Arriendo " + seleccionado.getCodigo() + " eliminado de la base de datos.");
        } catch (PersistenciaException e) {
            mostrarMensaje("Error al eliminar: " + e.getMessage());
        }
    }

    @FXML
    public void onRecargar() {
        cargarDatosDesdeBD();
    }

    @FXML
    public void onLimpiar() {
        modoEdicion = false;
        txtCodigo.clear();
        txtCodigo.setDisable(false);
        txtHoras.clear();
        cmbTipo.setValue("SIN_PRODUCTOR");
        cmbEquipamiento.setValue("ESTANDAR");
        cmbEstado.setValue("PENDIENTE");
        txtRutCliente.clear();
        txtNombreCliente.clear();
        txtTelefonoCliente.clear();
        cmbNivelExperiencia.setValue("INTERMEDIO");
        chkTraeInstrumentos.setSelected(false);
        cmbEspecialidad.setValue("URBANO");
        chkMezclaMaster.setSelected(false);
        btnGuardar.setText("Registrar Arriendo");
    }

    private void mostrarMensaje(String texto) {
        txtMensajes.setText(texto);
    }
}