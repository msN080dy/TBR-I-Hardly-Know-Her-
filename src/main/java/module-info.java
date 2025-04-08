module ca.ucalgary.rebeccaglover.groupprojectui2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ca.ucalgary.rebeccaglover.groupprojectui2 to javafx.fxml;
    exports ca.ucalgary.rebeccaglover.groupprojectui2;
}