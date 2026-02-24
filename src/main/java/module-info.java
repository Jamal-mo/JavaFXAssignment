module org.example.fullstackproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.fullstackproject to javafx.fxml;
    exports org.example.fullstackproject;
}