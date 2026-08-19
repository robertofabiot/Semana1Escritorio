package com.example.salarionempleados;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        VBox vbox = new VBox();
        Scene scenePromptSalaries = new Scene(vbox, 400, 400);
        Label lblPromptNSalaries = new Label("Ingrese el numero de salarios");
        TextField tfNSalaries = new TextField();
        Button btnChangeScene = new Button("Siguiente");
        stage.setScene(scenePromptSalaries);

        List<Double> salaries = new ArrayList<>();
        AtomicInteger n = new AtomicInteger();

        VBox vboxEnterSalaries = new VBox();
        Scene sceneSalaryValues = new Scene(vboxEnterSalaries, 400, 400);
        Label lblPromptSalarieValue = new Label("Ingrese el valor del salario " + (n.get() + 1));
        TextField tfSalaryValue = new TextField();
        Button btnEnviarSalario = new Button("Enviar salario");
        vboxEnterSalaries.getChildren().addAll(lblPromptSalarieValue, tfSalaryValue, btnEnviarSalario);

        VBox vboxResults = new VBox();
        Scene sceneResults = new Scene(vboxResults, 400, 400);

        vbox.getChildren().addAll(lblPromptNSalaries, tfNSalaries, btnChangeScene);

        btnChangeScene.setOnAction(event -> {
            stage.setScene(sceneSalaryValues);
        });

        btnEnviarSalario.setOnAction(event -> {

            // Primero guardamos el salario
            salaries.add(Double.valueOf(tfSalaryValue.getText()));
            tfSalaryValue.setText("");
            n.addAndGet(1);

            // Si ya ingresó todos los salarios, mostramos los resultados
            if (n.get() >= Integer.parseInt(tfNSalaries.getText())) {

                Label lblSalarioMasAlto = new Label("El salario mas alto es: " +
                        salaries.stream()
                                .max(Double::compare)
                                .map(String::valueOf)
                                .orElse("0"));

                Label lblSalarioMasBajo = new Label("El salario mas bajo es: " +
                        salaries.stream()
                                .min(Double::compare)
                                .map(String::valueOf)
                                .orElse("0"));

                Label lblSalarioPromedio = new Label(
                        "El salario promedio es: " + getAverage(salaries)
                );

                vboxResults.getChildren().addAll(
                        lblSalarioMasAlto,
                        lblSalarioMasBajo,
                        lblSalarioPromedio
                );

                stage.setScene(sceneResults);
                return;
            }

            // Si todavía faltan salarios, pedimos el siguiente
            lblPromptSalarieValue.setText(
                    "Ingrese el valor del salario " + (n.get() + 1)
            );
        });

        stage.show();
    }

    private double getAverage(List<Double> salaries) {
        if (salaries.isEmpty()) {
            return 0;
        }

        double sum = 0;

        for (Double currentSalary : salaries) {
            sum += currentSalary;
        }

        double average = sum / salaries.size();
        return average;
    }
}