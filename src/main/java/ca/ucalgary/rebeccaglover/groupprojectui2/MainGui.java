package ca.ucalgary.rebeccaglover.groupprojectui2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class MainGui extends Application {
    private static File fileStart;
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainGui.class.getResource("Main.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 970, 600);
        stage.setTitle("WE LITERALLY STILL DO NOT HAVE A NAME LMAO");
        stage.setScene(scene);
        stage.show();

        if (fileStart != null) {
            MainController controller = fxmlLoader.getController();
            controller.loadFile(fileStart);
        }
    }

    public static void main(String[] args) {
//        launch();
        if(args.length > 2){ //main can either receive 1 or 0 arguments, anything more is an error
            System.err.println("Expected one command line argument for file name to load from");
        }
        if(args.length == 1){ //if it receives one argument
            String filename = args[0]; //the first and only argument is the filename
            File file = new File(args[0]); //opens the file
            if(!file.exists() || !file.canRead()){ //the file must be readable and must exist, otherwise, its an error
                System.err.println("Cannot load from the file provided");
                System.exit(1);
            }
            fileStart = file;
            launch(); //runs the menu loop, with the file as the argument
        }else{
            launch(); //with no arguments it runs the menu loop as normal
        }
    }
}