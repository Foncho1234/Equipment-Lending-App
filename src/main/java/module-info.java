module org.example.communityequipmentlendingsystemm {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires com.fasterxml.jackson.databind;

    opens org.example.communityequipmentlendingsystemm to javafx.fxml;
    exports org.example.communityequipmentlendingsystemm;
}