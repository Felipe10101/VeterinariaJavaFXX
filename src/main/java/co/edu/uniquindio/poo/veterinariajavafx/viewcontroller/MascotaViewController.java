package co.edu.uniquindio.poo.veterinariajavafx.viewcontroller;

import co.edu.uniquindio.poo.veterinariajavafx.App;
import co.edu.uniquindio.poo.veterinariajavafx.controller.MascotaController;
import co.edu.uniquindio.poo.veterinariajavafx.model.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MascotaViewController {

    @FXML private TextField txtId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtRaza;
    @FXML private TextField txtEdad;
    @FXML private ComboBox<String> comboTipo;
    @FXML private TableView<Mascota> tablaMascotas;

    private MascotaController mascotaController;
    private ObservableList<Mascota> listaObservable;

    @FXML
    public void initialize() {
        Veterinaria veterinaria = new Veterinaria("Mi Veterinaria", "1234");
        mascotaController = new MascotaController(veterinaria);

        comboTipo.getItems().addAll("Perro", "Gato", "Ave", "Reptil");

        listaObservable = FXCollections.observableArrayList();
        tablaMascotas.setItems(listaObservable);{
            listaObservable.add(nueva);
            limpiarCampos();
            mostrarInfo("Mascota agregada con éxito.");
        } else {
            mostrarAlerta("Error: el ID ya existe o faltan datos.");
        }
    }

    @FXML
    public void eliminarMascota() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada != null) {
            if (mascotaController.eliminarMascota(seleccionada.getId())) {
                listaObservable.remove(seleccionada);
                mostrarInfo("Mascota eliminada correctamente.");
            } else {
                mostrarAlerta("No se pudo eliminar la mascota.");
            }
        } else {
            mostrarAlerta("Selecciona una mascota primero.");
        }
    }

    @FXML
    public void actualizarMascota() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta("Selecciona una mascota para actualizar.");
            return;
        }

        Mascota actualizada = crearMascotaDesdeCampos();
        if (actualizada == null) {
            mostrarAlerta("Completa todos los campos antes de actualizar.");
            return;
        }

        if (mascotaController.actualizarMascota(seleccionada.getId(), actualizada)) {
            int index = listaObservable.indexOf(seleccionada);
            listaObservable.set(index, actualizada);
            mostrarInfo("Mascota actualizada correctamente.");
        } else {
            mostrarAlerta("No se pudo actualizar la mascota.");
        }
    }

    private Mascota crearMascotaDesdeCampos() {
        try {
            String id = txtId.getText();
            String nombre = txtNombre.getText();
            String raza = txtRaza.getText();
            String tipo = comboTipo.getValue();
            int edad = Integer.parseInt(txtEdad.getText());

            if (id.isEmpty() || nombre.isEmpty() || raza.isEmpty() || tipo == null)
                return null;

            switch (tipo) {
                case "Perro":
                    return new Perro(id, nombre, raza, );
                case "Gato":
                    return new Gato(id, nombre, raza, edad, false);
                case "Ave":
                    return new Ave(id, nombre, raza, edad, true);
                case "Reptil":
                    return new Reptil(id, nombre, raza, edad, false);
                default:
                    return null;
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("La edad debe ser un número entero.");
            return null;
        }
    }

    private void limpiarCampos() {
        txtId.clear();
        txtNombre.clear();
        txtRaza.clear();
        txtEdad.clear();
        comboTipo.setValue(null);
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Atención");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarInfo(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Éxito");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public void setApp(App app) {
    }
}