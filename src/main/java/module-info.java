/*module com.example.demo2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;

    opens com.example.demo2.game.covua.ui to javafx.fxml;
    opens com.example.demo2 to javafx.fxml;
    exports com.example.demo2;
}*/
module com.example.demo2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;

    opens com.example.demo2 to javafx.fxml;
    opens com.example.demo2.ui to javafx.fxml;
    opens com.example.demo2.game.covua.ui to javafx.fxml;
    exports com.example.demo2;
}