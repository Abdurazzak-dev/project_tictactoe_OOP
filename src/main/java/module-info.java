module org.example.project_tictactoe_oop {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.project_tictactoe_oop to javafx.fxml;
    exports org.example.project_tictactoe_oop;
}