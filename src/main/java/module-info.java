module todoapp.todo {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;

    opens todoapp.todo to javafx.fxml;
    opens todoapp.todo.controllers to javafx.fxml;
    opens todoapp.todo.model to com.google.gson, javafx.base;

    exports todoapp.todo;
    exports todoapp.todo.controllers;
}