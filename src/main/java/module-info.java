module org.example.communityequipmentlendingsystemm {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;
    requires java.sql;

    // opens org.example.communityequipmentlendingsystemm to javafx.fxml;
    opens org.example.communityequipmentlendingsystemm to javafx.fxml, com.fasterxml.jackson.databind;

    exports org.example.communityequipmentlendingsystemm;
}