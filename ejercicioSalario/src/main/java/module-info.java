module com.example.ejerciciosalario {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ejerciciosalario to javafx.fxml;
    exports com.example.ejerciciosalario;
}