module com.invatron {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    
  

    requires jakarta.mail; 
    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires com.jfoenix;
    requires de.jensd.fx.glyphs.fontawesome;
    requires org.apache.pdfbox;

    opens com.invatron to javafx.fxml;
    opens com.invatron.PortfolioManager to javafx.fxml;
    opens com.invatron.HRManager to javafx.fxml;
    opens com.invatron.AccountingManager to javafx.fxml;
    opens com.invatron.StockKeeper to javafx.fxml;

    exports com.invatron;
    exports com.invatron.PortfolioManager;
    exports com.invatron.HRManager;
    exports com.invatron.AccountingManager;
    exports com.invatron.StockKeeper;
}