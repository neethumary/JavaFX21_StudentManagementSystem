module org.javafx.scenebuilderwithmysql {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires java.sql;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens org.javafx.scenebuilderwithmysql to javafx.fxml;
    exports org.javafx.scenebuilderwithmysql;
    exports db;
    opens db to javafx.fxml;
    exports sample;
    opens sample to javafx.fxml;
    //exports sample;
    //opens sample to javafx.fxml;
}
