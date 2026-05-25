module uniquindio.edu.co.parkuq {
    requires javafx.controls;
    requires javafx.fxml;

    opens uniquindio.edu.co.parkuq to javafx.fxml;
    opens uniquindio.edu.co.parkuq.viewcontroller to javafx.fxml;

    exports uniquindio.edu.co.parkuq;
    exports uniquindio.edu.co.parkuq.model;
    exports uniquindio.edu.co.parkuq.controller;
    exports uniquindio.edu.co.parkuq.exception;
    exports uniquindio.edu.co.parkuq.viewcontroller;
}
