module com.example.bancovisual {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires javafx.graphics;

    opens com.example.bancovisual to javafx.fxml;

    exports com.example.bancovisual;
    exports com.example.bancovisual.Model;
    opens com.example.bancovisual.Model to javafx.base, javafx.fxml;
    exports com.example.bancovisual.Controller;
    opens com.example.bancovisual.Controller to javafx.fxml;
}