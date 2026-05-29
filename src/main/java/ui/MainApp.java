package ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.AttendanceManager;

public class MainApp extends Application {

    private final AttendanceManager attendanceManager = new AttendanceManager();

    @Override
    public void start(Stage primaryStage) {

        Label label = new Label("Nombre del trabajador:");

        TextField nombreField = new TextField();

        Button entradaButton = new Button("Registrar Entrada");
        Button salidaButton = new Button("Registrar Salida");

        entradaButton.setOnAction(e -> {

            String nombre = nombreField.getText();

            if (nombre.isEmpty()) {
                mostrarAlerta("Error", "El nombre no puede estar vacío.");
                return;
            }

            boolean registrado = attendanceManager.registrarEntrada(nombre);

            if (registrado) {
                mostrarAlerta("Éxito", "Entrada registrada correctamente.");
            } else {
                mostrarAlerta("Error", "El trabajador ya tiene una entrada activa.");
            }
        });

        salidaButton.setOnAction(e -> {

            String nombre = nombreField.getText();

            if (nombre.isEmpty()) {
                mostrarAlerta("Error", "El nombre no puede estar vacío.");
                return;
            }

            boolean registrado = attendanceManager.registrarSalida(nombre);

            if (registrado) {
                mostrarAlerta("Éxito", "Salida registrada correctamente.");
            } else {
                mostrarAlerta("Error", "No existe una entrada activa para este trabajador.");
            }
        });

        VBox root = new VBox(10);

        root.setPadding(new Insets(20));

        root.getChildren().addAll(
                label,
                nombreField,
                entradaButton,
                salidaButton
        );

        Scene scene = new Scene(root, 350, 200);

        primaryStage.setTitle("Gestor de Asistencia");

        primaryStage.setScene(scene);

        primaryStage.show();
    }

    private void mostrarAlerta(String titulo, String mensaje) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(titulo);

        alert.setHeaderText(null);

        alert.setContentText(mensaje);

        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}