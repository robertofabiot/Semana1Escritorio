package com.example.ejerciciosalario;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        VBox root = new VBox();
        Scene scene = new Scene(root,400, 400);
        stage.setTitle("Calculadora de Salarios de Trabajadores");
        stage.setScene(scene);
        stage.show();

        Label lblEnterSalary = new Label("Ingrese su salario");
        TextField tfSalary = new TextField();
        Button btnCalculate = new Button();
        btnCalculate.setText("Calcular");
        Label lblFinalSalary = new Label("Salario final");

        btnCalculate.setOnAction(event -> {
            lblFinalSalary.setText(String.valueOf(calSalary(tfSalary.getText())));
        });

        root.getChildren().addAll(lblEnterSalary, tfSalary, btnCalculate, lblFinalSalary);
    }

    private double calSalary(String tfSalary){
        double salarioBase = Double.parseDouble(tfSalary);
        double deduccion = salarioBase * 0.07;
        double salarioFinal = salarioBase;
        if(salarioBase < 12000){
            salarioFinal *= 1.1;
        } else if (salarioBase >= 12000 && salarioBase <= 20000) {
            salarioFinal *= 1.05;
        } else{
            salarioFinal *= 1.03;
        }
        return salarioFinal - deduccion;
    }
}
