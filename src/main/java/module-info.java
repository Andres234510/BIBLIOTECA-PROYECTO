module co.edu.uniquindio.biblioteca_proyecto {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.biblioteca_proyecto to javafx.fxml;
    exports co.edu.uniquindio.biblioteca_proyecto;
}